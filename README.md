# UE Capability Parser - pcap

A pure Java library that reads pcap files. [UE Capability Parser](https://github.com/HandyMenny/uecapabilityparser) uses it to extract LTE/NR capabilities from network captures.

It's a reduced fork of [aboutsip/pkts](https://github.com/aboutsip/pkts): SIP, RTP, RTCP and write support were removed, GSMTAP, exported PDUs and SLL2 were added.

## Supported protocols

- **Link layer**: Ethernet, Linux cooked capture (SLL and SLL2), raw IPv4, Wireshark exported PDUs
- **Network and transport**: IPv4, IPv6, TCP, UDP, SCTP (over IPv4 only)
- **Mobile**: GSMTAPv2, GSMTAPv3 (final format and draft)

Only the classic pcap format is supported, pcapng is not.

## Requirements

Java 17 or above.

## Installation

The library is served by [JitPack](https://jitpack.io). Replace `<commit>` with the commit hash to use:

```kotlin
repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    implementation("com.github.handymenny.uecapabilityparser-pcap:pcap-core:<commit>")
}
```

## Usage

```java
import it.smartphonecombo.uecapabilityparser.pcap.Pcap;
import it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.GsmTapPacket;
import it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol;

Pcap pcap = Pcap.openStream("capture.pcap");
pcap.loop(packet -> {
    if (packet.hasProtocol(Protocol.GSMTAP)) {
        GsmTapPacket gsmtap = (GsmTapPacket) packet.getPacket(Protocol.GSMTAP);
        System.out.println(gsmtap.getType() + " " + gsmtap.getSubType());
    }
    return true; // false stops the loop
});
```

## Modules

- `pcap-core`: pcap reader and protocol framers
- `pcap-buffers`: byte buffers used by `pcap-core`

## Migrating from pkts

- Replace the package `io.pkts` with `it.smartphonecombo.uecapabilityparser.pcap`
- Replace the dependency `com.github.handymenny.pkts:pkts-core` with `com.github.handymenny.uecapabilityparser-pcap:pcap-core`

## Build

```bash
./gradlew build
```

## License

[MIT](LICENSE)
