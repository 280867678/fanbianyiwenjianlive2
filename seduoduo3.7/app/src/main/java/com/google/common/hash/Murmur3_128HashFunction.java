package com.google.common.hash;

import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public final class Murmur3_128HashFunction extends AbstractHashFunction implements Serializable {

    /* renamed from: a */
    public static final HashFunction f25898a = new Murmur3_128HashFunction(0);

    /* renamed from: b */
    public static final HashFunction f25899b = new Murmur3_128HashFunction(Hashing.f25863a);

    /* renamed from: c */
    public final int f25900c;

    public Murmur3_128HashFunction(int i) {
        this.f25900c = i;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: b */
    public int mo17309b() {
        return 128;
    }

    @Override // com.google.common.hash.HashFunction
    /* renamed from: c */
    public Hasher mo17308c() {
        return new Murmur3_128Hasher(this.f25900c);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.f25900c == ((Murmur3_128HashFunction) obj).f25900c;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.f25900c;
    }

    public String toString() {
        return "Hashing.murmur3_128(" + this.f25900c + ")";
    }

    /* loaded from: classes2.dex */
    private static final class Murmur3_128Hasher extends AbstractStreamingHasher {

        /* renamed from: d */
        public long f25901d;

        /* renamed from: e */
        public long f25902e;

        /* renamed from: f */
        public int f25903f = 0;

        public Murmur3_128Hasher(int i) {
            super(16);
            long j = i;
            this.f25901d = j;
            this.f25902e = j;
        }

        /* renamed from: b */
        public static long m17336b(long j) {
            long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
            long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
            return j3 ^ (j3 >>> 33);
        }

        /* renamed from: c */
        public static long m17335c(long j) {
            return Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        /* renamed from: d */
        public static long m17334d(long j) {
            return Long.rotateLeft(j * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* renamed from: a */
        public void mo17307a(ByteBuffer byteBuffer) {
            m17337a(byteBuffer.getLong(), byteBuffer.getLong());
            this.f25903f += 16;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* renamed from: b */
        public void mo17303b(ByteBuffer byteBuffer) {
            long j;
            long j2;
            long j3;
            long j4;
            long j5;
            long j6;
            long j7;
            long j8;
            long j9;
            long j10;
            long j11;
            long j12;
            long j13;
            long j14;
            this.f25903f += byteBuffer.remaining();
            switch (byteBuffer.remaining()) {
                case 1:
                    j3 = 0;
                    j = UnsignedBytes.m17085a(byteBuffer.get(0)) ^ j3;
                    j2 = 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 2:
                    j4 = 0;
                    j3 = j4 ^ (UnsignedBytes.m17085a(byteBuffer.get(1)) << 8);
                    j = UnsignedBytes.m17085a(byteBuffer.get(0)) ^ j3;
                    j2 = 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 3:
                    j5 = 0;
                    j4 = j5 ^ (UnsignedBytes.m17085a(byteBuffer.get(2)) << 16);
                    j3 = j4 ^ (UnsignedBytes.m17085a(byteBuffer.get(1)) << 8);
                    j = UnsignedBytes.m17085a(byteBuffer.get(0)) ^ j3;
                    j2 = 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 4:
                    j6 = 0;
                    j5 = j6 ^ (UnsignedBytes.m17085a(byteBuffer.get(3)) << 24);
                    j4 = j5 ^ (UnsignedBytes.m17085a(byteBuffer.get(2)) << 16);
                    j3 = j4 ^ (UnsignedBytes.m17085a(byteBuffer.get(1)) << 8);
                    j = UnsignedBytes.m17085a(byteBuffer.get(0)) ^ j3;
                    j2 = 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 5:
                    j7 = 0;
                    j6 = j7 ^ (UnsignedBytes.m17085a(byteBuffer.get(4)) << 32);
                    j5 = j6 ^ (UnsignedBytes.m17085a(byteBuffer.get(3)) << 24);
                    j4 = j5 ^ (UnsignedBytes.m17085a(byteBuffer.get(2)) << 16);
                    j3 = j4 ^ (UnsignedBytes.m17085a(byteBuffer.get(1)) << 8);
                    j = UnsignedBytes.m17085a(byteBuffer.get(0)) ^ j3;
                    j2 = 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 6:
                    j8 = 0;
                    j7 = j8 ^ (UnsignedBytes.m17085a(byteBuffer.get(5)) << 40);
                    j6 = j7 ^ (UnsignedBytes.m17085a(byteBuffer.get(4)) << 32);
                    j5 = j6 ^ (UnsignedBytes.m17085a(byteBuffer.get(3)) << 24);
                    j4 = j5 ^ (UnsignedBytes.m17085a(byteBuffer.get(2)) << 16);
                    j3 = j4 ^ (UnsignedBytes.m17085a(byteBuffer.get(1)) << 8);
                    j = UnsignedBytes.m17085a(byteBuffer.get(0)) ^ j3;
                    j2 = 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 7:
                    j8 = (UnsignedBytes.m17085a(byteBuffer.get(6)) << 48) ^ 0;
                    j7 = j8 ^ (UnsignedBytes.m17085a(byteBuffer.get(5)) << 40);
                    j6 = j7 ^ (UnsignedBytes.m17085a(byteBuffer.get(4)) << 32);
                    j5 = j6 ^ (UnsignedBytes.m17085a(byteBuffer.get(3)) << 24);
                    j4 = j5 ^ (UnsignedBytes.m17085a(byteBuffer.get(2)) << 16);
                    j3 = j4 ^ (UnsignedBytes.m17085a(byteBuffer.get(1)) << 8);
                    j = UnsignedBytes.m17085a(byteBuffer.get(0)) ^ j3;
                    j2 = 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 8:
                    j2 = 0;
                    j = byteBuffer.getLong() ^ 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 9:
                    j9 = 0;
                    j2 = j9 ^ UnsignedBytes.m17085a(byteBuffer.get(8));
                    j = byteBuffer.getLong() ^ 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 10:
                    j10 = 0;
                    j9 = j10 ^ (UnsignedBytes.m17085a(byteBuffer.get(9)) << 8);
                    j2 = j9 ^ UnsignedBytes.m17085a(byteBuffer.get(8));
                    j = byteBuffer.getLong() ^ 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 11:
                    j11 = 0;
                    j10 = j11 ^ (UnsignedBytes.m17085a(byteBuffer.get(10)) << 16);
                    j9 = j10 ^ (UnsignedBytes.m17085a(byteBuffer.get(9)) << 8);
                    j2 = j9 ^ UnsignedBytes.m17085a(byteBuffer.get(8));
                    j = byteBuffer.getLong() ^ 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 12:
                    j12 = 0;
                    j11 = j12 ^ (UnsignedBytes.m17085a(byteBuffer.get(11)) << 24);
                    j10 = j11 ^ (UnsignedBytes.m17085a(byteBuffer.get(10)) << 16);
                    j9 = j10 ^ (UnsignedBytes.m17085a(byteBuffer.get(9)) << 8);
                    j2 = j9 ^ UnsignedBytes.m17085a(byteBuffer.get(8));
                    j = byteBuffer.getLong() ^ 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 13:
                    j13 = 0;
                    j12 = j13 ^ (UnsignedBytes.m17085a(byteBuffer.get(12)) << 32);
                    j11 = j12 ^ (UnsignedBytes.m17085a(byteBuffer.get(11)) << 24);
                    j10 = j11 ^ (UnsignedBytes.m17085a(byteBuffer.get(10)) << 16);
                    j9 = j10 ^ (UnsignedBytes.m17085a(byteBuffer.get(9)) << 8);
                    j2 = j9 ^ UnsignedBytes.m17085a(byteBuffer.get(8));
                    j = byteBuffer.getLong() ^ 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 14:
                    j14 = 0;
                    j13 = j14 ^ (UnsignedBytes.m17085a(byteBuffer.get(13)) << 40);
                    j12 = j13 ^ (UnsignedBytes.m17085a(byteBuffer.get(12)) << 32);
                    j11 = j12 ^ (UnsignedBytes.m17085a(byteBuffer.get(11)) << 24);
                    j10 = j11 ^ (UnsignedBytes.m17085a(byteBuffer.get(10)) << 16);
                    j9 = j10 ^ (UnsignedBytes.m17085a(byteBuffer.get(9)) << 8);
                    j2 = j9 ^ UnsignedBytes.m17085a(byteBuffer.get(8));
                    j = byteBuffer.getLong() ^ 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                case 15:
                    j14 = (UnsignedBytes.m17085a(byteBuffer.get(14)) << 48) ^ 0;
                    j13 = j14 ^ (UnsignedBytes.m17085a(byteBuffer.get(13)) << 40);
                    j12 = j13 ^ (UnsignedBytes.m17085a(byteBuffer.get(12)) << 32);
                    j11 = j12 ^ (UnsignedBytes.m17085a(byteBuffer.get(11)) << 24);
                    j10 = j11 ^ (UnsignedBytes.m17085a(byteBuffer.get(10)) << 16);
                    j9 = j10 ^ (UnsignedBytes.m17085a(byteBuffer.get(9)) << 8);
                    j2 = j9 ^ UnsignedBytes.m17085a(byteBuffer.get(8));
                    j = byteBuffer.getLong() ^ 0;
                    this.f25901d = m17335c(j) ^ this.f25901d;
                    this.f25902e = m17334d(j2) ^ this.f25902e;
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }

        /* renamed from: a */
        public final void m17337a(long j, long j2) {
            this.f25901d = m17335c(j) ^ this.f25901d;
            this.f25901d = Long.rotateLeft(this.f25901d, 27);
            long j3 = this.f25901d;
            long j4 = this.f25902e;
            this.f25901d = j3 + j4;
            this.f25901d = (this.f25901d * 5) + 1390208809;
            this.f25902e = m17334d(j2) ^ j4;
            this.f25902e = Long.rotateLeft(this.f25902e, 31);
            this.f25902e += this.f25901d;
            this.f25902e = (this.f25902e * 5) + 944331445;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* renamed from: b */
        public HashCode mo17306b() {
            long j = this.f25901d;
            int i = this.f25903f;
            this.f25901d = j ^ i;
            this.f25902e ^= i;
            long j2 = this.f25901d;
            long j3 = this.f25902e;
            this.f25901d = j2 + j3;
            long j4 = this.f25901d;
            this.f25902e = j3 + j4;
            this.f25901d = m17336b(j4);
            this.f25902e = m17336b(this.f25902e);
            long j5 = this.f25901d;
            long j6 = this.f25902e;
            this.f25901d = j5 + j6;
            this.f25902e = j6 + this.f25901d;
            return HashCode.m17366a(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f25901d).putLong(this.f25902e).array());
        }
    }
}
