package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public class AppleDiskNumberBox extends AppleDataBox {

    /* renamed from: a */
    int f1220a;

    /* renamed from: b */
    short f1221b;

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected int getDataLength() {
        return 6;
    }

    public AppleDiskNumberBox() {
        super("disk", 0);
    }

    public int getA() {
        return this.f1220a;
    }

    public void setA(int i) {
        this.f1220a = i;
    }

    public short getB() {
        return this.f1221b;
    }

    public void setB(short s) {
        this.f1221b = s;
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(6);
        allocate.putInt(this.f1220a);
        allocate.putShort(this.f1221b);
        return allocate.array();
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected void parseData(ByteBuffer byteBuffer) {
        this.f1220a = byteBuffer.getInt();
        this.f1221b = byteBuffer.getShort();
    }
}
