package org.apache.commons.codec.digest;

import java.util.zip.Checksum;

/* loaded from: classes3.dex */
public class XXHash32 implements Checksum {

    /* renamed from: a */
    public final byte[] f42336a;

    /* renamed from: b */
    public final int[] f42337b;

    /* renamed from: c */
    public final byte[] f42338c;

    /* renamed from: d */
    public final int f42339d;

    /* renamed from: e */
    public int f42340e;

    /* renamed from: f */
    public int f42341f;

    public XXHash32() {
        this(0);
    }

    /* renamed from: a */
    public static int m2380a(byte[] bArr, int i) {
        return (int) (m2379a(bArr, i, 4) & 4294967295L);
    }

    /* renamed from: b */
    public final void m2378b(byte[] bArr, int i) {
        int[] iArr = this.f42337b;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int[] iArr2 = this.f42337b;
        iArr2[0] = Integer.rotateLeft(i2 + (m2380a(bArr, i) * (-2048144777)), 13) * (-1640531535);
        iArr2[1] = Integer.rotateLeft(i3 + (m2380a(bArr, i + 4) * (-2048144777)), 13) * (-1640531535);
        iArr2[2] = Integer.rotateLeft(i4 + (m2380a(bArr, i + 8) * (-2048144777)), 13) * (-1640531535);
        iArr2[3] = Integer.rotateLeft(i5 + (m2380a(bArr, i + 12) * (-2048144777)), 13) * (-1640531535);
        this.f42341f = 0;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        int i;
        int i2 = 0;
        if (this.f42340e > 16) {
            i = Integer.rotateLeft(this.f42337b[0], 1) + Integer.rotateLeft(this.f42337b[1], 7) + Integer.rotateLeft(this.f42337b[2], 12) + Integer.rotateLeft(this.f42337b[3], 18);
        } else {
            i = this.f42337b[2] + 374761393;
        }
        int i3 = i + this.f42340e;
        int i4 = this.f42341f - 4;
        while (i2 <= i4) {
            i3 = Integer.rotateLeft(i3 + (m2380a(this.f42338c, i2) * (-1028477379)), 17) * 668265263;
            i2 += 4;
        }
        while (i2 < this.f42341f) {
            i2++;
            i3 = Integer.rotateLeft(i3 + ((this.f42338c[i2] & 255) * 374761393), 11) * (-1640531535);
        }
        int i5 = (i3 ^ (i3 >>> 15)) * (-2048144777);
        int i6 = (i5 ^ (i5 >>> 13)) * (-1028477379);
        return (i6 ^ (i6 >>> 16)) & 4294967295L;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        m2381a();
        this.f42340e = 0;
        this.f42341f = 0;
    }

    @Override // java.util.zip.Checksum
    public void update(int i) {
        byte[] bArr = this.f42336a;
        bArr[0] = (byte) (i & 255);
        update(bArr, 0, 1);
    }

    public XXHash32(int i) {
        this.f42336a = new byte[1];
        this.f42337b = new int[4];
        this.f42338c = new byte[16];
        this.f42339d = i;
        m2381a();
    }

    /* renamed from: a */
    public final void m2381a() {
        int[] iArr = this.f42337b;
        int i = this.f42339d;
        iArr[0] = (i - 1640531535) - 2048144777;
        iArr[1] = (-2048144777) + i;
        iArr[2] = i;
        iArr[3] = i - (-1640531535);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            this.f42340e += i2;
            int i3 = i + i2;
            int i4 = this.f42341f;
            if (i4 + i2 < 16) {
                System.arraycopy(bArr, i, this.f42338c, i4, i2);
                this.f42341f += i2;
                return;
            }
            if (i4 > 0) {
                int i5 = 16 - i4;
                System.arraycopy(bArr, i, this.f42338c, i4, i5);
                m2378b(this.f42338c, 0);
                i += i5;
            }
            int i6 = i3 - 16;
            while (i <= i6) {
                m2378b(bArr, i);
                i += 16;
            }
            if (i < i3) {
                this.f42341f = i3 - i;
                System.arraycopy(bArr, i, this.f42338c, 0, this.f42341f);
            }
        }
    }

    /* renamed from: a */
    public static long m2379a(byte[] bArr, int i, int i2) {
        if (i2 <= 8) {
            long j = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                j |= (bArr[i + i3] & 255) << (i3 * 8);
            }
            return j;
        }
        throw new IllegalArgumentException("can't read more than eight bytes into a long value");
    }
}
