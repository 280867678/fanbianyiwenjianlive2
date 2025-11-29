package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.ByteArrayOutputStream;

/* loaded from: classes2.dex */
public abstract class AbstractNonStreamingHashFunction extends AbstractHashFunction {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public ExposedByteArrayOutputStream(int i) {
            super(i);
        }

        /* renamed from: a */
        public byte[] m17397a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        /* renamed from: b */
        public int m17396b() {
            return ((ByteArrayOutputStream) this).count;
        }
    }

    /* renamed from: a */
    public abstract HashCode mo17382a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public Hasher m17398a(int i) {
        Preconditions.m19032a(i >= 0);
        return new BufferingHasher(i);
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: c */
    public Hasher mo17308c() {
        return m17398a(32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class BufferingHasher extends AbstractHasher {

        /* renamed from: a */
        public final ExposedByteArrayOutputStream f25828a;

        public BufferingHasher(int i) {
            this.f25828a = new ExposedByteArrayOutputStream(i);
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* renamed from: a */
        public Hasher mo17316a(byte b) {
            this.f25828a.write(b);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* renamed from: a */
        public Hasher mo17310a(byte[] bArr, int i, int i2) {
            this.f25828a.write(bArr, i, i2);
            return this;
        }

        @Override // com.google.common.hash.Hasher
        /* renamed from: a */
        public HashCode mo17319a() {
            return AbstractNonStreamingHashFunction.this.mo17382a(this.f25828a.m17397a(), 0, this.f25828a.m17396b());
        }
    }
}
