package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public abstract class AbstractStreamingHasher extends AbstractHasher {

    /* renamed from: a */
    public final ByteBuffer f25829a;

    /* renamed from: b */
    public final int f25830b;

    /* renamed from: c */
    public final int f25831c;

    public AbstractStreamingHasher(int i) {
        this(i, i);
    }

    /* renamed from: a */
    public abstract void mo17307a(ByteBuffer byteBuffer);

    /* renamed from: b */
    public abstract HashCode mo17306b();

    /* renamed from: b */
    public void mo17303b(ByteBuffer byteBuffer) {
        byteBuffer.position(byteBuffer.limit());
        byteBuffer.limit(this.f25831c + 7);
        while (true) {
            int position = byteBuffer.position();
            int i = this.f25831c;
            if (position < i) {
                byteBuffer.putLong(0L);
            } else {
                byteBuffer.limit(i);
                byteBuffer.flip();
                mo17307a(byteBuffer);
                return;
            }
        }
    }

    /* renamed from: c */
    public final Hasher m17394c(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.f25829a.remaining()) {
            this.f25829a.put(byteBuffer);
            m17393d();
            return this;
        }
        int position = this.f25830b - this.f25829a.position();
        for (int i = 0; i < position; i++) {
            this.f25829a.put(byteBuffer.get());
        }
        m17395c();
        while (byteBuffer.remaining() >= this.f25831c) {
            mo17307a(byteBuffer);
        }
        this.f25829a.put(byteBuffer);
        return this;
    }

    /* renamed from: d */
    public final void m17393d() {
        if (this.f25829a.remaining() < 8) {
            m17395c();
        }
    }

    public AbstractStreamingHasher(int i, int i2) {
        Preconditions.m19032a(i2 % i == 0);
        this.f25829a = ByteBuffer.allocate(i2 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f25830b = i2;
        this.f25831c = i;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public final Hasher mo17310a(byte[] bArr, int i, int i2) {
        m17394c(ByteBuffer.wrap(bArr, i, i2).order(ByteOrder.LITTLE_ENDIAN));
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public final Hasher mo17316a(byte b) {
        this.f25829a.put(b);
        m17393d();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher
    /* renamed from: a */
    public final Hasher mo17318a(char c) {
        this.f25829a.putChar(c);
        m17393d();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public final Hasher mo17315a(int i) {
        this.f25829a.putInt(i);
        m17393d();
        return this;
    }

    /* renamed from: c */
    public final void m17395c() {
        this.f25829a.flip();
        while (this.f25829a.remaining() >= this.f25831c) {
            mo17307a(this.f25829a);
        }
        this.f25829a.compact();
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public final Hasher mo17314a(long j) {
        this.f25829a.putLong(j);
        m17393d();
        return this;
    }

    @Override // com.google.common.hash.Hasher
    /* renamed from: a */
    public final HashCode mo17319a() {
        m17395c();
        this.f25829a.flip();
        if (this.f25829a.remaining() > 0) {
            mo17303b(this.f25829a);
            ByteBuffer byteBuffer = this.f25829a;
            byteBuffer.position(byteBuffer.limit());
        }
        return mo17306b();
    }
}
