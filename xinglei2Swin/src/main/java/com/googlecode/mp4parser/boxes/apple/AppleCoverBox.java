package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

public class AppleCoverBox extends AppleDataBox {
    private static final int IMAGE_TYPE_JPG = 13;
    private static final int IMAGE_TYPE_PNG = 14;
    private byte[] data;

    public AppleCoverBox() {
        super("covr", 1);
    }

    public byte[] getCoverData() {
        return this.data;
    }

    public void setJpg(byte[] bArr) {
        setImageData(bArr, 13);
    }

    public void setPng(byte[] bArr) {
        setImageData(bArr, 14);
    }

    protected byte[] writeData() {
        return this.data;
    }

    protected void parseData(ByteBuffer byteBuffer) {
        this.data = new byte[byteBuffer.limit()];
        byteBuffer.get(this.data);
    }

    protected int getDataLength() {
        return this.data.length;
    }

    private void setImageData(byte[] bArr, int i) {
        this.data = bArr;
        this.dataType = i;
    }
}
