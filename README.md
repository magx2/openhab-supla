# Supla ❤️ Open HAB

Welcome to the integration of Supla with OpenHAB! Supla is a versatile platform designed for smart home automation,
offering a wide range of devices that enhance the convenience and efficiency of your living space. This OpenHAB plugin
brings the power of Supla to your home automation system, supporting two types of devices: cloud-based and native.
Cloud-based devices leverage Supla's robust cloud infrastructure for seamless connectivity and remote access, while
native devices operate directly within your local network, ensuring rapid response times and offline capabilities.
Together, these options provide flexibility and reliability for all your smart home needs.

## Certified Devices

This binding has been tested and certified to work with a variety of Supla devices, ensuring reliable performance and
seamless integration with your OpenHAB setup. The following devices are officially certified, listed in alphabetical
order:

> **Devices marked with 🎁 were sponsored by their manufacturers for certification testing.**

- [AURATON Aries](https://www.auraton.pl/oferta/ogrzewanie-podlogowe/auraton-aries) 🎁 (successor to AURATON RTH 8D PRO) is
an advanced wireless control strip, for managing underfloor heating actuators. Designed for installation in electrical
boxes, it provides a versatile and reliable solution for modern heating systems. With its ability to integrate with
other devices, the AURATON Aries is the ideal solution for homes concerned with thermal comfort and energy efficiency.
By installing it with AURATON Vela actuators, you ensure a 10-year warranty on the strip!
- [Auraton Heat Monitor](https://www.auraton.pl/oferta/inteligentny-dom-smart/ogrzewanie/auraton-heat-monitor) 🎁 brings
comfort in your home to a new level. The device will ensure that your desired temperature is exactly where you are.
This minimalist thermostat was created to be close to you and your loved ones. Available in two versatile colours:
white and black.
- [AURATON Switch ONE](https://www.auraton.pl/oferta/inteligentny-dom-smart/energia/auraton-switch-one-1) 🎁 Switch One
makes it convenient for you to control electrical devices. For example, to control the lighting of the entire house.
Just download the Auraton Smart App after installation and Switch One will help you create a fully smart home.
- [Zamel DIW-01](https://supla.zamel.com/product/sciemniacz-oswietlenia-wi-fi-diw-01/) The DIW-01 dimmer is designed to regulate the intensity of lighting fixtures equipped with conventional incandescent and halogen bulbs rated at 230 V AC. The dimmer also works with light sources powered by an electronic transformer. It is also possible to change the light intensity for selected dimmable LED bulbs and dimmable CFL fluorescent lamps. The dimmer can be controlled wirelessly from the Supla application and wired from a monostable or bistable switch (on/off only).
- [Zamel GKW-02](https://supla.zamel.com/product/regulator-temperatury-wi-fi-gkw-02/)  GKW-02 is an aesthetic (available in black and white) wall-mounted temperature controller with a 230 V power supply, ideal for controlling heating strips and valves. With the use of additional contactors or relays, it can also operate heating devices such as electric heating mats. The device integrates with the Supla mobile app, allowing for convenient setting of temperature, schedules and user preferences. The controller has three backlit touch fields that act as configurable action triggers, allowing you to activate programmed actions for other smart home components.
- [Zamel MEW-01](https://supla.zamel.com/product/monitor-energii-elektrycznej-wi-fi-3fn-mew-01/) The highest standard of
accuracy in electricity consumption monitoring available with tools for advanced data analysis. MEW-01 is designed for
DIN-rail (TH35) mounting, occupies a width of two modules and offers the possibility of attaching an external antenna
for use also outside the switchgear.
- [Zamel mSBW-02](https://supla.zamel.com/product/sterownik-bramowy-wi-fi-2-kanalowy-msbw-02/) 🎁 Discover the smallest of Supla by Zamel’s gate controllers! The mSBW-02 gate controller can be integrated with any gate operator or wicket door and allows remote control of the gate via the Supla mobile app. The device is designed for direct installation within the operator. Thanks to its universal 12–24 V power supply, it can be used in a wide range of applications. By connecting signals from limit switches to the controller’s inputs, you receive information about whether the gate or wicket is open or closed.
- [Zamel mSLW-01](https://supla.zamel.com/product/sterownik-led-rgbw-wi-fi/) The mSLW-01 device is an advanced RGBW LED mood lighting controller in a compact mini version. Designed for convenience and flexibility, it allows you to personalise and control lighting in any interior where LED lighting is used. Retaining all the features of the original SLW-01 controller, it offers a smaller and easier to install housing. In addition to RGB colour control, the mSLW-01 is equipped with an additional channel for controlling white LED lighting. The ideal controller for RGBW LED strips.
- [Zamel ROW-01](https://supla.zamel.com/product/odbiornik-wi-fi-dopuszkowy-1-kanalowy-dwukierunkowy-row-01/) belongs to
a family of smart home control products via wi-fi. The device uses SUPLA cloud technology. The ROW-01 module allows
you to control lighting, turn on and off sockets and electrical appliances using a smartphone or tablet. The ROW-01
extension modules are used both as elements for mounting in under- and surface-mounted installation boxes, and as
actuators built directly into the housings of lighting fixtures.
- [Zamel ROW-02](https://supla.zamel.com/product/odbiornik-wi-fi-dopuszkowy-2-kanalowy-dwukierunkowy-row-02/) 🎁 controller
allows you to control lighting with buttons or switches in bistable mode. In addition, thanks to the built-in wi-fi
module, it is possible to remotely manage lighting using a smartphone application. The device informs about the status
of the lighting. The user can control the lighting from anywhere in the world. Thanks to the cloud application, it is
also possible to automatically start or stop the lighting according to the schedule stored on the cloud.
- [Zamel THW-01](https://supla.zamel.com/product/czujnik-temperatury-wilgotnosci-thw-01/) a modern, easy-to-install and easy-to-use temperature and humidity sensor. The THW-01 is a compact device that can be installed almost anywhere you want to measure temperature and humidity. All you need is Wi-Fi coverage and a micro USB power supply to add the THW-01 to your Supla account and analyse the measurements on your phone screen. The sensor operates in a temperature range of -25°C to +55°C and a humidity range of 0 to 99%. You can place the THW-01 on a surface, mount it on a wall or attach it to a metal surface using the magnet built into the housing.

These devices have been confirmed to work optimally with both the native and cloud-based approaches supported by this
binding, providing a smooth and efficient smart home experience. For any additional devices or updates, please refer to
the official documentation or the device compatibility section within the binding's settings.

## Native Server

This binding supports Supla native devices using the native protocol, allowing the binding to act as a server and
enabling direct communication with your Supla devices without the need for a third-party server.

By using the native protocol, all interactions with your Supla devices are contained within your local network. This
approach offers several benefits, including increased security, reduced latency, and the ability to continue operating
even if your internet connection is down. This setup ensures that your smart home system remains efficient, reliable,
and responsive at all times.

However, it's important to note that by opting for this setup, you lose the integration with Supla Cloud. This means you
won't have remote access through the Supla Cloud app or benefit from cloud-based services and updates provided by Supla.
Ensure this trade-off aligns with your smart home requirements before proceeding with the native device configuration.

Sleep-capable devices such as ZAMEL THW-01 may send sensor readings and disconnect while sleeping. The binding
keeps their cached readings and tolerates socket timeouts and reconnects without warnings. Reported channel value
validity extends the activity watchdog across the sleep interval using the latest reading from each channel. If the
device does not return before both value validity and the configured maximum activity timeout expire, it is marked offline.

After a native server device registers, the binding stores Supla product catalog metadata in thing properties when the
manufacturer and product IDs are known:

- `productManufacturer`
- `productName`
- `productUpdatesCount`
- `productLatestReleaseAt`
- `productLatestVersion`
- `productLatestDescription`
- `productUrl`

### Native Server Semantic Channels

Native server devices can expose semantic Supla channel values as OpenHAB-native channels. The binding maps those values
to standard item types so they can be linked directly from the UI or `.items` files:

- Gate `Switch` channels behave as momentary relay controls: `ON` sends the Supla gate pulse and the state returns to
`OFF` when the relay reports idle.
- `Rollershutter` channels report `UP` or `DOWN` and accept `UP`/`DOWN` commands for garage doors, roller shutters,
roof windows, facade blinds, terrace awnings, projector screens, curtains, vertical blinds, and roller garage doors.
- Other `Switch` channels report `ON` or `OFF` for gateway locks, door locks, light switches, staircase timers, pump
switches, heat or cold source switches, and power switches. Lock channels use Supla's common on/off mapping, where `ON`
means unlocked and `OFF` means locked.
- Power switch values use OpenHAB's built-in `system.power` channel type.
- Pump switch and heat or cold source switch value channels are read-only. Other semantic `Rollershutter` and `Switch`
channels accept matching OpenHAB commands and send the corresponding Supla value back to the device.

## Cloud

To connect your Supla cloud devices to OpenHAB, you'll need to use the Supla Cloud Bridge. This bridge facilitates
communication between OpenHAB and Supla's cloud infrastructure. The first step in setting up this connection is to
generate an OAuth token from the Supla Cloud.

Follow these steps to generate your OAuth token:

1. Visit the Supla Cloud security page at https://cloud.supla.org/security/personal-access-tokens.
2. Create a new personal access token by following the instructions on the page.
3. An example token might look like
this:
`MzI4YjJiYTdmMjF4MDY3NDZmMmE5NDUyZTEnOTc2ZThwNjc0Yjc0Y1lhMjc0NjViDGM5ZVQwMzBkMTAmMzg1Ng.aHR0cHM6Ly9zdnIxLnN1cGxhLm9yZw==`.

### Cloud API Limits

It's important to be aware that the Supla Cloud API has limits on the number of invocations per hour. By default, this
limit is set to **2000 requests per hour**. If you find that you are exceeding this limit, you may encounter issues with
connectivity and data updates.

To monitor your API usage and check your current limits, you can
visit [https://cloud.supla.org/account](https://cloud.supla.org/account). Navigate to **Account > Show my limits** to
see your API invocation details.
![Limits page in Sula Cloud](imgs/limits.png)

If you consistently exceed the 2000 requests per hour limit, you can request an increase from Supla administrators.
Alternatively, you can adjust the refresh interval and cache eviction settings in the bridge properties within OpenHAB.
By increasing the refresh interval and managing cache settings, you can reduce the frequency of API calls, ensuring you
stay within the allowable limits and maintain smooth operation of your smart home system.
![Usage of API calls in OpenHAB](imgs/remaining-api-calls.png)

## Comparison: Native vs. Cloud Approach

| Aspect               | Native                                    | Cloud              |
|----------------------|-------------------------------------------|--------------------|
| Request Limits       | ✅ None                                    | ❌ 2000 req/h limit |
| Response Time        | ✅ Faster                                  | ❌ Slower           |
| Supla Application    | ❌ Not compatible                          | ✅ Compatible       |
| Online Access        | ❌/✅ None (Can be achieved with myOpenHAB) | ✅ Available        |
| Internet Requirement | ✅ Not required                            | ❌ Required         |

When deciding between a native or cloud approach for integrating Supla devices into your OpenHAB system, consider
factors such as request limits, response time, compatibility with Supla applications, online access requirements, and
the need for internet connectivity. Choose the approach that best aligns with your smart home setup and preferences.

## Installation

Supla binding 4.5.3 targets openHAB 5.1, 5.2, and 5.3 on Java 21. The same JAR works with existing cloud and native
server configurations.

There are three ways to install the OpenHAB plugin for Supla:

1. **From Marketplace (Recommended):**
Install the plugin directly from [OpenHAB's Marketplace](https://community.openhab.org/t/supla-integration/156114).
Simply search for "Supla" in the Marketplace and follow the
installation instructions.

2. **Install via Karaf's `bundle:install`:**
If you prefer a manual installation method, you can install the plugin using Karaf's `bundle:install` command. This
method allows you to directly add the plugin bundle to your OpenHAB installation.
	1. [Log in to Karaf console](https://www.openhab.org/docs/administration/console.html)
	2. Check is a Supla bundle is not installed: `bundle:list`
		1. (Optional) Uninstall previous bundle: `bundle:uninstall <pid>`
	3. Install:
	`bundle:install -s url:https://github.com/magx2/openhab-supla/releases/download/supla-X.Y.Z/supla-X.Y.Z.jar`
	4. Check if installation was successful: `bundle:list`

3. **Download JAR File from Releases Page:**
Alternatively, you can download the JAR file from the official GitHub releases page
at https://github.com/magx2/openhab-supla/releases. Once downloaded, place the JAR file in the addons folder within
your OpenHAB installation directory. For more information on manually provided add-ons, refer to the OpenHAB
documentation [here](https://www.openhab.org/docs/configuration/addons.html#through-manually-provided-add-ons).

Choose the installation method that best fits your preferences and requirements to get started with integrating Supla
devices into your OpenHAB environment.

## Actions

Native server device actions are exposed for native server things when the thing handler is registered. Actions that
depend on device capabilities still validate support at execution time and return a localized failure result when the
registered device does not support the requested operation.
Every native server action returns a localized text result describing whether the request was accepted or why it failed.
Use the action scope matching the action group:

- `supla-device-config` for Set Device Config
- `supla-electricity-meter` for Reset Electricity Meter Counters
- `supla-config-mode` for Enter Device Config Mode
- `supla-firmware-update` for Firmware Update Actions

Native devices that report thermal protection or input activation settings expose their values as thing properties.

### Set Device Config

Set Device Config action allows to send new configuration to the given device.

Methods:

- `setDeviceConfig(String... configs)`
- `setDeviceConfig(List<String> configs)`

`config` can take one of the values:

1. `StatusLedConfig:statusLed`
	- `statusLed` (`[ON_WHEN_CONNECTED|OFF_WHEN_CONNECTED|ALWAYS_OFF]`)
2. `ScreenBrightnessConfig:screenBrightness,automatic,adjustmentForAutomatic`
	- `screenBrightness` (`int`):
	- `automatic` (`boolean`):
	- `adjustmentForAutomatic` (`int`):
3. `ButtonVolumeConfig:volume`
	- `volume` (`int`, min: `0`, max `100`)
4. `DisableUserInterfaceConfig:userInterface` or `DisableUserInterfaceConfig:userInterface,minTemp,maxTemp`
	- `userInterface` (`[DISABLED|ENABLED|PARTIAL]`)
	- `minTemp` (`int`)
	- `maxTemp` (`int`)
5. `AutomaticTimeSyncConfig:enabled`
	- `enabled` (`boolean`)
6. `HomeScreenOffDelayConfig:enabled,duration`
	- `enabled` (`boolean`)
	- `duration` (`java.time.Duration`) - [duration](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/Duration.html) format, i.e.
		- `PT20.345S` - parses as "20.345 seconds"
		- `PT15M` - parses as "15 minutes" (where a minute is 60 seconds)
		- `PT10H` - parses as "10 hours" (where an hour is 3600 seconds)
		- `P2D` - parses as "2 days" (where a day is 24 hours or 86400 seconds)
		- `P2DT3H4M` - parses as "2 days, 3 hours and 4 minutes"
		- `PT-6H3M` - parses as "-6 hours and +3 minutes"
		- `-PT6H3M` - parses as "-6 hours and -3 minutes"
		- `-PT-6H+3M` - parses as "+6 hours and -3 minutes"
7. `HomeScreenContentConfig:contents`
	- `contents` (`List<[NONE|TEMPERATURE|TEMPERATURE_AND_HUMIDITY|TIME|TIME_DATE|TEMPERATURE_TIME|MAIN_AND_AUX_TEMPERATURE|MODE_OR_TEMPERATURE]>`)
8. `PowerStatusLedConfig:disabled`
	- `disabled` (`boolean`)

#### Example

```
rule "Set Device Config"
when
	<TRIGGER>
then
val actions = getActions("supla-device-config", "supla:gateway-device:8e6baab333")
									// or server-bridge
									// or server-device
actions.setDeviceConfig("PowerStatusLedConfig:false", "StatusLedConfig:OFF_WHEN_CONNECTED")
end
```

### Reset Electricity Meter Counters

Reset Electricity Meter Counters action sends `SUPLA_CALCFG_CMD_RESET_COUNTERS` to the device channel resolved from a channel UID string.

Methods:

- `resetElectricMeterCounters(String channelUID)`
- `resetElectricMeterCounters(int channelNumber)`

Notes:

- `channelUID` should be a full OpenHAB channel UID string and is mapped to the Supla device channel number with the binding's normal channel-number lookup.
- `channelNumber` is validated against the device channels already registered by the binding.
- The resolved `DeviceChannel` must have type `SUPLA_CHANNELTYPE_ELECTRICITY_METER`.

#### Example

```
rule "Reset meter counters"
when
	<TRIGGER>
then
	val actions = getActions("supla-electricity-meter", "supla:server-device:8e6baab333")
	actions.resetElectricMeterCounters("supla:server-device:8e6baab333:0#totalForwardActiveEnergy")
	actions.resetElectricMeterCounters(0)
end
```

### Enter Device Config Mode

Enter Device Config Mode sends `SUPLA_CALCFG_CMD_ENTER_CFG_MODE` to the registered device as a regular `TSD_DeviceCalCfgRequest`.

Methods:

- `enterConfigMode()`

Notes:

- The binding sends the request with `channelNumber = -1`, matching the native server flow.
- The action is available only for devices that declared `SUPLA_DEVICE_FLAG_CALCFG_ENTER_CFG_MODE` during registration.

#### Example

```
rule "Enter device config mode"
when
	<TRIGGER>
then
	val actions = getActions("supla-config-mode", "supla:server-device:8e6baab333")
	actions.enterConfigMode()
end
```

### Firmware Update Actions

Firmware update actions trigger the native SUPLA OTA control flow from an openHAB rule. The binding sends a device-level
`TSD_DeviceCalCfgRequest` with `channelNumber = -1`, while the device contacts its configured OTA HTTPS endpoint and
downloads the firmware on its own.

Methods:

- `checkFirmwareUpdate()`
- `startFirmwareUpdate()`
- `startSecurityUpdate()`

Notes:

- The action is available only for devices that declared `SUPLA_DEVICE_FLAG_AUTOMATIC_FIRMWARE_UPDATE_SUPPORTED` during registration.
- `checkFirmwareUpdate()` waits up to 30 seconds for the asynchronous firmware-check result and returns `AVAILABLE`, `NOT_AVAILABLE`, or `ERROR`. The result is also stored in thing properties:
	- `otaSupported`
	- `otaStatus`
	- `otaVersionAvailable`
	- `otaChangelogUrl`
	- `otaLastCheck`
- After a native server device registers, the binding also checks `https://updates.supla.org/check-updates` and stores the direct update service result in thing properties:
	- `softwareUpdateStatus`
	- `softwareUpdateAvailable`
	- `softwareUpdateVersion`
	- `softwareUpdateUrl`
	- `softwareUpdateLastCheck`
- `startFirmwareUpdate()` and `startSecurityUpdate()` only trigger the device-side OTA process. No firmware binary is transferred through the SUPLA session.

#### Example

```
rule "Check device firmware update"
when
	<TRIGGER>
then
	val actions = getActions("supla-firmware-update", "supla:server-device:8e6baab333")
	actions.checkFirmwareUpdate()
end
```

## FAQ 🤔

### SSL Problem

In some Java environments, unlimited cryptography might be turned off. To enable it, you need to set the `crypto.policy`
to `unlimited`.

For more information, you can read the
post [Enabling Unlimited Strength Cryptography in Java](https://www.baeldung.com/jce-enable-unlimited-strength).

**Note:** In a Docker environment, it is sufficient to set the environment variable `CRYPTO_POLICY` to `unlimited`.

### Disabled algorithms

This chapter provides instructions on how to enable TLS 1.0 and TLS 1.1, which are disabled by default starting from
Java 8.

#### Enabling TLS 1.0 and TLS 1.1

Follow the steps below to enable TLS 1.0 and TLS 1.1:

1. Navigate to the `java.security` file located in your Java installation directory. The file can be found in either of
the following paths:
	- `$JAVA_HOME/conf/security`
	- `$JAVA_HOME/lib/security`

2. Open the `java.security` file and locate the `jdk.tls.disabledAlgorithms` property.

3. Remove `SSLv3`, `TLSv1`, and `TLSv1.1` from the `jdk.tls.disabledAlgorithms` property.

4. Save and close the `java.security` file.

##### Docker 🐳

1. Log in into container: `docker exec -it <docker-container-id> /bin/bash`
2. Invoke: `curl -fsSL -L -H 'Cache-Control: no-cache' "https://raw.githubusercontent.com/magx2/openhab-supla/master/bin/update-java-tls.sh?ts=$(date +%s)" | bash`
3. Exit and restart docker container

#### Restarting OpenHAB

After enabling TLS 1.0 and TLS 1.1, a restart of OpenHAB is required for the changes to take effect. Please follow the
standard procedure for restarting your OpenHAB instance.

**Note:** Always ensure to backup any files or settings before making changes. This will help you to restore the
original settings if something goes wrong.

### How to Enable Logging

To enable logging for the Supla plugin in OpenHAB, follow these steps:

1. Open the `log4j2.xml` file located in the `userdata/etc/` directory
2. Add the following configuration in the appenders section:

```xml
<!-- supla -->
<RollingFile fileName="${sys:openhab.logdir}/supla.log" filePattern="${sys:openhab.logdir}/supla.log.%i.gz"
			name="SUPLA">
	<Policies>
		<OnStartupTriggeringPolicy/>
		<SizeBasedTriggeringPolicy size="1 MB"/>
	</Policies>
	<DefaultRolloverStrategy max="7"/>
	<PatternLayout pattern="%d{yyyy-MM-dd HH:mm:ss.SSS} [%-5.5p] [%-36.36c] [guid=%X{guid}] - %m%n"/>
</RollingFile>
```

3. Add the following configuration in the loggers section:

```xml
<!-- supla -->
<Logger name="pl.grzeslowski.jsupla.server" level="debug" additivity="false">
	<AppenderRef ref="SUPLA"/>
</Logger>
<Logger name="pl.grzeslowski.jsupla.protocol" level="debug" additivity="false">
<AppenderRef ref="SUPLA"/>
</Logger>
<Logger name="pl.grzeslowski.supla.openhab" level="debug" additivity="false">
<AppenderRef ref="SUPLA"/>
</Logger>
<Logger name="io.netty" level="debug" additivity="false">
<AppenderRef ref="SUPLA"/>
</Logger>
<Logger name="org.openhab.binding.supla.internal.server" level="debug" additivity="false">
<AppenderRef ref="SUPLA"/>
</Logger>
```

By following these steps, you will enable detailed logging for the Supla plugin, which can help with debugging and
monitoring the plugin's activity within OpenHAB.

### Thing with Sub Devices

If you create a `Supla Native Server Device` thing (either manually or through service discovery) and your Supla device
is actually a gateway device, you need to follow these steps to correct the setup.

First, open the configuration of the current thing, enable advanced options, and copy the `GUID` and `Auth Key`.
![GUID and Auth Key](imgs/guid-auth-key.png)

Once you've saved this
information, remove the thing. Next, add a new gateway bridge thing, and during the configuration, paste the `GUID`
and `Auth Key` copied from the previous thing.
![Add Gateway Bridge](imgs/add-gateway-bridge.png)

Once the Supla device connects, any sub-devices linked to the gateway should appear automatically in the inbox.

## Support ❤️

If you want to support the author of this binding, buy him a coffee:

[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/S6S8UBWWY) <a href="https://buycoffee.to/magx2" target="_blank"><img src="https://buycoffee.to/btn/buycoffeeto-btn-primary.svg" alt="Postaw mi kawę na buycoffee.to" width="150"></a>
