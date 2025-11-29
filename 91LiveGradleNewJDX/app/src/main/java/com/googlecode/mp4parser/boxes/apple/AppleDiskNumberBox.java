package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class AppleDiskNumberBox extends AppleDataBox {

    /* renamed from: a  reason: collision with root package name */
    int f473a;

    /* renamed from: b  reason: collision with root package name */
    short f474b;

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected int getDataLength() {
        return 6;
    }

    public AppleDiskNumberBox() {
        super("disk", 0);
    }

    public int getA() {
        return this.f473a;
    }

    public void setA(int i) {
        this.f473a = i;
    }

    public short getB() {
        return this.f474b;
    }

    public void setB(short s) {
        this.f474b = s;
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(6);
        allocate.putInt(this.f473a);
        allocate.putShort(this.f474b);
        return allocate.array();
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected void parseData(ByteBuffer byteBuffer) {
        this.f473a = byteBuffer.getInt();
        this.f474b = byteBuffer.getShort();
    }
}
