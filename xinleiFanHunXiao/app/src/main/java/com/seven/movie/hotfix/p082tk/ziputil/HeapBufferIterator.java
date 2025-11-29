package com.seven.movie.hotfix.p082tk.ziputil;

import java.nio.ByteOrder;

/* renamed from: com.seven.movie.hotfix.tk.ziputil.HeapBufferIterator */
/* loaded from: classes12.dex */
public final class HeapBufferIterator extends BufferIterator {
    private final byte[] buffer;
    private final int byteCount;
    private final int offset;
    private final ByteOrder order;
    private int position;

    HeapBufferIterator(byte[] bArr, int i, int i2, ByteOrder byteOrder) {
        this.buffer = bArr;
        this.offset = i;
        this.byteCount = i2;
        this.order = byteOrder;
    }

    public static BufferIterator iterator(byte[] bArr, int i, int i2, ByteOrder byteOrder) {
        return new HeapBufferIterator(bArr, i, i2, byteOrder);
    }

    @Override // com.seven.movie.hotfix.p082tk.ziputil.BufferIterator
    public void seek(int i) {
        this.position = i;
    }

    @Override // com.seven.movie.hotfix.p082tk.ziputil.BufferIterator
    public void skip(int i) {
        this.position += i;
    }

    public void readByteArray(byte[] bArr, int i, int i2) {
        System.arraycopy(this.buffer, this.offset + this.position, bArr, i, i2);
        this.position += i2;
    }

    public byte readByte() {
        byte[] bArr = this.buffer;
        int i = this.offset;
        int i2 = this.position;
        byte b = bArr[i + i2];
        this.position = i2 + 1;
        return b;
    }

    @Override // com.seven.movie.hotfix.p082tk.ziputil.BufferIterator
    public int readInt() {
        int peekInt = Memory.peekInt(this.buffer, this.offset + this.position, this.order);
        this.position += 4;
        return peekInt;
    }

    @Override // com.seven.movie.hotfix.p082tk.ziputil.BufferIterator
    public short readShort() {
        short peekShort = Memory.peekShort(this.buffer, this.offset + this.position, this.order);
        this.position += 2;
        return peekShort;
    }
}
