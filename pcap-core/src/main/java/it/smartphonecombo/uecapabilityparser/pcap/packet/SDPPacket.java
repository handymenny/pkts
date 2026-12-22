/** */
package it.smartphonecombo.uecapabilityparser.pcap.packet;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;

/**
 * @author jonas@jonasborjesson.com
 */
public interface SDPPacket extends Packet {

    Buffer toBuffer();
}
