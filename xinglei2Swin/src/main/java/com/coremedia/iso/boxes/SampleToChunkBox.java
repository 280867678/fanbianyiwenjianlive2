package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class SampleToChunkBox extends AbstractFullBox {
    public static final String TYPE = "stsc";
    List<SampleToChunkBox$Entry> entries = Collections.emptyList();

    public SampleToChunkBox() {
        super(TYPE);
    }

    public List<SampleToChunkBox$Entry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<SampleToChunkBox$Entry> list) {
        this.entries = list;
    }

    protected long getContentSize() {
        return (long) ((this.entries.size() * 12) + 8);
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int l2i = CastUtils.l2i(IsoTypeReader.readUInt32(byteBuffer));
        this.entries = new ArrayList(l2i);
        for (int i = 0; i < l2i; i++) {
            this.entries.add(new SampleToChunkBox$Entry(IsoTypeReader.readUInt32(byteBuffer), IsoTypeReader.readUInt32(byteBuffer), IsoTypeReader.readUInt32(byteBuffer)));
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt32(byteBuffer, (long) this.entries.size());
        for (SampleToChunkBox$Entry sampleToChunkBox$Entry : this.entries) {
            IsoTypeWriter.writeUInt32(byteBuffer, sampleToChunkBox$Entry.getFirstChunk());
            IsoTypeWriter.writeUInt32(byteBuffer, sampleToChunkBox$Entry.getSamplesPerChunk());
            IsoTypeWriter.writeUInt32(byteBuffer, sampleToChunkBox$Entry.getSampleDescriptionIndex());
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SampleToChunkBox[entryCount=");
        stringBuilder.append(this.entries.size());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public long[] blowup(int i) {
        i = new long[i];
        List linkedList = new LinkedList(this.entries);
        Collections.reverse(linkedList);
        Iterator it = linkedList.iterator();
        SampleToChunkBox$Entry sampleToChunkBox$Entry = (SampleToChunkBox$Entry) it.next();
        for (int length = i.length; length > 1; length--) {
            i[length - 1] = sampleToChunkBox$Entry.getSamplesPerChunk();
            if (((long) length) == sampleToChunkBox$Entry.getFirstChunk()) {
                sampleToChunkBox$Entry = (SampleToChunkBox$Entry) it.next();
            }
        }
        i[0] = sampleToChunkBox$Entry.getSamplesPerChunk();
        return i;
    }
}
