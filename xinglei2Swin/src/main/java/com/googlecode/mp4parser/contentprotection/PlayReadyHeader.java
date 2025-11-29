package com.googlecode.mp4parser.contentprotection;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class PlayReadyHeader extends ProtectionSpecificHeader {
    public static UUID PROTECTION_SYSTEM_ID = UUID.fromString("9A04F079-9840-4286-AB92-E65BE0885F95");
    private long length;
    private List<PlayReadyHeader$PlayReadyRecord> records;

    static {
        ProtectionSpecificHeader.uuidRegistry.put(PROTECTION_SYSTEM_ID, PlayReadyHeader.class);
    }

    public UUID getSystemId() {
        return PROTECTION_SYSTEM_ID;
    }

    public void parse(ByteBuffer byteBuffer) {
        this.length = IsoTypeReader.readUInt32BE(byteBuffer);
        this.records = PlayReadyHeader$PlayReadyRecord.createFor(byteBuffer, IsoTypeReader.readUInt16BE(byteBuffer));
    }

    public ByteBuffer getData() {
        int i = 6;
        for (PlayReadyHeader$PlayReadyRecord value : this.records) {
            i = (i + 4) + value.getValue().rewind().limit();
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        IsoTypeWriter.writeUInt32BE(allocate, (long) i);
        IsoTypeWriter.writeUInt16BE(allocate, this.records.size());
        for (PlayReadyHeader$PlayReadyRecord value2 : this.records) {
            IsoTypeWriter.writeUInt16BE(allocate, value2.type);
            IsoTypeWriter.writeUInt16BE(allocate, value2.getValue().limit());
            allocate.put(value2.getValue());
        }
        return allocate;
    }

    public void setRecords(List<PlayReadyHeader$PlayReadyRecord> list) {
        this.records = list;
    }

    public List<PlayReadyHeader$PlayReadyRecord> getRecords() {
        return Collections.unmodifiableList(this.records);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayReadyHeader");
        stringBuilder.append("{length=");
        stringBuilder.append(this.length);
        stringBuilder.append(", recordCount=");
        stringBuilder.append(this.records.size());
        stringBuilder.append(", records=");
        stringBuilder.append(this.records);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
