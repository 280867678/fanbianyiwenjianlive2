package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import java.nio.ByteBuffer;

public class TrackReferenceTypeBox extends AbstractBox {
    public static final String TYPE1 = "hint";
    public static final String TYPE2 = "cdsc";
    private long[] trackIds;

    public TrackReferenceTypeBox(String str) {
        super(str);
    }

    public long[] getTrackIds() {
        return this.trackIds;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining() / 4;
        this.trackIds = new long[remaining];
        for (int i = 0; i < remaining; i++) {
            this.trackIds[i] = IsoTypeReader.readUInt32(byteBuffer);
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        for (long writeUInt32 : this.trackIds) {
            IsoTypeWriter.writeUInt32(byteBuffer, writeUInt32);
        }
    }

    protected long getContentSize() {
        return (long) (this.trackIds.length * 4);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrackReferenceTypeBox[type=");
        stringBuilder.append(getType());
        for (int i = 0; i < this.trackIds.length; i++) {
            stringBuilder.append(";trackId");
            stringBuilder.append(i);
            stringBuilder.append("=");
            stringBuilder.append(this.trackIds[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
