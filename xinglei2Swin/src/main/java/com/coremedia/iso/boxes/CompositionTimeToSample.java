package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompositionTimeToSample extends AbstractFullBox {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE = "ctts";
    List<CompositionTimeToSample$Entry> entries = Collections.emptyList();

    public CompositionTimeToSample() {
        super(TYPE);
    }

    protected long getContentSize() {
        return (long) ((this.entries.size() * 8) + 8);
    }

    public List<CompositionTimeToSample$Entry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<CompositionTimeToSample$Entry> list) {
        this.entries = list;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int l2i = CastUtils.l2i(IsoTypeReader.readUInt32(byteBuffer));
        this.entries = new ArrayList(l2i);
        for (int i = 0; i < l2i; i++) {
            this.entries.add(new CompositionTimeToSample$Entry(CastUtils.l2i(IsoTypeReader.readUInt32(byteBuffer)), byteBuffer.getInt()));
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt32(byteBuffer, (long) this.entries.size());
        for (CompositionTimeToSample$Entry compositionTimeToSample$Entry : this.entries) {
            IsoTypeWriter.writeUInt32(byteBuffer, (long) compositionTimeToSample$Entry.getCount());
            byteBuffer.putInt(compositionTimeToSample$Entry.getOffset());
        }
    }

    public static int[] blowupCompositionTimes(List<CompositionTimeToSample$Entry> list) {
        long j = 0;
        for (CompositionTimeToSample$Entry count : list) {
            j += (long) count.getCount();
        }
        int[] iArr = new int[((int) j)];
        int i = 0;
        for (CompositionTimeToSample$Entry count2 : list) {
            int i2 = i;
            i = 0;
            while (i < count2.getCount()) {
                int i3 = i2 + 1;
                iArr[i2] = count2.getOffset();
                i++;
                i2 = i3;
            }
            i = i2;
        }
        return iArr;
    }
}
