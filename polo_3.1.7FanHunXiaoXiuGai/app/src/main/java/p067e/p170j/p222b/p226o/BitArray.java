package p067e.p170j.p222b.p226o;

import java.util.Arrays;
import okhttp3.internal.p542ws.WebSocketProtocol;

/* renamed from: e.j.b.o.a */
/* loaded from: classes.dex */
public final class BitArray implements Cloneable {

    /* renamed from: b */
    public int[] f16671b;

    /* renamed from: c */
    public int f16672c;

    public BitArray() {
        this.f16672c = 0;
        this.f16671b = new int[1];
    }

    /* renamed from: f */
    public static int[] m5824f(int i) {
        return new int[(i + 31) / 32];
    }

    /* renamed from: a */
    public final void m5840a(int i) {
        if (i > (this.f16671b.length << 5)) {
            int[] f = m5824f(i);
            int[] iArr = this.f16671b;
            System.arraycopy(iArr, 0, f, 0, iArr.length);
            this.f16671b = f;
        }
    }

    /* renamed from: b */
    public boolean m5833b(int i) {
        return ((1 << (i & 31)) & this.f16671b[i / 32]) != 0;
    }

    /* renamed from: c */
    public int m5830c() {
        return this.f16672c;
    }

    /* renamed from: d */
    public int m5828d() {
        return (this.f16672c + 7) / 8;
    }

    /* renamed from: e */
    public void m5825e(int i) {
        int[] iArr = this.f16671b;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitArray)) {
            return false;
        }
        BitArray aVar = (BitArray) obj;
        return this.f16672c == aVar.f16672c && Arrays.equals(this.f16671b, aVar.f16671b);
    }

    public int hashCode() {
        return (this.f16672c * 31) + Arrays.hashCode(this.f16671b);
    }

    public String toString() {
        int i = this.f16672c;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.f16672c; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m5833b(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    /* renamed from: b */
    public void m5832b(int i, int i2) {
        this.f16671b[i / 32] = i2;
    }

    /* renamed from: c */
    public int m5829c(int i) {
        int i2 = this.f16672c;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (((1 << (i & 31)) - 1) ^ (-1)) & this.f16671b[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f16671b;
            if (i3 == iArr.length) {
                return this.f16672c;
            }
            i4 = iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f16672c;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    public BitArray clone() {
        return new BitArray((int[]) this.f16671b.clone(), this.f16672c);
    }

    /* renamed from: d */
    public int m5827d(int i) {
        int i2 = this.f16672c;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (((1 << (i & 31)) - 1) ^ (-1)) & (this.f16671b[i3] ^ (-1));
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f16671b;
            if (i3 == iArr.length) {
                return this.f16672c;
            }
            i4 = iArr[i3] ^ (-1);
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f16672c;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: e */
    public void m5826e() {
        int[] iArr = new int[this.f16671b.length];
        int i = (this.f16672c - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.f16671b[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((j5 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        }
        int i4 = this.f16672c;
        int i5 = i2 << 5;
        if (i4 != i5) {
            int i6 = i5 - i4;
            int i7 = iArr[0] >>> i6;
            for (int i8 = 1; i8 < i2; i8++) {
                int i9 = iArr[i8];
                iArr[i8 - 1] = i7 | (i9 << (32 - i6));
                i7 = i9 >>> i6;
            }
            iArr[i2 - 1] = i7;
        }
        this.f16671b = iArr;
    }

    /* renamed from: b */
    public void m5831b(BitArray aVar) {
        if (this.f16672c == aVar.f16672c) {
            int i = 0;
            while (true) {
                int[] iArr = this.f16671b;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ aVar.f16671b[i];
                    i++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Sizes don't match");
        }
    }

    public BitArray(int i) {
        this.f16672c = i;
        this.f16671b = m5824f(i);
    }

    /* renamed from: a */
    public void m5841a() {
        int length = this.f16671b.length;
        for (int i = 0; i < length; i++) {
            this.f16671b[i] = 0;
        }
    }

    public BitArray(int[] iArr, int i) {
        this.f16671b = iArr;
        this.f16672c = i;
    }

    /* renamed from: a */
    public boolean m5838a(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.f16672c) {
            throw new IllegalArgumentException();
        } else if (i2 == i) {
            return true;
        } else {
            int i3 = i2 - 1;
            int i4 = i / 32;
            int i5 = i3 / 32;
            int i6 = i4;
            while (i6 <= i5) {
                int i7 = 31;
                int i8 = i6 > i4 ? 0 : i & 31;
                if (i6 >= i5) {
                    i7 = 31 & i3;
                }
                int i9 = (2 << i7) - (1 << i8);
                int i10 = this.f16671b[i6] & i9;
                if (!z) {
                    i9 = 0;
                }
                if (i10 != i9) {
                    return false;
                }
                i6++;
            }
            return true;
        }
    }

    /* renamed from: b */
    public int[] m5834b() {
        return this.f16671b;
    }

    /* renamed from: a */
    public void m5835a(boolean z) {
        m5840a(this.f16672c + 1);
        if (z) {
            int[] iArr = this.f16671b;
            int i = this.f16672c;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f16672c++;
    }

    /* renamed from: a */
    public void m5839a(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m5840a(this.f16672c + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            m5835a(z);
            i2--;
        }
    }

    /* renamed from: a */
    public void m5836a(BitArray aVar) {
        int i = aVar.f16672c;
        m5840a(this.f16672c + i);
        for (int i2 = 0; i2 < i; i2++) {
            m5835a(aVar.m5833b(i2));
        }
    }

    /* renamed from: a */
    public void m5837a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = 0;
            for (int i7 = 0; i7 < 8; i7++) {
                if (m5833b(i4)) {
                    i6 |= 1 << (7 - i7);
                }
                i4++;
            }
            bArr[i2 + i5] = (byte) i6;
            i5++;
            i4 = i4;
        }
    }
}
