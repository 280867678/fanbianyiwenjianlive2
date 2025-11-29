package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public abstract class AbstractHasher implements Hasher {
    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17313a(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            mo17318a(charSequence.charAt(i));
        }
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17312a(CharSequence charSequence, Charset charset) {
        return mo17311a(charSequence.toString().getBytes(charset));
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17311a(byte[] bArr) {
        return mo17310a(bArr, 0, bArr.length);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17310a(byte[] bArr, int i, int i2) {
        Preconditions.m19021b(i, i + i2, bArr.length);
        for (int i3 = 0; i3 < i2; i3++) {
            mo17316a(bArr[i + i3]);
        }
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17315a(int i) {
        mo17316a((byte) i);
        mo17316a((byte) (i >>> 8));
        mo17316a((byte) (i >>> 16));
        mo17316a((byte) (i >>> 24));
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* renamed from: a */
    public Hasher mo17314a(long j) {
        for (int i = 0; i < 64; i += 8) {
            mo17316a((byte) (j >>> i));
        }
        return this;
    }

    /* renamed from: a */
    public Hasher mo17318a(char c) {
        mo17316a((byte) c);
        mo17316a((byte) (c >>> '\b'));
        return this;
    }

    @Override // com.google.common.hash.Hasher
    /* renamed from: a */
    public <T> Hasher mo17355a(T t, Funnel<? super T> funnel) {
        funnel.mo17369a(t, this);
        return this;
    }
}
