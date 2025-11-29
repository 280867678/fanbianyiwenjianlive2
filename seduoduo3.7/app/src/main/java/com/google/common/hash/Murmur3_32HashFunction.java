package com.google.common.hash;

import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public final class Murmur3_32HashFunction extends AbstractHashFunction implements Serializable {

    /* renamed from: a */
    public static final HashFunction f25904a = new Murmur3_32HashFunction(0);

    /* renamed from: b */
    public static final HashFunction f25905b = new Murmur3_32HashFunction(Hashing.f25863a);

    /* renamed from: c */
    public final int f25906c;

    public Murmur3_32HashFunction(int i) {
        this.f25906c = i;
    }

    /* renamed from: c */
    public static long m17325c(char c) {
        return (((c & '?') | 128) << 16) | (((c >>> '\f') | 480) & 255) | ((((c >>> 6) & 63) | 128) << 8);
    }

    /* renamed from: c */
    public static long m17324c(int i) {
        return (((i >>> 18) | 240) & 255) | ((((i >>> 12) & 63) | 128) << 8) | ((((i >>> 6) & 63) | 128) << 16) | (((i & 63) | 128) << 24);
    }

    /* renamed from: d */
    public static int m17321d(int i) {
        return Integer.rotateLeft(i * (-862048943), 15) * 461845907;
    }

    /* renamed from: d */
    public static long m17322d(char c) {
        return (((c & '?') | 128) << 8) | (((c >>> 6) | 960) & 255);
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: b */
    public int mo17309b() {
        return 32;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: c */
    public Hasher mo17308c() {
        return new Murmur3_32Hasher(this.f25906c);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_32HashFunction) && this.f25906c == ((Murmur3_32HashFunction) obj).f25906c;
    }

    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.f25906c;
    }

    public String toString() {
        return "Hashing.murmur3_32(" + this.f25906c + ")";
    }

    /* renamed from: c */
    public static HashCode m17323c(int i, int i2) {
        int i3 = i ^ i2;
        int i4 = (i3 ^ (i3 >>> 16)) * (-2048144789);
        int i5 = (i4 ^ (i4 >>> 13)) * (-1028477387);
        return HashCode.m17368a(i5 ^ (i5 >>> 16));
    }

    /* renamed from: d */
    public static int m17320d(int i, int i2) {
        return (Integer.rotateLeft(i ^ i2, 13) * 5) - 430675100;
    }

    /* renamed from: b */
    public static int m17326b(byte[] bArr, int i) {
        return Ints.m17132a(bArr[i + 3], bArr[i + 2], bArr[i + 1], bArr[i]);
    }

    /* loaded from: classes2.dex */
    private static final class Murmur3_32Hasher extends AbstractHasher {

        /* renamed from: a */
        public int f25907a;

        /* renamed from: b */
        public long f25908b;

        /* renamed from: c */
        public int f25909c;

        /* renamed from: d */
        public int f25910d = 0;

        /* renamed from: e */
        public boolean f25911e = false;

        public Murmur3_32Hasher(int i) {
            this.f25907a = i;
        }

        /* renamed from: a */
        public final void m17317a(int i, long j) {
            long j2 = this.f25908b;
            int i2 = this.f25909c;
            this.f25908b = ((j & 4294967295L) << i2) | j2;
            this.f25909c = i2 + (i * 8);
            this.f25910d += i;
            if (this.f25909c >= 32) {
                this.f25907a = Murmur3_32HashFunction.m17320d(this.f25907a, Murmur3_32HashFunction.m17321d((int) this.f25908b));
                this.f25908b >>>= 32;
                this.f25909c -= 32;
            }
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* renamed from: a */
        public Hasher mo17316a(byte b) {
            m17317a(1, b & 255);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* renamed from: a */
        public Hasher mo17310a(byte[] bArr, int i, int i2) {
            Preconditions.m19021b(i, i + i2, bArr.length);
            int i3 = 0;
            while (true) {
                int i4 = i3 + 4;
                if (i4 <= i2) {
                    m17317a(4, Murmur3_32HashFunction.m17326b(bArr, i3 + i));
                    i3 = i4;
                }
            }
            while (i3 < i2) {
                mo17316a(bArr[i + i3]);
                i3++;
            }
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* renamed from: a */
        public Hasher mo17315a(int i) {
            m17317a(4, i);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* renamed from: a */
        public Hasher mo17314a(long j) {
            m17317a(4, (int) j);
            m17317a(4, j >>> 32);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher
        /* renamed from: a */
        public Hasher mo17318a(char c) {
            m17317a(2, c);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* renamed from: a */
        public Hasher mo17312a(CharSequence charSequence, Charset charset) {
            if (!Charsets.f24390c.equals(charset)) {
                return super.mo17312a(charSequence, charset);
            }
            int length = charSequence.length();
            int i = 0;
            while (true) {
                int i2 = i + 4;
                if (i2 > length) {
                    break;
                }
                char charAt = charSequence.charAt(i);
                char charAt2 = charSequence.charAt(i + 1);
                char charAt3 = charSequence.charAt(i + 2);
                char charAt4 = charSequence.charAt(i + 3);
                if (charAt >= 128 || charAt2 >= 128 || charAt3 >= 128 || charAt4 >= 128) {
                    break;
                }
                m17317a(4, (charAt2 << '\b') | charAt | (charAt3 << 16) | (charAt4 << 24));
                i = i2;
            }
            while (i < length) {
                char charAt5 = charSequence.charAt(i);
                if (charAt5 < 128) {
                    m17317a(1, charAt5);
                } else if (charAt5 < 2048) {
                    m17317a(2, Murmur3_32HashFunction.m17322d(charAt5));
                } else if (charAt5 < 55296 || charAt5 > 57343) {
                    m17317a(3, Murmur3_32HashFunction.m17325c(charAt5));
                } else {
                    int codePointAt = Character.codePointAt(charSequence, i);
                    if (codePointAt == charAt5) {
                        mo17311a(charSequence.subSequence(i, length).toString().getBytes(charset));
                        return this;
                    }
                    i++;
                    m17317a(4, Murmur3_32HashFunction.m17324c(codePointAt));
                }
                i++;
            }
            return this;
        }

        @Override // com.google.common.hash.Hasher
        /* renamed from: a */
        public HashCode mo17319a() {
            Preconditions.m19019b(!this.f25911e);
            this.f25911e = true;
            this.f25907a ^= Murmur3_32HashFunction.m17321d((int) this.f25908b);
            return Murmur3_32HashFunction.m17323c(this.f25907a, this.f25910d);
        }
    }
}
