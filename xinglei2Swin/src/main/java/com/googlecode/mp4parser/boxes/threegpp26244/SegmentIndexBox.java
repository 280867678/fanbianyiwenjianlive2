package com.googlecode.mp4parser.boxes.threegpp26244;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class SegmentIndexBox extends AbstractFullBox {
    public static final String TYPE = "sidx";
    long earliestPresentationTime;
    List<SegmentIndexBox$Entry> entries = new ArrayList();
    long firstOffset;
    long referenceId;
    int reserved;
    long timeScale;

    public SegmentIndexBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        return (((12 + (getVersion() == 0 ? 8 : 16)) + 2) + 2) + ((long) (this.entries.size() * 12));
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt32(byteBuffer, this.referenceId);
        IsoTypeWriter.writeUInt32(byteBuffer, this.timeScale);
        if (getVersion() == 0) {
            IsoTypeWriter.writeUInt32(byteBuffer, this.earliestPresentationTime);
            IsoTypeWriter.writeUInt32(byteBuffer, this.firstOffset);
        } else {
            IsoTypeWriter.writeUInt64(byteBuffer, this.earliestPresentationTime);
            IsoTypeWriter.writeUInt64(byteBuffer, this.firstOffset);
        }
        IsoTypeWriter.writeUInt16(byteBuffer, this.reserved);
        IsoTypeWriter.writeUInt16(byteBuffer, this.entries.size());
        for (SegmentIndexBox$Entry segmentIndexBox$Entry : this.entries) {
            BitWriterBuffer bitWriterBuffer = new BitWriterBuffer(byteBuffer);
            bitWriterBuffer.writeBits(segmentIndexBox$Entry.getReferenceType(), 1);
            bitWriterBuffer.writeBits(segmentIndexBox$Entry.getReferencedSize(), 31);
            IsoTypeWriter.writeUInt32(byteBuffer, segmentIndexBox$Entry.getSubsegmentDuration());
            bitWriterBuffer = new BitWriterBuffer(byteBuffer);
            bitWriterBuffer.writeBits(segmentIndexBox$Entry.getStartsWithSap(), 1);
            bitWriterBuffer.writeBits(segmentIndexBox$Entry.getSapType(), 3);
            bitWriterBuffer.writeBits(segmentIndexBox$Entry.getSapDeltaTime(), 28);
        }
    }

    protected void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.referenceId = IsoTypeReader.readUInt32(byteBuffer);
        this.timeScale = IsoTypeReader.readUInt32(byteBuffer);
        if (getVersion() == 0) {
            this.earliestPresentationTime = IsoTypeReader.readUInt32(byteBuffer);
            this.firstOffset = IsoTypeReader.readUInt32(byteBuffer);
        } else {
            this.earliestPresentationTime = IsoTypeReader.readUInt64(byteBuffer);
            this.firstOffset = IsoTypeReader.readUInt64(byteBuffer);
        }
        this.reserved = IsoTypeReader.readUInt16(byteBuffer);
        int readUInt16 = IsoTypeReader.readUInt16(byteBuffer);
        for (int i = 0; i < readUInt16; i++) {
            BitReaderBuffer bitReaderBuffer = new BitReaderBuffer(byteBuffer);
            SegmentIndexBox$Entry segmentIndexBox$Entry = new SegmentIndexBox$Entry();
            segmentIndexBox$Entry.setReferenceType((byte) bitReaderBuffer.readBits(1));
            segmentIndexBox$Entry.setReferencedSize(bitReaderBuffer.readBits(31));
            segmentIndexBox$Entry.setSubsegmentDuration(IsoTypeReader.readUInt32(byteBuffer));
            bitReaderBuffer = new BitReaderBuffer(byteBuffer);
            segmentIndexBox$Entry.setStartsWithSap((byte) bitReaderBuffer.readBits(1));
            segmentIndexBox$Entry.setSapType((byte) bitReaderBuffer.readBits(3));
            segmentIndexBox$Entry.setSapDeltaTime(bitReaderBuffer.readBits(28));
            this.entries.add(segmentIndexBox$Entry);
        }
    }

    public List<SegmentIndexBox$Entry> getEntries() {
        return this.entries;
    }

    public void setEntries(List<SegmentIndexBox$Entry> list) {
        this.entries = list;
    }

    public long getReferenceId() {
        return this.referenceId;
    }

    public void setReferenceId(long j) {
        this.referenceId = j;
    }

    public long getTimeScale() {
        return this.timeScale;
    }

    public void setTimeScale(long j) {
        this.timeScale = j;
    }

    public long getEarliestPresentationTime() {
        return this.earliestPresentationTime;
    }

    public void setEarliestPresentationTime(long j) {
        this.earliestPresentationTime = j;
    }

    public long getFirstOffset() {
        return this.firstOffset;
    }

    public void setFirstOffset(long j) {
        this.firstOffset = j;
    }

    public int getReserved() {
        return this.reserved;
    }

    public void setReserved(int i) {
        this.reserved = i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SegmentIndexBox{entries=");
        stringBuilder.append(this.entries);
        stringBuilder.append(", referenceId=");
        stringBuilder.append(this.referenceId);
        stringBuilder.append(", timeScale=");
        stringBuilder.append(this.timeScale);
        stringBuilder.append(", earliestPresentationTime=");
        stringBuilder.append(this.earliestPresentationTime);
        stringBuilder.append(", firstOffset=");
        stringBuilder.append(this.firstOffset);
        stringBuilder.append(", reserved=");
        stringBuilder.append(this.reserved);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
