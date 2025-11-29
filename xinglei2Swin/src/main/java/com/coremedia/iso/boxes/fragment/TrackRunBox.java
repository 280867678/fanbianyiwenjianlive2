package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class TrackRunBox extends AbstractFullBox {
    public static final String TYPE = "trun";
    private int dataOffset;
    private List<TrackRunBox$Entry> entries = new ArrayList();
    private SampleFlags firstSampleFlags;

    public List<TrackRunBox$Entry> getEntries() {
        return this.entries;
    }

    public void setDataOffset(int i) {
        if (i == -1) {
            setFlags(getFlags() & 16777214);
        } else {
            setFlags(getFlags() | 1);
        }
        this.dataOffset = i;
    }

    public long[] getSampleCompositionTimeOffsets() {
        if (!isSampleCompositionTimeOffsetPresent()) {
            return null;
        }
        long[] jArr = new long[this.entries.size()];
        for (int i = 0; i < jArr.length; i++) {
            jArr[i] = ((TrackRunBox$Entry) this.entries.get(i)).getSampleCompositionTimeOffset();
        }
        return jArr;
    }

    public TrackRunBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        int flags = getFlags();
        long j = (flags & 1) == 1 ? 12 : 8;
        if ((flags & 4) == 4) {
            j += 4;
        }
        long j2 = 0;
        if ((flags & 256) == 256) {
            j2 = 4;
        }
        if ((flags & 512) == 512) {
            j2 += 4;
        }
        if ((flags & 1024) == 1024) {
            j2 += 4;
        }
        if ((flags & 2048) == 2048) {
            j2 += 4;
        }
        return j + (j2 * ((long) this.entries.size()));
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt32(byteBuffer, (long) this.entries.size());
        int flags = getFlags();
        if ((flags & 1) == 1) {
            IsoTypeWriter.writeUInt32(byteBuffer, (long) this.dataOffset);
        }
        if ((flags & 4) == 4) {
            this.firstSampleFlags.getContent(byteBuffer);
        }
        for (TrackRunBox$Entry trackRunBox$Entry : this.entries) {
            if ((flags & 256) == 256) {
                IsoTypeWriter.writeUInt32(byteBuffer, TrackRunBox$Entry.access$000(trackRunBox$Entry));
            }
            if ((flags & 512) == 512) {
                IsoTypeWriter.writeUInt32(byteBuffer, TrackRunBox$Entry.access$100(trackRunBox$Entry));
            }
            if ((flags & 1024) == 1024) {
                TrackRunBox$Entry.access$200(trackRunBox$Entry).getContent(byteBuffer);
            }
            if ((flags & 2048) == 2048) {
                if (getVersion() == 0) {
                    IsoTypeWriter.writeUInt32(byteBuffer, TrackRunBox$Entry.access$300(trackRunBox$Entry));
                } else {
                    byteBuffer.putInt((int) TrackRunBox$Entry.access$300(trackRunBox$Entry));
                }
            }
        }
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        long readUInt32 = IsoTypeReader.readUInt32(byteBuffer);
        if ((getFlags() & 1) == 1) {
            this.dataOffset = CastUtils.l2i(IsoTypeReader.readUInt32(byteBuffer));
        } else {
            this.dataOffset = -1;
        }
        if ((getFlags() & 4) == 4) {
            this.firstSampleFlags = new SampleFlags(byteBuffer);
        }
        for (int i = 0; ((long) i) < readUInt32; i++) {
            TrackRunBox$Entry trackRunBox$Entry = new TrackRunBox$Entry();
            if ((getFlags() & 256) == 256) {
                TrackRunBox$Entry.access$002(trackRunBox$Entry, IsoTypeReader.readUInt32(byteBuffer));
            }
            if ((getFlags() & 512) == 512) {
                TrackRunBox$Entry.access$102(trackRunBox$Entry, IsoTypeReader.readUInt32(byteBuffer));
            }
            if ((getFlags() & 1024) == 1024) {
                TrackRunBox$Entry.access$202(trackRunBox$Entry, new SampleFlags(byteBuffer));
            }
            if ((getFlags() & 2048) == 2048) {
                TrackRunBox$Entry.access$302(trackRunBox$Entry, (long) byteBuffer.getInt());
            }
            this.entries.add(trackRunBox$Entry);
        }
    }

    public long getSampleCount() {
        return (long) this.entries.size();
    }

    public boolean isDataOffsetPresent() {
        return (getFlags() & 1) == 1;
    }

    public boolean isFirstSampleFlagsPresent() {
        return (getFlags() & 4) == 4;
    }

    public boolean isSampleSizePresent() {
        return (getFlags() & 512) == 512;
    }

    public boolean isSampleDurationPresent() {
        return (getFlags() & 256) == 256;
    }

    public boolean isSampleFlagsPresent() {
        return (getFlags() & 1024) == 1024;
    }

    public boolean isSampleCompositionTimeOffsetPresent() {
        return (getFlags() & 2048) == 2048;
    }

    public void setDataOffsetPresent(boolean z) {
        if (z) {
            setFlags(getFlags() | 1);
        } else {
            setFlags(getFlags() & true);
        }
    }

    public void setSampleSizePresent(boolean z) {
        if (z) {
            setFlags(getFlags() | 512);
        } else {
            setFlags(getFlags() & true);
        }
    }

    public void setSampleDurationPresent(boolean z) {
        if (z) {
            setFlags(getFlags() | 256);
        } else {
            setFlags(getFlags() & true);
        }
    }

    public void setSampleFlagsPresent(boolean z) {
        if (z) {
            setFlags(getFlags() | 1024);
        } else {
            setFlags(getFlags() & true);
        }
    }

    public void setSampleCompositionTimeOffsetPresent(boolean z) {
        if (z) {
            setFlags(getFlags() | 2048);
        } else {
            setFlags(getFlags() & true);
        }
    }

    public int getDataOffset() {
        return this.dataOffset;
    }

    public SampleFlags getFirstSampleFlags() {
        return this.firstSampleFlags;
    }

    public void setFirstSampleFlags(SampleFlags sampleFlags) {
        if (sampleFlags == null) {
            setFlags(getFlags() & 16777211);
        } else {
            setFlags(getFlags() | 4);
        }
        this.firstSampleFlags = sampleFlags;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrackRunBox");
        stringBuilder.append("{sampleCount=");
        stringBuilder.append(this.entries.size());
        stringBuilder.append(", dataOffset=");
        stringBuilder.append(this.dataOffset);
        stringBuilder.append(", dataOffsetPresent=");
        stringBuilder.append(isDataOffsetPresent());
        stringBuilder.append(", sampleSizePresent=");
        stringBuilder.append(isSampleSizePresent());
        stringBuilder.append(", sampleDurationPresent=");
        stringBuilder.append(isSampleDurationPresent());
        stringBuilder.append(", sampleFlagsPresentPresent=");
        stringBuilder.append(isSampleFlagsPresent());
        stringBuilder.append(", sampleCompositionTimeOffsetPresent=");
        stringBuilder.append(isSampleCompositionTimeOffsetPresent());
        stringBuilder.append(", firstSampleFlags=");
        stringBuilder.append(this.firstSampleFlags);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void setEntries(List<TrackRunBox$Entry> list) {
        this.entries = list;
    }
}
