package it.smartphonecombo.uecapabilityparser.pcap.packet.sctp.impl;

import static it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffers.assertNotEmpty;
import static it.smartphonecombo.uecapabilityparser.pcap.packet.PreConditions.assertArgument;
import static it.smartphonecombo.uecapabilityparser.pcap.packet.PreConditions.assertNotNull;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;
import it.smartphonecombo.uecapabilityparser.pcap.packet.IPPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.TransportPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.impl.TransportPacketImpl;
import it.smartphonecombo.uecapabilityparser.pcap.packet.sctp.SctpChunk;
import it.smartphonecombo.uecapabilityparser.pcap.packet.sctp.SctpPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.sctp.SctpParseException;
import it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SctpPacketImpl extends TransportPacketImpl implements SctpPacket {

    private final List<SctpChunk> chunks;

    public static SctpPacket frame(final IPPacket ipPacket, final Buffer buffer) {
        try {
            assertNotNull(ipPacket, "The IP Packet cannot be null");
            assertNotEmpty(buffer, "The Buffer cannot be null or empty");

            // TODO: really need to move all of this to Snice.io Buffers instead.
            //
            // SCTP Common Header is always 12 bytes so we must have at least that.
            assertArgument(
                    buffer.getReadableBytes() >= 12, "There must be at least 12 bytes to read");
            final Buffer header = buffer.readBytes(12);
            final int startChunks = buffer.getReaderIndex();
            final List<SctpChunk> chunks = new ArrayList<>();
            while (buffer.hasReadableBytes()) {
                chunks.add(SctpChunk.frame(buffer));
            }

            final Buffer chunksBuffer = buffer.slice(startChunks, buffer.getReaderIndex());
            return new SctpPacketImpl(ipPacket, header, chunks, chunksBuffer);

        } catch (final IOException e) {
            throw new SctpParseException(
                    buffer.getReaderIndex(),
                    "Unable to read from buffer. Message (if any) " + e.getMessage());
        }
    }

    private SctpPacketImpl(
            final IPPacket parent,
            final Buffer headers,
            final List<SctpChunk> chunks,
            final Buffer payload) {
        super(parent, Protocol.SCTP, headers, payload);
        this.chunks = chunks;
    }

    @Override
    public List<SctpChunk> getChunks() {
        return chunks;
    }

    @Override
    public int getHeaderLength() {
        throw new RuntimeException("Not yet implemented");
    }

    @Override
    public TransportPacket clone() {
        throw new RuntimeException("Not yet implemented");
    }
}
