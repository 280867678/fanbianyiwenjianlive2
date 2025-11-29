package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class SipHashFunction extends AbstractHashFunction implements Serializable {

    /* renamed from: a */
    public static final HashFunction f25912a = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);

    /* renamed from: b */
    public final int f25913b;

    /* renamed from: c */
    public final int f25914c;

    /* renamed from: d */
    public final long f25915d;

    /* renamed from: e */
    public final long f25916e;

    public SipHashFunction(int i, int i2, long j, long j2) {
        boolean z = true;
        Preconditions.m19029a(i > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i);
        Preconditions.m19029a(i2 <= 0 ? false : z, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i2);
        this.f25913b = i;
        this.f25914c = i2;
        this.f25915d = j;
        this.f25916e = j2;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: b */
    public int mo17309b() {
        return 64;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: c */
    public Hasher mo17308c() {
        return new SipHasher(this.f25913b, this.f25914c, this.f25915d, this.f25916e);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f25913b == sipHashFunction.f25913b && this.f25914c == sipHashFunction.f25914c && this.f25915d == sipHashFunction.f25915d && this.f25916e == sipHashFunction.f25916e;
    }

    public int hashCode() {
        return (int) ((((SipHashFunction.class.hashCode() ^ this.f25913b) ^ this.f25914c) ^ this.f25915d) ^ this.f25916e);
    }

    public String toString() {
        return "Hashing.sipHash" + this.f25913b + "" + this.f25914c + "(" + this.f25915d + ", " + this.f25916e + ")";
    }

    /* loaded from: classes2.dex */
    private static final class SipHasher extends AbstractStreamingHasher {

        /* renamed from: d */
        public final int f25917d;

        /* renamed from: e */
        public final int f25918e;

        /* renamed from: f */
        public long f25919f = 8317987319222330741L;

        /* renamed from: g */
        public long f25920g = 7237128888997146477L;

        /* renamed from: h */
        public long f25921h = 7816392313619706465L;

        /* renamed from: i */
        public long f25922i = 8387220255154660723L;

        /* renamed from: j */
        public long f25923j = 0;

        /* renamed from: k */
        public long f25924k = 0;

        public SipHasher(int i, int i2, long j, long j2) {
            super(8);
            this.f25917d = i;
            this.f25918e = i2;
            this.f25919f ^= j;
            this.f25920g ^= j2;
            this.f25921h ^= j;
            this.f25922i ^= j2;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* renamed from: a */
        public void mo17307a(ByteBuffer byteBuffer) {
            this.f25923j += 8;
            m17304b(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* renamed from: b */
        public void mo17303b(ByteBuffer byteBuffer) {
            this.f25923j += byteBuffer.remaining();
            int i = 0;
            while (byteBuffer.hasRemaining()) {
                this.f25924k ^= (byteBuffer.get() & 255) << i;
                i += 8;
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* renamed from: b */
        public HashCode mo17306b() {
            this.f25924k ^= this.f25923j << 56;
            m17304b(this.f25924k);
            this.f25921h ^= 255;
            m17305b(this.f25918e);
            return HashCode.m17367a(((this.f25919f ^ this.f25920g) ^ this.f25921h) ^ this.f25922i);
        }

        /* renamed from: b */
        public final void m17304b(long j) {
            this.f25922i ^= j;
            m17305b(this.f25917d);
            this.f25919f = j ^ this.f25919f;
        }

        /* renamed from: b */
        public final void m17305b(int i) {
            for (int i2 = 0; i2 < i; i2++) {
                long j = this.f25919f;
                long j2 = this.f25920g;
                this.f25919f = j + j2;
                this.f25921h += this.f25922i;
                this.f25920g = Long.rotateLeft(j2, 13);
                this.f25922i = Long.rotateLeft(this.f25922i, 16);
                long j3 = this.f25920g;
                long j4 = this.f25919f;
                this.f25920g = j3 ^ j4;
                this.f25922i ^= this.f25921h;
                this.f25919f = Long.rotateLeft(j4, 32);
                long j5 = this.f25921h;
                long j6 = this.f25920g;
                this.f25921h = j5 + j6;
                this.f25919f += this.f25922i;
                this.f25920g = Long.rotateLeft(j6, 17);
                this.f25922i = Long.rotateLeft(this.f25922i, 21);
                long j7 = this.f25920g;
                long j8 = this.f25921h;
                this.f25920g = j7 ^ j8;
                this.f25922i ^= this.f25919f;
                this.f25921h = Long.rotateLeft(j8, 32);
            }
        }
    }
}
