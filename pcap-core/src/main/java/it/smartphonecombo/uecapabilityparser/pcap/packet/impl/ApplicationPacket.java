/** */
package it.smartphonecombo.uecapabilityparser.pcap.packet.impl;

import it.smartphonecombo.uecapabilityparser.pcap.packet.Packet;

/**
 * Represents a packet from the Application Layer (layer 7) in the OSI model.
 *
 * <p>Since layer 5 and 6 hasn't been added to this implementation yet, this packet will extend
 * layer 4 (transport layer) directly.
 *
 * @author jonas@jonasborjesson.com
 */
public interface ApplicationPacket extends Packet {}
