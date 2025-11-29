package com.googlecode.mp4parser.boxes.apple;

import java.nio.ByteBuffer;

public class AppleTrackNumberBox extends AppleDataBox {

    /* renamed from: a */
    int f1402a;

    /* renamed from: b */
    int f1403b;

    /* access modifiers changed from: protected */
    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    public int getDataLength() {
        return 8;
    }

    public AppleTrackNumberBox() {
        super("trkn", 0);
    }

    public int getA() {
        return this.f1402a;
    }

    public void setA(int i) {
        this.f1402a = i;
    }

    public int getB() {
        return this.f1403b;
    }

    public void setB(int i) {
        this.f1403b = i;
    }

    /* access modifiers changed from: protected */
    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    public byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(this.f1402a);
        allocate.putInt(this.f1403b);
        return allocate.array();
    }

    /* access modifiers changed from: protected */
    @Override // com.googlecode.mp4parser.boxes.apple.AppleDataBox
    public void parseData(ByteBuffer byteBuffer) {
        this.f1402a = byteBuffer.getInt();
        this.f1403b = byteBuffer.getInt();
    }
}
