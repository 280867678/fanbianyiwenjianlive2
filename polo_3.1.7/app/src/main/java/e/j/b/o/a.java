package e.j.b.o;

import java.util.Arrays;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: BitArray.java */
/* loaded from: classes.dex */
public final class a implements Cloneable {

    /* renamed from: b  reason: collision with root package name */
    public int[] f11049b;

    /* renamed from: c  reason: collision with root package name */
    public int f11050c;

    public a() {
        this.f11050c = 0;
        this.f11049b = new int[1];
    }

    public static int[] f(int i2) {
        return new int[(i2 + 31) / 32];
    }

    public final void a(int i2) {
        if (i2 > (this.f11049b.length << 5)) {
            int[] f2 = f(i2);
            int[] iArr = this.f11049b;
            System.arraycopy(iArr, 0, f2, 0, iArr.length);
            this.f11049b = f2;
        }
    }

    public boolean b(int i2) {
        return ((1 << (i2 & 31)) & this.f11049b[i2 / 32]) != 0;
    }

    public int c() {
        return this.f11050c;
    }

    public int d() {
        return (this.f11050c + 7) / 8;
    }

    public void e(int i2) {
        int[] iArr = this.f11049b;
        int i3 = i2 / 32;
        iArr[i3] = (1 << (i2 & 31)) | iArr[i3];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f11050c == aVar.f11050c && Arrays.equals(this.f11049b, aVar.f11049b);
    }

    public int hashCode() {
        return (this.f11050c * 31) + Arrays.hashCode(this.f11049b);
    }

    public String toString() {
        int i2 = this.f11050c;
        StringBuilder sb = new StringBuilder(i2 + (i2 / 8) + 1);
        for (int i3 = 0; i3 < this.f11050c; i3++) {
            if ((i3 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(b(i3) ? 'X' : '.');
        }
        return sb.toString();
    }

    public void b(int i2, int i3) {
        this.f11049b[i2 / 32] = i3;
    }

    public int c(int i2) {
        int i3 = this.f11050c;
        if (i2 >= i3) {
            return i3;
        }
        int i4 = i2 / 32;
        int i5 = (((1 << (i2 & 31)) - 1) ^ (-1)) & this.f11049b[i4];
        while (i5 == 0) {
            i4++;
            int[] iArr = this.f11049b;
            if (i4 == iArr.length) {
                return this.f11050c;
            }
            i5 = iArr[i4];
        }
        int numberOfTrailingZeros = (i4 << 5) + Integer.numberOfTrailingZeros(i5);
        int i6 = this.f11050c;
        return numberOfTrailingZeros > i6 ? i6 : numberOfTrailingZeros;
    }

    public a clone() {
        return new a((int[]) this.f11049b.clone(), this.f11050c);
    }

    public int d(int i2) {
        int i3 = this.f11050c;
        if (i2 >= i3) {
            return i3;
        }
        int i4 = i2 / 32;
        int i5 = (((1 << (i2 & 31)) - 1) ^ (-1)) & (this.f11049b[i4] ^ (-1));
        while (i5 == 0) {
            i4++;
            int[] iArr = this.f11049b;
            if (i4 == iArr.length) {
                return this.f11050c;
            }
            i5 = iArr[i4] ^ (-1);
        }
        int numberOfTrailingZeros = (i4 << 5) + Integer.numberOfTrailingZeros(i5);
        int i6 = this.f11050c;
        return numberOfTrailingZeros > i6 ? i6 : numberOfTrailingZeros;
    }

    public void e() {
        int[] iArr = new int[this.f11049b.length];
        int i2 = (this.f11050c - 1) / 32;
        int i3 = i2 + 1;
        for (int i4 = 0; i4 < i3; i4++) {
            long j = this.f11049b[i4];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i2 - i4] = (int) (((j5 & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((j5 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        }
        int i5 = this.f11050c;
        int i6 = i3 << 5;
        if (i5 != i6) {
            int i7 = i6 - i5;
            int i8 = iArr[0] >>> i7;
            for (int i9 = 1; i9 < i3; i9++) {
                int i10 = iArr[i9];
                iArr[i9 - 1] = i8 | (i10 << (32 - i7));
                i8 = i10 >>> i7;
            }
            iArr[i3 - 1] = i8;
        }
        this.f11049b = iArr;
    }

    public void b(a aVar) {
        if (this.f11050c == aVar.f11050c) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.f11049b;
                if (i2 < iArr.length) {
                    iArr[i2] = iArr[i2] ^ aVar.f11049b[i2];
                    i2++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Sizes don't match");
        }
    }

    public a(int i2) {
        this.f11050c = i2;
        this.f11049b = f(i2);
    }

    public void a() {
        int length = this.f11049b.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f11049b[i2] = 0;
        }
    }

    public a(int[] iArr, int i2) {
        this.f11049b = iArr;
        this.f11050c = i2;
    }

    public boolean a(int i2, int i3, boolean z) {
        if (i3 < i2 || i2 < 0 || i3 > this.f11050c) {
            throw new IllegalArgumentException();
        } else if (i3 == i2) {
            return true;
        } else {
            int i4 = i3 - 1;
            int i5 = i2 / 32;
            int i6 = i4 / 32;
            int i7 = i5;
            while (i7 <= i6) {
                int i8 = 31;
                int i9 = i7 > i5 ? 0 : i2 & 31;
                if (i7 >= i6) {
                    i8 = 31 & i4;
                }
                int i10 = (2 << i8) - (1 << i9);
                int i11 = this.f11049b[i7] & i10;
                if (!z) {
                    i10 = 0;
                }
                if (i11 != i10) {
                    return false;
                }
                i7++;
            }
            return true;
        }
    }

    public int[] b() {
        return this.f11049b;
    }

    public void a(boolean z) {
        a(this.f11050c + 1);
        if (z) {
            int[] iArr = this.f11049b;
            int i2 = this.f11050c;
            int i3 = i2 / 32;
            iArr[i3] = (1 << (i2 & 31)) | iArr[i3];
        }
        this.f11050c++;
    }

    public void a(int i2, int i3) {
        if (i3 < 0 || i3 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        a(this.f11050c + i3);
        while (i3 > 0) {
            boolean z = true;
            if (((i2 >> (i3 - 1)) & 1) != 1) {
                z = false;
            }
            a(z);
            i3--;
        }
    }

    public void a(a aVar) {
        int i2 = aVar.f11050c;
        a(this.f11050c + i2);
        for (int i3 = 0; i3 < i2; i3++) {
            a(aVar.b(i3));
        }
    }

    public void a(int i2, byte[] bArr, int i3, int i4) {
        int i5 = i2;
        int i6 = 0;
        while (i6 < i4) {
            int i7 = 0;
            for (int i8 = 0; i8 < 8; i8++) {
                if (b(i5)) {
                    i7 |= 1 << (7 - i8);
                }
                i5++;
            }
            bArr[i3 + i6] = (byte) i7;
            i6++;
            i5 = i5;
        }
    }
}
