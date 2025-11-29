package com.bytedance.pangle.res.a;

import java.io.DataInput;

/* loaded from: classes7.dex */
public abstract class f implements DataInput {

    /* renamed from: a  reason: collision with root package name */
    public final i f995a;

    public f(i iVar) {
        this.f995a = iVar;
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) {
        return this.f995a.skipBytes(i);
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() {
        return this.f995a.readUnsignedShort();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        return this.f995a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public String readUTF() {
        return this.f995a.readUTF();
    }

    @Override // java.io.DataInput
    public short readShort() {
        return this.f995a.readShort();
    }

    @Override // java.io.DataInput
    public long readLong() {
        return this.f995a.readLong();
    }

    @Override // java.io.DataInput
    public String readLine() {
        return this.f995a.readLine();
    }

    @Override // java.io.DataInput
    public int readInt() {
        return this.f995a.readInt();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) {
        this.f995a.readFully(bArr, i, i2);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) {
        this.f995a.readFully(bArr);
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return this.f995a.readFloat();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return this.f995a.readDouble();
    }

    @Override // java.io.DataInput
    public char readChar() {
        return this.f995a.readChar();
    }

    @Override // java.io.DataInput
    public byte readByte() {
        return this.f995a.readByte();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        return this.f995a.readBoolean();
    }
}
