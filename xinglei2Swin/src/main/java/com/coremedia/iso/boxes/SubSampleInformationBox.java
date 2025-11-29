package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.SubSampleInformationBox.SubSampleEntry.SubsampleEntry;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class SubSampleInformationBox extends AbstractFullBox {
    public static final String TYPE = "subs";
    private List<SubSampleInformationBox$SubSampleEntry> entries = new ArrayList();

    public SubSampleInformationBox() {
        super(TYPE);
    }

    public List<SubSampleInformationBox$SubSampleEntry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<SubSampleInformationBox$SubSampleEntry> list) {
        this.entries = list;
    }

    protected long getContentSize() {
        long j = 8;
        for (SubSampleInformationBox$SubSampleEntry subsampleEntries : this.entries) {
            j = (j + 4) + 2;
            for (int i = 0; i < subsampleEntries.getSubsampleEntries().size(); i++) {
                j = ((getVersion() == 1 ? j + 4 : j + 2) + 2) + 4;
            }
        }
        return j;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        long readUInt32 = IsoTypeReader.readUInt32(byteBuffer);
        for (int i = 0; ((long) i) < readUInt32; i++) {
            SubSampleInformationBox$SubSampleEntry subSampleInformationBox$SubSampleEntry = new SubSampleInformationBox$SubSampleEntry();
            subSampleInformationBox$SubSampleEntry.setSampleDelta(IsoTypeReader.readUInt32(byteBuffer));
            int readUInt16 = IsoTypeReader.readUInt16(byteBuffer);
            for (int i2 = 0; i2 < readUInt16; i2++) {
                SubsampleEntry subsampleEntry = new SubsampleEntry();
                subsampleEntry.setSubsampleSize(getVersion() == 1 ? IsoTypeReader.readUInt32(byteBuffer) : (long) IsoTypeReader.readUInt16(byteBuffer));
                subsampleEntry.setSubsamplePriority(IsoTypeReader.readUInt8(byteBuffer));
                subsampleEntry.setDiscardable(IsoTypeReader.readUInt8(byteBuffer));
                subsampleEntry.setReserved(IsoTypeReader.readUInt32(byteBuffer));
                subSampleInformationBox$SubSampleEntry.getSubsampleEntries().add(subsampleEntry);
            }
            this.entries.add(subSampleInformationBox$SubSampleEntry);
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt32(byteBuffer, (long) this.entries.size());
        for (SubSampleInformationBox$SubSampleEntry subSampleInformationBox$SubSampleEntry : this.entries) {
            IsoTypeWriter.writeUInt32(byteBuffer, subSampleInformationBox$SubSampleEntry.getSampleDelta());
            IsoTypeWriter.writeUInt16(byteBuffer, subSampleInformationBox$SubSampleEntry.getSubsampleCount());
            for (SubsampleEntry subsampleEntry : subSampleInformationBox$SubSampleEntry.getSubsampleEntries()) {
                if (getVersion() == 1) {
                    IsoTypeWriter.writeUInt32(byteBuffer, subsampleEntry.getSubsampleSize());
                } else {
                    IsoTypeWriter.writeUInt16(byteBuffer, CastUtils.l2i(subsampleEntry.getSubsampleSize()));
                }
                IsoTypeWriter.writeUInt8(byteBuffer, subsampleEntry.getSubsamplePriority());
                IsoTypeWriter.writeUInt8(byteBuffer, subsampleEntry.getDiscardable());
                IsoTypeWriter.writeUInt32(byteBuffer, subsampleEntry.getReserved());
            }
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubSampleInformationBox{entryCount=");
        stringBuilder.append(this.entries.size());
        stringBuilder.append(", entries=");
        stringBuilder.append(this.entries);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
