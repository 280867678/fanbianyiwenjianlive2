package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;

public class VideoMediaHeaderBox extends AbstractMediaHeaderBox {
    public static final String TYPE = "vmhd";
    private int graphicsmode = 0;
    private int[] opcolor = new int[]{0, 0, 0};

    protected long getContentSize() {
        return 12;
    }

    public VideoMediaHeaderBox() {
        super(TYPE);
        setFlags(1);
    }

    public int getGraphicsmode() {
        return this.graphicsmode;
    }

    public int[] getOpcolor() {
        return this.opcolor;
    }

    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.graphicsmode = IsoTypeReader.readUInt16(byteBuffer);
        this.opcolor = new int[3];
        for (int i = 0; i < 3; i++) {
            this.opcolor[i] = IsoTypeReader.readUInt16(byteBuffer);
        }
    }

    protected void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt16(byteBuffer, this.graphicsmode);
        for (int writeUInt16 : this.opcolor) {
            IsoTypeWriter.writeUInt16(byteBuffer, writeUInt16);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoMediaHeaderBox[graphicsmode=");
        stringBuilder.append(getGraphicsmode());
        stringBuilder.append(";opcolor0=");
        stringBuilder.append(getOpcolor()[0]);
        stringBuilder.append(";opcolor1=");
        stringBuilder.append(getOpcolor()[1]);
        stringBuilder.append(";opcolor2=");
        stringBuilder.append(getOpcolor()[2]);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public void setOpcolor(int[] iArr) {
        this.opcolor = iArr;
    }

    public void setGraphicsmode(int i) {
        this.graphicsmode = i;
    }
}
