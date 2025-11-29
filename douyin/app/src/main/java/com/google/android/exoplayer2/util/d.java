package com.google.android.exoplayer2.util;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;

/* compiled from: CodecSpecificDataUtil.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    private static final int f5643b = 15;

    /* renamed from: d  reason: collision with root package name */
    private static final int f5645d = -1;
    private static final int f = 2;
    private static final int g = 5;
    private static final int h = 22;
    private static final int i = 29;
    private static final int j = 31;

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f5642a = {0, 0, 0, 1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f5644c = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] e = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    private d() {
    }

    public static Pair<Integer, Integer> a(byte[] bArr) throws ParserException {
        return a(new p(bArr), false);
    }

    public static byte[] a(int i2, int i3, int i4) {
        return new byte[]{(byte) (((i2 << 3) & 248) | ((i3 >> 1) & 7)), (byte) (((i3 << 7) & 128) | ((i4 << 3) & 120))};
    }

    public static byte[][] b(byte[] bArr) {
        if (!b(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        do {
            arrayList.add(Integer.valueOf(i2));
            i2 = a(bArr, i2 + f5642a.length);
        } while (i2 != -1);
        byte[][] bArr2 = new byte[arrayList.size()];
        int i3 = 0;
        while (i3 < arrayList.size()) {
            int intValue = ((Integer) arrayList.get(i3)).intValue();
            byte[] bArr3 = new byte[(i3 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i3 + 1)).intValue() : bArr.length) - intValue];
            System.arraycopy(bArr, intValue, bArr3, 0, bArr3.length);
            bArr2[i3] = bArr3;
            i3++;
        }
        return bArr2;
    }

    public static Pair<Integer, Integer> a(p pVar, boolean z) throws ParserException {
        int a2 = a(pVar);
        int b2 = b(pVar);
        int a3 = pVar.a(4);
        if (a2 == 5 || a2 == 29) {
            b2 = b(pVar);
            a2 = a(pVar);
            if (a2 == 22) {
                a3 = pVar.a(4);
            }
        }
        boolean z2 = true;
        if (z) {
            if (!(a2 == 1 || a2 == 2 || a2 == 3 || a2 == 4 || a2 == 6 || a2 == 7 || a2 == 17)) {
                switch (a2) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw new ParserException("Unsupported audio object type: " + a2);
                }
            }
            a(pVar, a2, a3);
            switch (a2) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int a4 = pVar.a(2);
                    if (a4 == 2 || a4 == 3) {
                        throw new ParserException("Unsupported epConfig: " + a4);
                    }
            }
        }
        int i2 = e[a3];
        if (i2 == -1) {
            z2 = false;
        }
        a.a(z2);
        return Pair.create(Integer.valueOf(b2), Integer.valueOf(i2));
    }

    private static boolean b(byte[] bArr, int i2) {
        if (bArr.length - i2 <= f5642a.length) {
            return false;
        }
        int i3 = 0;
        while (true) {
            byte[] bArr2 = f5642a;
            if (i3 >= bArr2.length) {
                return true;
            }
            if (bArr[i2 + i3] != bArr2[i3]) {
                return false;
            }
            i3++;
        }
    }

    public static byte[] a(int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = -1;
        while (true) {
            int[] iArr = f5644c;
            if (i5 >= iArr.length) {
                break;
            }
            if (i2 == iArr[i5]) {
                i6 = i5;
            }
            i5++;
        }
        int i7 = -1;
        while (true) {
            int[] iArr2 = e;
            if (i4 >= iArr2.length) {
                break;
            }
            if (i3 == iArr2[i4]) {
                i7 = i4;
            }
            i4++;
        }
        if (i2 != -1 && i7 != -1) {
            return a(2, i6, i7);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i2 + ", " + i3);
    }

    private static int b(p pVar) {
        int a2 = pVar.a(4);
        if (a2 == 15) {
            return pVar.a(24);
        }
        a.a(a2 < 13);
        return f5644c[a2];
    }

    public static byte[] a(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = f5642a;
        byte[] bArr3 = new byte[bArr2.length + i3];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i2, bArr3, f5642a.length, i3);
        return bArr3;
    }

    private static int a(byte[] bArr, int i2) {
        int length = bArr.length - f5642a.length;
        while (i2 <= length) {
            if (b(bArr, i2)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    private static int a(p pVar) {
        int a2 = pVar.a(5);
        return a2 == 31 ? pVar.a(6) + 32 : a2;
    }

    private static void a(p pVar, int i2, int i3) {
        pVar.c(1);
        if (pVar.e()) {
            pVar.c(14);
        }
        boolean e2 = pVar.e();
        if (i3 != 0) {
            if (i2 == 6 || i2 == 20) {
                pVar.c(3);
            }
            if (e2) {
                if (i2 == 22) {
                    pVar.c(16);
                }
                if (i2 == 17 || i2 == 19 || i2 == 20 || i2 == 23) {
                    pVar.c(3);
                }
                pVar.c(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }
}
