package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.UserBox;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

public class TfrfBox extends AbstractFullBox {
    public List<TfrfBox$Entry> entries = new ArrayList();

    public TfrfBox() {
        super(UserBox.TYPE);
    }

    public byte[] getUserType() {
        return new byte[]{(byte) -44, ByteCompanionObject.MIN_VALUE, (byte) 126, (byte) -14, (byte) -54, (byte) 57, (byte) 70, (byte) -107, (byte) -114, (byte) 84, (byte) 38, (byte) -53, (byte) -98, (byte) 70, (byte) -89, (byte) -97};
    }

    protected long getContentSize() {
        return (long) ((this.entries.size() * (getVersion() == 1 ? 16 : 8)) + 5);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt8(byteBuffer, this.entries.size());
        for (TfrfBox$Entry tfrfBox$Entry : this.entries) {
            if (getVersion() == 1) {
                IsoTypeWriter.writeUInt64(byteBuffer, tfrfBox$Entry.fragmentAbsoluteTime);
                IsoTypeWriter.writeUInt64(byteBuffer, tfrfBox$Entry.fragmentAbsoluteDuration);
            } else {
                IsoTypeWriter.writeUInt32(byteBuffer, tfrfBox$Entry.fragmentAbsoluteTime);
                IsoTypeWriter.writeUInt32(byteBuffer, tfrfBox$Entry.fragmentAbsoluteDuration);
            }
        }
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int readUInt8 = IsoTypeReader.readUInt8(byteBuffer);
        for (int i = 0; i < readUInt8; i++) {
            TfrfBox$Entry tfrfBox$Entry = new TfrfBox$Entry(this);
            if (getVersion() == 1) {
                tfrfBox$Entry.fragmentAbsoluteTime = IsoTypeReader.readUInt64(byteBuffer);
                tfrfBox$Entry.fragmentAbsoluteDuration = IsoTypeReader.readUInt64(byteBuffer);
            } else {
                tfrfBox$Entry.fragmentAbsoluteTime = IsoTypeReader.readUInt32(byteBuffer);
                tfrfBox$Entry.fragmentAbsoluteDuration = IsoTypeReader.readUInt32(byteBuffer);
            }
            this.entries.add(tfrfBox$Entry);
        }
    }

    public long getFragmentCount() {
        return (long) this.entries.size();
    }

    public List<TfrfBox$Entry> getEntries() {
        return this.entries;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TfrfBox");
        stringBuilder.append("{entries=");
        stringBuilder.append(this.entries);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
