package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

public class AppleDiskNumberBox extends AppleDataBox {
    int a;
    short b;

    protected int getDataLength() {
        return 6;
    }

    public AppleDiskNumberBox() {
        super("disk", 0);
    }

    public int getA() {
        return this.a;
    }

    public void setA(int i) {
        this.a = i;
    }

    public short getB() {
        return this.b;
    }

    public void setB(short s) {
        this.b = s;
    }

    protected byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(6);
        allocate.putInt(this.a);
        allocate.putShort(this.b);
        return allocate.array();
    }

    protected void parseData(ByteBuffer byteBuffer) {
        this.a = byteBuffer.getInt();
        this.b = byteBuffer.getShort();
    }
}
