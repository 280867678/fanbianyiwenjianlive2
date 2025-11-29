package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public abstract class AbstractByteHasher extends AbstractHasher {

    /* renamed from: a */
    public final ByteBuffer f25825a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    /* renamed from: b */
    public abstract void mo17339b(byte b);

    /* renamed from: b */
    public void mo17343b(byte[] bArr) {
        mo17338b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public void mo17338b(byte[] bArr, int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            mo17339b(bArr[i3]);
        }
    }

    /* renamed from: b */
    public final Hasher m17400b(int i) {
        try {
            mo17338b(this.f25825a.array(), 0, i);
            return this;
        } finally {
            this.f25825a.clear();
        }
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17316a(byte b) {
        mo17339b(b);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17311a(byte[] bArr) {
        Preconditions.m19035a(bArr);
        mo17343b(bArr);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17310a(byte[] bArr, int i, int i2) {
        Preconditions.m19021b(i, i + i2, bArr.length);
        mo17338b(bArr, i, i2);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17315a(int i) {
        this.f25825a.putInt(i);
        m17400b(4);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17314a(long j) {
        this.f25825a.putLong(j);
        m17400b(8);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher
    /* renamed from: a */
    public Hasher mo17318a(char c) {
        this.f25825a.putChar(c);
        m17400b(2);
        return this;
    }
}
