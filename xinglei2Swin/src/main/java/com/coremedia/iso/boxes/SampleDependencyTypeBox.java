package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class SampleDependencyTypeBox extends AbstractFullBox {
    public static final String TYPE = "sdtp";
    private List<SampleDependencyTypeBox$Entry> entries = new ArrayList();

    public SampleDependencyTypeBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        return (long) (this.entries.size() + 4);
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        for (SampleDependencyTypeBox$Entry access$000 : this.entries) {
            IsoTypeWriter.writeUInt8(byteBuffer, SampleDependencyTypeBox$Entry.access$000(access$000));
        }
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        while (byteBuffer.remaining() > 0) {
            this.entries.add(new SampleDependencyTypeBox$Entry(IsoTypeReader.readUInt8(byteBuffer)));
        }
    }

    public List<SampleDependencyTypeBox$Entry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<SampleDependencyTypeBox$Entry> list) {
        this.entries = list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SampleDependencyTypeBox");
        stringBuilder.append("{entries=");
        stringBuilder.append(this.entries);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
