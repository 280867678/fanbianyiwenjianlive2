package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public class AppleTrackNumberBox extends AppleDataBox {

    /* renamed from: a */
    int f1223a;

    /* renamed from: b */
    int f1224b;

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected int getDataLength() {
        return 8;
    }

    public AppleTrackNumberBox() {
        super("trkn", 0);
    }

    public int getA() {
        return this.f1223a;
    }

    public void setA(int i) {
        this.f1223a = i;
    }

    public int getB() {
        return this.f1224b;
    }

    public void setB(int i) {
        this.f1224b = i;
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(this.f1223a);
        allocate.putInt(this.f1224b);
        return allocate.array();
    }

    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    protected void parseData(ByteBuffer byteBuffer) {
        this.f1223a = byteBuffer.getInt();
        this.f1224b = byteBuffer.getInt();
    }
}
