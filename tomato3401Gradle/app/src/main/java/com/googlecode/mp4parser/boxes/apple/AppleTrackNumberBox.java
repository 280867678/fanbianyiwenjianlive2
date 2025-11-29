package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class AppleTrackNumberBox extends AppleDataBox {

    /* renamed from: a  reason: collision with root package name */
    int f503a;

    /* renamed from: b  reason: collision with root package name */
    int f504b;

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected int getDataLength() {
        return 8;
    }

    public AppleTrackNumberBox() {
        super("trkn", 0);
    }

    public int getA() {
        return this.f503a;
    }

    public void setA(int i) {
        this.f503a = i;
    }

    public int getB() {
        return this.f504b;
    }

    public void setB(int i) {
        this.f504b = i;
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(this.f503a);
        allocate.putInt(this.f504b);
        return allocate.array();
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected void parseData(ByteBuffer byteBuffer) {
        this.f503a = byteBuffer.getInt();
        this.f504b = byteBuffer.getInt();
    }
}
