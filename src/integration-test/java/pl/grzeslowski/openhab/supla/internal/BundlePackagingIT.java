package pl.grzeslowski.openhab.supla.internal;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.util.Arrays;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.eclipse.jdt.annotation.NonNullByDefault;
import org.junit.jupiter.api.Test;

@NonNullByDefault
class BundlePackagingIT {
    @Test
    void packagesBouncyCastleLibrariesForNativeServerTls() throws IOException {
        try (var bundle = new JarFile(System.getProperty("supla.bundle.path"))) {
            var bundleClassPath = Arrays.asList(bundle.getManifest()
                    .getMainAttributes()
                    .getValue("Bundle-ClassPath")
                    .split(","));

            var bouncyCastleLibraries = bundle.stream()
                    .map(ZipEntry::getName)
                    .filter(name -> name.matches("(?:.*/)?bc(?:pkix|prov|util)-[^/]+\\.jar"))
                    .toList();

            assertThat(bouncyCastleLibraries)
                    .hasSize(3)
                    .anyMatch(name -> name.matches("(?:.*/)?bcpkix-jdk18on-[^/]+\\.jar"))
                    .anyMatch(name -> name.matches("(?:.*/)?bcprov-jdk18on-[^/]+\\.jar"))
                    .anyMatch(name -> name.matches("(?:.*/)?bcutil-jdk18on-[^/]+\\.jar"));
            assertThat(bundleClassPath.stream().map(String::strip)).containsAll(bouncyCastleLibraries);
        }
    }

    @Test
    void packagesSwaggerAnnotationsWithoutSwaggerServerLibrariesOrLegacyJaxRsImports() throws IOException {
        try (var bundle = new JarFile(System.getProperty("supla.bundle.path"))) {
            var manifest = bundle.getManifest().getMainAttributes();
            assertThat(manifest.getValue("Import-Package"))
                    .doesNotContainPattern("(?:^|,)\\s*javax\\.ws\\.rs(?:\\.[\\w.]+)?\\s*(?=[;,]|$)");

            var swaggerLibraries = bundle.stream()
                    .map(ZipEntry::getName)
                    .filter(name -> name.matches("(?:.*/)?swagger-[^/]+\\.jar"))
                    .toList();
            assertThat(swaggerLibraries).singleElement().asString().matches("(?:.*/)?swagger-annotations-[^/]+\\.jar");

            var annotationsJar = swaggerLibraries.getFirst();
            assertThat(Arrays.stream(manifest.getValue("Bundle-ClassPath").split(","))
                            .map(String::strip))
                    .contains(annotationsJar);

            var annotationClass = "io/swagger/v3/oas/annotations/media/Schema.class";
            try (var annotations = new ZipInputStream(bundle.getInputStream(bundle.getJarEntry(annotationsJar)))) {
                var entry = annotations.getNextEntry();
                while (entry != null && !annotationClass.equals(entry.getName())) {
                    entry = annotations.getNextEntry();
                }
                assertThat(entry)
                        .as("%s in %s", annotationClass, annotationsJar)
                        .isNotNull();
            }
        }
    }
}
