package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class AppleDiskNumberBox extends AppleDataBox {

    /* renamed from: a  reason: collision with root package name */
    int f501a;

    /* renamed from: b  reason: collision with root package name */
    short f502b;

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected int getDataLength() {
        return 6;
    }

    public AppleDiskNumberBox() {
        super("disk", 0);
    }

    public int getA() {
        return this.f501a;
    }

    public void setA(int i) {
        this.f501a = i;
    }

    public short getB() {
        return this.f502b;
    }

    public void setB(short s) {
        this.f502b = s;
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(6);
        allocate.putInt(this.f501a);
        allocate.putShort(this.f502b);
        return allocate.array();
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected void parseData(ByteBuffer byteBuffer) {
        this.f501a = byteBuffer.getInt();
        this.f502b = byteBuffer.getShort();
    }
}
