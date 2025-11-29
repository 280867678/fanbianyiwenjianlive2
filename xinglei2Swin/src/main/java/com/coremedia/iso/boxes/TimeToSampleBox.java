package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.util.CastUtils;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public class TimeToSampleBox extends AbstractFullBox {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TYPE = "stts";
    static Map<List<TimeToSampleBox$Entry>, SoftReference<long[]>> cache = new WeakHashMap();
    List<TimeToSampleBox$Entry> entries = Collections.emptyList();

    public TimeToSampleBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        return (long) ((this.entries.size() * 8) + 8);
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int l2i = CastUtils.l2i(IsoTypeReader.readUInt32(byteBuffer));
        this.entries = new ArrayList(l2i);
        for (int i = 0; i < l2i; i++) {
            this.entries.add(new TimeToSampleBox$Entry(IsoTypeReader.readUInt32(byteBuffer), IsoTypeReader.readUInt32(byteBuffer)));
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt32(byteBuffer, (long) this.entries.size());
        for (TimeToSampleBox$Entry timeToSampleBox$Entry : this.entries) {
            IsoTypeWriter.writeUInt32(byteBuffer, timeToSampleBox$Entry.getCount());
            IsoTypeWriter.writeUInt32(byteBuffer, timeToSampleBox$Entry.getDelta());
        }
    }

    public List<TimeToSampleBox$Entry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<TimeToSampleBox$Entry> list) {
        this.entries = list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TimeToSampleBox[entryCount=");
        stringBuilder.append(this.entries.size());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public static synchronized long[] blowupTimeToSamples(List<TimeToSampleBox$Entry> list) {
        synchronized (TimeToSampleBox.class) {
            SoftReference softReference = (SoftReference) cache.get(list);
            if (softReference != null) {
                long[] jArr = (long[]) softReference.get();
                if (jArr != null) {
                    return jArr;
                }
            }
            long j = 0;
            for (TimeToSampleBox$Entry count : list) {
                j += count.getCount();
            }
            Object obj = new long[((int) j)];
            int i = 0;
            for (TimeToSampleBox$Entry timeToSampleBox$Entry : list) {
                int i2 = i;
                i = 0;
                while (((long) i) < timeToSampleBox$Entry.getCount()) {
                    int i3 = i2 + 1;
                    obj[i2] = timeToSampleBox$Entry.getDelta();
                    i++;
                    i2 = i3;
                }
                i = i2;
            }
            cache.put(list, new SoftReference(obj));
            return obj;
        }
    }
}
