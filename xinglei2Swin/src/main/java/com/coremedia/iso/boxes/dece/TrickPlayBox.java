package com.coremedia.iso.boxes.dece;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class TrickPlayBox extends AbstractFullBox {
    public static final String TYPE = "trik";
    private List<TrickPlayBox$Entry> entries = new ArrayList();

    public TrickPlayBox() {
        super(TYPE);
    }

    public void setEntries(List<TrickPlayBox$Entry> list) {
        this.entries = list;
    }

    public List<TrickPlayBox$Entry> getEntries() {
        return this.entries;
    }

    protected long getContentSize() {
        return (long) (this.entries.size() + 4);
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        while (byteBuffer.remaining() > 0) {
            this.entries.add(new TrickPlayBox$Entry(IsoTypeReader.readUInt8(byteBuffer)));
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        for (TrickPlayBox$Entry access$000 : this.entries) {
            IsoTypeWriter.writeUInt8(byteBuffer, TrickPlayBox$Entry.access$000(access$000));
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrickPlayBox");
        stringBuilder.append("{entries=");
        stringBuilder.append(this.entries);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
