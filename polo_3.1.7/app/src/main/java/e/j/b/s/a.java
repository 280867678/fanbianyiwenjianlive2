package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import e.j.b.j;
import e.j.b.k;
import java.util.Arrays;
import java.util.Map;

/* compiled from: CodaBarReader.java */
/* loaded from: classes.dex */
public final class a extends q {

    /* renamed from: d  reason: collision with root package name */
    public static final char[] f11157d = "0123456789-$:/.+ABCD".toCharArray();

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f11158e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: f  reason: collision with root package name */
    public static final char[] f11159f = {'A', 'B', 'C', 'D'};

    /* renamed from: a  reason: collision with root package name */
    public final StringBuilder f11160a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    public int[] f11161b = new int[80];

    /* renamed from: c  reason: collision with root package name */
    public int f11162c = 0;

    @Override // e.j.b.s.q
    public j a(int i2, e.j.b.o.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        Arrays.fill(this.f11161b, 0);
        a(aVar);
        int a2 = a();
        this.f11160a.setLength(0);
        int i3 = a2;
        do {
            int b2 = b(i3);
            if (b2 != -1) {
                this.f11160a.append((char) b2);
                i3 += 8;
                if (this.f11160a.length() > 1 && a(f11159f, f11157d[b2])) {
                    break;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } while (i3 < this.f11162c);
        int i4 = i3 - 1;
        int i5 = this.f11161b[i4];
        int i6 = 0;
        for (int i7 = -8; i7 < -1; i7++) {
            i6 += this.f11161b[i3 + i7];
        }
        if (i3 >= this.f11162c || i5 >= i6 / 2) {
            c(a2);
            for (int i8 = 0; i8 < this.f11160a.length(); i8++) {
                StringBuilder sb = this.f11160a;
                sb.setCharAt(i8, f11157d[sb.charAt(i8)]);
            }
            if (a(f11159f, this.f11160a.charAt(0))) {
                StringBuilder sb2 = this.f11160a;
                if (!a(f11159f, sb2.charAt(sb2.length() - 1))) {
                    throw NotFoundException.getNotFoundInstance();
                } else if (this.f11160a.length() > 3) {
                    if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                        StringBuilder sb3 = this.f11160a;
                        sb3.deleteCharAt(sb3.length() - 1);
                        this.f11160a.deleteCharAt(0);
                    }
                    int i9 = 0;
                    for (int i10 = 0; i10 < a2; i10++) {
                        i9 += this.f11161b[i10];
                    }
                    float f2 = i9;
                    while (a2 < i4) {
                        i9 += this.f11161b[a2];
                        a2++;
                    }
                    float f3 = i2;
                    return new j(this.f11160a.toString(), null, new k[]{new k(f2, f3), new k(i9, f3)}, BarcodeFormat.CODABAR);
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public final int b(int i2) {
        int i3 = i2 + 7;
        if (i3 >= this.f11162c) {
            return -1;
        }
        int[] iArr = this.f11161b;
        int i4 = Integer.MAX_VALUE;
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        int i7 = 0;
        for (int i8 = i2; i8 < i3; i8 += 2) {
            int i9 = iArr[i8];
            if (i9 < i6) {
                i6 = i9;
            }
            if (i9 > i7) {
                i7 = i9;
            }
        }
        int i10 = (i6 + i7) / 2;
        int i11 = 0;
        for (int i12 = i2 + 1; i12 < i3; i12 += 2) {
            int i13 = iArr[i12];
            if (i13 < i4) {
                i4 = i13;
            }
            if (i13 > i11) {
                i11 = i13;
            }
        }
        int i14 = (i4 + i11) / 2;
        int i15 = 128;
        int i16 = 0;
        for (int i17 = 0; i17 < 7; i17++) {
            i15 >>= 1;
            if (iArr[i2 + i17] > ((i17 & 1) == 0 ? i10 : i14)) {
                i16 |= i15;
            }
        }
        while (true) {
            int[] iArr2 = f11158e;
            if (i5 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i5] == i16) {
                return i5;
            }
            i5++;
        }
    }

    public final void c(int i2) throws NotFoundException {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f11160a.length() - 1;
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (true) {
            int i6 = f11158e[this.f11160a.charAt(i5)];
            for (int i7 = 6; i7 >= 0; i7--) {
                int i8 = (i7 & 1) + ((i6 & 1) << 1);
                iArr[i8] = iArr[i8] + this.f11161b[i4 + i7];
                iArr2[i8] = iArr2[i8] + 1;
                i6 >>= 1;
            }
            if (i5 >= length) {
                break;
            }
            i4 += 8;
            i5++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i9 = 0; i9 < 2; i9++) {
            fArr2[i9] = 0.0f;
            int i10 = i9 + 2;
            fArr2[i10] = ((iArr[i9] / iArr2[i9]) + (iArr[i10] / iArr2[i10])) / 2.0f;
            fArr[i9] = fArr2[i10];
            fArr[i10] = ((iArr[i10] * 2.0f) + 1.5f) / iArr2[i10];
        }
        loop3: while (true) {
            int i11 = f11158e[this.f11160a.charAt(i3)];
            for (int i12 = 6; i12 >= 0; i12--) {
                int i13 = (i12 & 1) + ((i11 & 1) << 1);
                float f2 = this.f11161b[i2 + i12];
                if (f2 < fArr2[i13] || f2 > fArr[i13]) {
                    break loop3;
                }
                i11 >>= 1;
            }
            if (i3 < length) {
                i2 += 8;
                i3++;
            } else {
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void a(e.j.b.o.a aVar) throws NotFoundException {
        int i2 = 0;
        this.f11162c = 0;
        int d2 = aVar.d(0);
        int c2 = aVar.c();
        if (d2 < c2) {
            boolean z = true;
            while (d2 < c2) {
                if (aVar.b(d2) != z) {
                    i2++;
                } else {
                    a(i2);
                    z = !z;
                    i2 = 1;
                }
                d2++;
            }
            a(i2);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void a(int i2) {
        int[] iArr = this.f11161b;
        int i3 = this.f11162c;
        iArr[i3] = i2;
        this.f11162c = i3 + 1;
        int i4 = this.f11162c;
        if (i4 >= iArr.length) {
            int[] iArr2 = new int[i4 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i4);
            this.f11161b = iArr2;
        }
    }

    public final int a() throws NotFoundException {
        for (int i2 = 1; i2 < this.f11162c; i2 += 2) {
            int b2 = b(i2);
            if (b2 != -1 && a(f11159f, f11157d[b2])) {
                int i3 = 0;
                for (int i4 = i2; i4 < i2 + 7; i4++) {
                    i3 += this.f11161b[i4];
                }
                if (i2 == 1 || this.f11161b[i2 - 1] >= i3 / 2) {
                    return i2;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static boolean a(char[] cArr, char c2) {
        if (cArr != null) {
            for (char c3 : cArr) {
                if (c3 == c2) {
                    return true;
                }
            }
        }
        return false;
    }
}
