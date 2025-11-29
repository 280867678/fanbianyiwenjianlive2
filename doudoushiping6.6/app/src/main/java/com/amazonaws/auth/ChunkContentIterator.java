package com.amazonaws.auth;

/* loaded from: classes2.dex */
class ChunkContentIterator {

    /* renamed from: a */
    private final byte[] f6012a;

    /* renamed from: b */
    private int f6013b;

    public ChunkContentIterator(byte[] bArr) {
        this.f6012a = bArr;
    }

    /* renamed from: a */
    public boolean m66230a() {
        return this.f6013b < this.f6012a.length;
    }

    /* renamed from: a */
    public int m66229a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (!m66230a()) {
            return -1;
        }
        int min = Math.min(this.f6012a.length - this.f6013b, i2);
        System.arraycopy(this.f6012a, this.f6013b, bArr, i, min);
        this.f6013b += min;
        return min;
    }
}
