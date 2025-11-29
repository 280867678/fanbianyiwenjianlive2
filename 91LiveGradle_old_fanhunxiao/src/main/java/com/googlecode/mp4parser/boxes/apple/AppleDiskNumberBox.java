package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

public class AppleDiskNumberBox extends AppleDataBox {

    /* renamed from: a */
    int f1399a;

    /* renamed from: b */
    short f1400b;

    /* access modifiers changed from: protected */
    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    public int getDataLength() {
        return 6;
    }

    public AppleDiskNumberBox() {
        super("disk", 0);
    }

    public int getA() {
        return this.f1399a;
    }

    public void setA(int i) {
        this.f1399a = i;
    }

    public short getB() {
        return this.f1400b;
    }

    public void setB(short s) {
        this.f1400b = s;
    }

    /* access modifiers changed from: protected */
    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    public byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(6);
        allocate.putInt(this.f1399a);
        allocate.putShort(this.f1400b);
        return allocate.array();
    }

    /* access modifiers changed from: protected */
    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    public void parseData(ByteBuffer byteBuffer) {
        this.f1399a = byteBuffer.getInt();
        this.f1400b = byteBuffer.getShort();
    }
}
