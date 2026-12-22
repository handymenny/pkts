package it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;
import it.smartphonecombo.uecapabilityparser.pcap.packet.impl.ApplicationPacket;
import java.io.IOException;

public interface GsmTapV3Packet extends ApplicationPacket {
    int UDP_PORT = 4729;

    /** The fixed header and the metadata, including the end of metadata tag if there is one. */
    Buffer getHeaders();

    int getVersion() throws IOException;

    GsmTapV3Type getType() throws IOException;

    GsmTapV3SubType.IGsmTapV3SubType getSubType() throws IOException;

    /**
     * The channel number from the metadata: ARFCN, UARFCN, EARFCN or NR-ARFCN depending on the
     * type. The most significant bit is not included: it is the direction (uplink or downlink) for
     * GSM and the other technologies without separate uplink and downlink channel numbers.
     *
     * @return the channel number, or -1 if the packet doesn't carry one
     */
    int getArfcn();
}
