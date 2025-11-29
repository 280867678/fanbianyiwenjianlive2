package com.google.common.hash;

import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public abstract class AbstractCompositeHashFunction extends AbstractHashFunction {

    /* renamed from: a */
    public final HashFunction[] f25826a;

    /* renamed from: a */
    public final Hasher m17399a(final Hasher[] hasherArr) {
        return new Hasher() { // from class: com.google.common.hash.AbstractCompositeHashFunction.1
            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            /* renamed from: a */
            public Hasher mo17316a(byte b) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo17316a(b);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            /* renamed from: a */
            public Hasher mo17311a(byte[] bArr) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo17311a(bArr);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            /* renamed from: a */
            public Hasher mo17310a(byte[] bArr, int i, int i2) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo17310a(bArr, i, i2);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            /* renamed from: a */
            public Hasher mo17315a(int i) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo17315a(i);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            /* renamed from: a */
            public Hasher mo17314a(long j) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo17314a(j);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            /* renamed from: a */
            public Hasher mo17313a(CharSequence charSequence) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo17313a(charSequence);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            /* renamed from: a */
            public Hasher mo17312a(CharSequence charSequence, Charset charset) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo17312a(charSequence, charset);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher
            /* renamed from: a */
            public <T> Hasher mo17355a(T t, Funnel<? super T> funnel) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo17355a((Hasher) t, (Funnel<? super Hasher>) funnel);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher
            /* renamed from: a */
            public HashCode mo17319a() {
                return AbstractCompositeHashFunction.this.mo17353b(hasherArr);
            }
        };
    }

    /* renamed from: b */
    public abstract HashCode mo17353b(Hasher[] hasherArr);

    @Override // com.google.common.hash.HashFunction
    /* renamed from: c */
    public Hasher mo17308c() {
        Hasher[] hasherArr = new Hasher[this.f25826a.length];
        for (int i = 0; i < hasherArr.length; i++) {
            hasherArr[i] = this.f25826a[i].mo17308c();
        }
        return m17399a(hasherArr);
    }
}
