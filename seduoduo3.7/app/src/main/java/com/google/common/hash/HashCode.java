package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;

@Beta
/* loaded from: classes2.dex */
public abstract class HashCode {

    /* renamed from: a */
    public static final char[] f25859a = "0123456789abcdef".toCharArray();

    /* loaded from: classes2.dex */
    private static final class BytesHashCode extends HashCode implements Serializable {

        /* renamed from: b */
        public final byte[] f25860b;

        public BytesHashCode(byte[] bArr) {
            Preconditions.m19035a(bArr);
            this.f25860b = bArr;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: a */
        public boolean mo17362a(HashCode hashCode) {
            if (this.f25860b.length != hashCode.mo17364f().length) {
                return false;
            }
            int i = 0;
            boolean z = true;
            while (true) {
                byte[] bArr = this.f25860b;
                if (i >= bArr.length) {
                    return z;
                }
                z &= bArr[i] == hashCode.mo17364f()[i];
                i++;
            }
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: b */
        public byte[] mo17361b() {
            return (byte[]) this.f25860b.clone();
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: c */
        public int mo17359c() {
            Preconditions.m19017b(this.f25860b.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", this.f25860b.length);
            byte[] bArr = this.f25860b;
            return ((bArr[3] & 255) << 24) | ((bArr[1] & 255) << 8) | (bArr[0] & 255) | ((bArr[2] & 255) << 16);
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: d */
        public long mo17358d() {
            Preconditions.m19017b(this.f25860b.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", this.f25860b.length);
            return m17363g();
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: e */
        public int mo17357e() {
            return this.f25860b.length * 8;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: f */
        public byte[] mo17364f() {
            return this.f25860b;
        }

        /* renamed from: g */
        public long m17363g() {
            long j = this.f25860b[0] & 255;
            for (int i = 1; i < Math.min(this.f25860b.length, 8); i++) {
                j |= (this.f25860b[i] & 255) << (i * 8);
            }
            return j;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: b */
        public void mo17360b(byte[] bArr, int i, int i2) {
            System.arraycopy(this.f25860b, 0, bArr, i, i2);
        }
    }

    /* loaded from: classes2.dex */
    private static final class IntHashCode extends HashCode implements Serializable {

        /* renamed from: b */
        public final int f25861b;

        public IntHashCode(int i) {
            this.f25861b = i;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: a */
        public boolean mo17362a(HashCode hashCode) {
            return this.f25861b == hashCode.mo17359c();
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: b */
        public byte[] mo17361b() {
            int i = this.f25861b;
            return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: c */
        public int mo17359c() {
            return this.f25861b;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: d */
        public long mo17358d() {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: e */
        public int mo17357e() {
            return 32;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: b */
        public void mo17360b(byte[] bArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                bArr[i + i3] = (byte) (this.f25861b >> (i3 * 8));
            }
        }
    }

    /* loaded from: classes2.dex */
    private static final class LongHashCode extends HashCode implements Serializable {

        /* renamed from: b */
        public final long f25862b;

        public LongHashCode(long j) {
            this.f25862b = j;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: a */
        public boolean mo17362a(HashCode hashCode) {
            return this.f25862b == hashCode.mo17358d();
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: b */
        public byte[] mo17361b() {
            long j = this.f25862b;
            return new byte[]{(byte) j, (byte) (j >> 8), (byte) (j >> 16), (byte) (j >> 24), (byte) (j >> 32), (byte) (j >> 40), (byte) (j >> 48), (byte) (j >> 56)};
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: c */
        public int mo17359c() {
            return (int) this.f25862b;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: d */
        public long mo17358d() {
            return this.f25862b;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: e */
        public int mo17357e() {
            return 64;
        }

        @Override // com.google.common.hash.HashCode
        /* renamed from: b */
        public void mo17360b(byte[] bArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                bArr[i + i3] = (byte) (this.f25862b >> (i3 * 8));
            }
        }
    }

    /* renamed from: a */
    public int m17365a(byte[] bArr, int i, int i2) {
        int a = Ints.m17127a(i2, mo17357e() / 8);
        Preconditions.m19021b(i, i + a, bArr.length);
        mo17360b(bArr, i, a);
        return a;
    }

    /* renamed from: a */
    public abstract boolean mo17362a(HashCode hashCode);

    /* renamed from: b */
    public abstract void mo17360b(byte[] bArr, int i, int i2);

    /* renamed from: b */
    public abstract byte[] mo17361b();

    /* renamed from: c */
    public abstract int mo17359c();

    /* renamed from: d */
    public abstract long mo17358d();

    /* renamed from: e */
    public abstract int mo17357e();

    public final boolean equals(Object obj) {
        if (!(obj instanceof HashCode)) {
            return false;
        }
        HashCode hashCode = (HashCode) obj;
        return mo17357e() == hashCode.mo17357e() && mo17362a(hashCode);
    }

    /* renamed from: f */
    public byte[] mo17364f() {
        return mo17361b();
    }

    public final int hashCode() {
        if (mo17357e() >= 32) {
            return mo17359c();
        }
        byte[] f = mo17364f();
        int i = f[0] & 255;
        for (int i2 = 1; i2 < f.length; i2++) {
            i |= (f[i2] & 255) << (i2 * 8);
        }
        return i;
    }

    public final String toString() {
        byte[] f = mo17364f();
        StringBuilder sb = new StringBuilder(f.length * 2);
        for (byte b : f) {
            sb.append(f25859a[(b >> 4) & 15]);
            sb.append(f25859a[b & 15]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static HashCode m17368a(int i) {
        return new IntHashCode(i);
    }

    /* renamed from: a */
    public static HashCode m17367a(long j) {
        return new LongHashCode(j);
    }

    /* renamed from: a */
    public static HashCode m17366a(byte[] bArr) {
        return new BytesHashCode(bArr);
    }
}
