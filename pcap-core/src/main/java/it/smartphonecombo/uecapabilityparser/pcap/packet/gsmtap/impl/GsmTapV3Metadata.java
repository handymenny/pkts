package it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.impl;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;

/**
 * Lookup of GSMTAP v3 metadata. Entries are a 16 bit tag, a 16 bit length and the value, without
 * padding. The end of metadata tag has neither length nor value.
 */
public final class GsmTapV3Metadata {

    public static final int FIXED_HEADER_LENGTH = 8;
    public static final int CHANNEL_NUMBER = 0x0002;
    public static final int END_OF_METADATA = 0xfffe;

    private GsmTapV3Metadata() {
        // static helpers only
    }

    /**
     * @param buffer buffer starting with the GSMTAP v3 header
     * @param end index where the search stops (exclusive)
     * @param tag the tag to look for
     * @return the index of the first complete entry with that tag, or -1 if there is none
     */
    public static int findTag(final Buffer buffer, final int end, final int tag) {
        int pos = FIXED_HEADER_LENGTH;
        while (pos + 2 <= end) {
            int current = buffer.getUnsignedShort(pos);
            if (current == END_OF_METADATA) {
                return tag == END_OF_METADATA ? pos : -1;
            }
            if (pos + 4 > end) {
                return -1;
            }
            int next = pos + 4 + buffer.getUnsignedShort(pos + 2);
            if (next > end) {
                return -1;
            }
            if (current == tag) {
                return pos;
            }
            pos = next;
        }
        return -1;
    }
}
