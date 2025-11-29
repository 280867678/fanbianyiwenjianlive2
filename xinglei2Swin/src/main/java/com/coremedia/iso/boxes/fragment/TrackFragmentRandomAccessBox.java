package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeReaderVariable;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.IsoTypeWriterVariable;
import com.googlecode.mp4parser.AbstractFullBox;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TrackFragmentRandomAccessBox extends AbstractFullBox {
    public static final String TYPE = "tfra";
    private List<TrackFragmentRandomAccessBox$Entry> entries = Collections.emptyList();
    private int lengthSizeOfSampleNum = 2;
    private int lengthSizeOfTrafNum = 2;
    private int lengthSizeOfTrunNum = 2;
    private int reserved;
    private long trackId;

    public TrackFragmentRandomAccessBox() {
        super(TYPE);
    }

    protected long getContentSize() {
        int size;
        if (getVersion() == 1) {
            size = this.entries.size() * 16;
        } else {
            size = this.entries.size() * 8;
        }
        return (((16 + ((long) size)) + ((long) (this.lengthSizeOfTrafNum * this.entries.size()))) + ((long) (this.lengthSizeOfTrunNum * this.entries.size()))) + ((long) (this.lengthSizeOfSampleNum * this.entries.size()));
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.trackId = IsoTypeReader.readUInt32(byteBuffer);
        long readUInt32 = IsoTypeReader.readUInt32(byteBuffer);
        this.reserved = (int) (readUInt32 >> 6);
        this.lengthSizeOfTrafNum = (((int) (63 & readUInt32)) >> 4) + 1;
        this.lengthSizeOfTrunNum = (((int) (12 & readUInt32)) >> 2) + 1;
        this.lengthSizeOfSampleNum = ((int) (readUInt32 & 3)) + 1;
        readUInt32 = IsoTypeReader.readUInt32(byteBuffer);
        this.entries = new ArrayList();
        for (int i = 0; ((long) i) < readUInt32; i++) {
            TrackFragmentRandomAccessBox$Entry trackFragmentRandomAccessBox$Entry = new TrackFragmentRandomAccessBox$Entry();
            if (getVersion() == 1) {
                TrackFragmentRandomAccessBox$Entry.access$002(trackFragmentRandomAccessBox$Entry, IsoTypeReader.readUInt64(byteBuffer));
                TrackFragmentRandomAccessBox$Entry.access$102(trackFragmentRandomAccessBox$Entry, IsoTypeReader.readUInt64(byteBuffer));
            } else {
                TrackFragmentRandomAccessBox$Entry.access$002(trackFragmentRandomAccessBox$Entry, IsoTypeReader.readUInt32(byteBuffer));
                TrackFragmentRandomAccessBox$Entry.access$102(trackFragmentRandomAccessBox$Entry, IsoTypeReader.readUInt32(byteBuffer));
            }
            TrackFragmentRandomAccessBox$Entry.access$202(trackFragmentRandomAccessBox$Entry, IsoTypeReaderVariable.read(byteBuffer, this.lengthSizeOfTrafNum));
            TrackFragmentRandomAccessBox$Entry.access$302(trackFragmentRandomAccessBox$Entry, IsoTypeReaderVariable.read(byteBuffer, this.lengthSizeOfTrunNum));
            TrackFragmentRandomAccessBox$Entry.access$402(trackFragmentRandomAccessBox$Entry, IsoTypeReaderVariable.read(byteBuffer, this.lengthSizeOfSampleNum));
            this.entries.add(trackFragmentRandomAccessBox$Entry);
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt32(byteBuffer, this.trackId);
        IsoTypeWriter.writeUInt32(byteBuffer, ((((long) (this.reserved << 6)) | ((long) (((this.lengthSizeOfTrafNum - 1) & 3) << 4))) | ((long) (((this.lengthSizeOfTrunNum - 1) & 3) << 2))) | ((long) ((this.lengthSizeOfSampleNum - 1) & 3)));
        IsoTypeWriter.writeUInt32(byteBuffer, (long) this.entries.size());
        for (TrackFragmentRandomAccessBox$Entry trackFragmentRandomAccessBox$Entry : this.entries) {
            if (getVersion() == 1) {
                IsoTypeWriter.writeUInt64(byteBuffer, TrackFragmentRandomAccessBox$Entry.access$000(trackFragmentRandomAccessBox$Entry));
                IsoTypeWriter.writeUInt64(byteBuffer, TrackFragmentRandomAccessBox$Entry.access$100(trackFragmentRandomAccessBox$Entry));
            } else {
                IsoTypeWriter.writeUInt32(byteBuffer, TrackFragmentRandomAccessBox$Entry.access$000(trackFragmentRandomAccessBox$Entry));
                IsoTypeWriter.writeUInt32(byteBuffer, TrackFragmentRandomAccessBox$Entry.access$100(trackFragmentRandomAccessBox$Entry));
            }
            IsoTypeWriterVariable.write(TrackFragmentRandomAccessBox$Entry.access$200(trackFragmentRandomAccessBox$Entry), byteBuffer, this.lengthSizeOfTrafNum);
            IsoTypeWriterVariable.write(TrackFragmentRandomAccessBox$Entry.access$300(trackFragmentRandomAccessBox$Entry), byteBuffer, this.lengthSizeOfTrunNum);
            IsoTypeWriterVariable.write(TrackFragmentRandomAccessBox$Entry.access$400(trackFragmentRandomAccessBox$Entry), byteBuffer, this.lengthSizeOfSampleNum);
        }
    }

    public void setTrackId(long j) {
        this.trackId = j;
    }

    public void setLengthSizeOfTrafNum(int i) {
        this.lengthSizeOfTrafNum = i;
    }

    public void setLengthSizeOfTrunNum(int i) {
        this.lengthSizeOfTrunNum = i;
    }

    public void setLengthSizeOfSampleNum(int i) {
        this.lengthSizeOfSampleNum = i;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public int getReserved() {
        return this.reserved;
    }

    public int getLengthSizeOfTrafNum() {
        return this.lengthSizeOfTrafNum;
    }

    public int getLengthSizeOfTrunNum() {
        return this.lengthSizeOfTrunNum;
    }

    public int getLengthSizeOfSampleNum() {
        return this.lengthSizeOfSampleNum;
    }

    public long getNumberOfEntries() {
        return (long) this.entries.size();
    }

    public List<TrackFragmentRandomAccessBox$Entry> getEntries() {
        return Collections.unmodifiableList(this.entries);
    }

    public void setEntries(List<TrackFragmentRandomAccessBox$Entry> list) {
        this.entries = list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrackFragmentRandomAccessBox{trackId=");
        stringBuilder.append(this.trackId);
        stringBuilder.append(", entries=");
        stringBuilder.append(this.entries);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
