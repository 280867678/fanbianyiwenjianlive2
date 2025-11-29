package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.util.CastUtils;
import com.mp4parser.iso14496.part15.StepwiseTemporalLayerEntry;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.mp4parser.iso14496.part15.TemporalLayerSampleGroup;
import com.mp4parser.iso14496.part15.TemporalSubLayerSampleGroup;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

public class SampleGroupDescriptionBox extends AbstractFullBox {
    public static final String TYPE = "sgpd";
    private int defaultLength;
    private List<GroupEntry> groupEntries = new LinkedList();

    public SampleGroupDescriptionBox() {
        super(TYPE);
        setVersion(1);
    }

    protected long getContentSize() {
        long j = (getVersion() == 1 ? 12 : 8) + 4;
        for (GroupEntry groupEntry : this.groupEntries) {
            if (getVersion() == 1 && this.defaultLength == 0) {
                j += 4;
            }
            j += (long) groupEntry.size();
        }
        return j;
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.put(IsoFile.fourCCtoBytes(((GroupEntry) this.groupEntries.get(0)).getType()));
        if (getVersion() == 1) {
            IsoTypeWriter.writeUInt32(byteBuffer, (long) this.defaultLength);
        }
        IsoTypeWriter.writeUInt32(byteBuffer, (long) this.groupEntries.size());
        for (GroupEntry groupEntry : this.groupEntries) {
            if (getVersion() == 1 && this.defaultLength == 0) {
                IsoTypeWriter.writeUInt32(byteBuffer, (long) groupEntry.get().limit());
            }
            byteBuffer.put(groupEntry.get());
        }
    }

    protected void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        if (getVersion() == 1) {
            String read4cc = IsoTypeReader.read4cc(byteBuffer);
            if (getVersion() == 1) {
                this.defaultLength = CastUtils.l2i(IsoTypeReader.readUInt32(byteBuffer));
            }
            long readUInt32 = IsoTypeReader.readUInt32(byteBuffer);
            while (true) {
                long j = readUInt32 - 1;
                if (readUInt32 > 0) {
                    int i = this.defaultLength;
                    if (getVersion() == 1) {
                        if (this.defaultLength == 0) {
                            i = CastUtils.l2i(IsoTypeReader.readUInt32(byteBuffer));
                        }
                        int position = byteBuffer.position() + i;
                        ByteBuffer slice = byteBuffer.slice();
                        slice.limit(i);
                        this.groupEntries.add(parseGroupEntry(slice, read4cc));
                        byteBuffer.position(position);
                        readUInt32 = j;
                    } else {
                        throw new RuntimeException("This should be implemented");
                    }
                }
                return;
            }
        }
        throw new RuntimeException("SampleGroupDescriptionBox are only supported in version 1");
    }

    private GroupEntry parseGroupEntry(ByteBuffer byteBuffer, String str) {
        if (RollRecoveryEntry.TYPE.equals(str)) {
            str = new RollRecoveryEntry();
        } else if (RateShareEntry.TYPE.equals(str)) {
            str = new RateShareEntry();
        } else if (CencSampleEncryptionInformationGroupEntry.TYPE.equals(str)) {
            str = new CencSampleEncryptionInformationGroupEntry();
        } else if (VisualRandomAccessEntry.TYPE.equals(str)) {
            str = new VisualRandomAccessEntry();
        } else if (TemporalLevelEntry.TYPE.equals(str)) {
            str = new TemporalLevelEntry();
        } else if (SyncSampleEntry.TYPE.equals(str)) {
            str = new SyncSampleEntry();
        } else if (TemporalLayerSampleGroup.TYPE.equals(str)) {
            str = new TemporalLayerSampleGroup();
        } else if (TemporalSubLayerSampleGroup.TYPE.equals(str)) {
            str = new TemporalSubLayerSampleGroup();
        } else if (StepwiseTemporalLayerEntry.TYPE.equals(str)) {
            str = new StepwiseTemporalLayerEntry();
        } else {
            str = new UnknownEntry(str);
        }
        str.parse(byteBuffer);
        return str;
    }

    public int getDefaultLength() {
        return this.defaultLength;
    }

    public void setDefaultLength(int i) {
        this.defaultLength = i;
    }

    public List<GroupEntry> getGroupEntries() {
        return this.groupEntries;
    }

    public void setGroupEntries(List<GroupEntry> list) {
        this.groupEntries = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (SampleGroupDescriptionBox.class == obj.getClass()) {
                SampleGroupDescriptionBox sampleGroupDescriptionBox = (SampleGroupDescriptionBox) obj;
                if (this.defaultLength != sampleGroupDescriptionBox.defaultLength) {
                    return false;
                }
                List list = this.groupEntries;
                obj = sampleGroupDescriptionBox.groupEntries;
                if (list == null) {
                    return obj == null;
                } else {
                    if (list.equals(obj) == null) {
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i = 0;
        int i2 = (this.defaultLength + 0) * 31;
        List list = this.groupEntries;
        if (list != null) {
            i = list.hashCode();
        }
        return i2 + i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SampleGroupDescriptionBox{groupingType='");
        stringBuilder.append(this.groupEntries.size() > 0 ? ((GroupEntry) this.groupEntries.get(0)).getType() : "????");
        stringBuilder.append('\'');
        stringBuilder.append(", defaultLength=");
        stringBuilder.append(this.defaultLength);
        stringBuilder.append(", groupEntries=");
        stringBuilder.append(this.groupEntries);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
