package com.google.android.exoplayer2.util;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.util.d */
/* loaded from: classes.dex */
public final class CodecSpecificDataUtil {

    /* renamed from: b */
    private static final int f18352b = 15;

    /* renamed from: d */
    private static final int f18354d = -1;

    /* renamed from: f */
    private static final int f18356f = 2;

    /* renamed from: g */
    private static final int f18357g = 5;

    /* renamed from: h */
    private static final int f18358h = 22;

    /* renamed from: i */
    private static final int f18359i = 29;

    /* renamed from: j */
    private static final int f18360j = 31;

    /* renamed from: a */
    private static final byte[] f18351a = {0, 0, 0, 1};

    /* renamed from: c */
    private static final int[] f18353c = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: e */
    private static final int[] f18355e = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    private CodecSpecificDataUtil() {
    }

    /* renamed from: a */
    public static Pair<Integer, Integer> m20297a(byte[] bArr) throws ParserException {
        return m20298a(new ParsableBitArray(bArr), false);
    }

    /* renamed from: a */
    public static Pair<Integer, Integer> m20298a(ParsableBitArray pVar, boolean z) throws ParserException {
        int a = m20300a(pVar);
        int b = m20294b(pVar);
        int c = pVar.m20212c(4);
        if (a == 5 || a == 29) {
            b = m20294b(pVar);
            a = m20300a(pVar);
            if (a == 22) {
                c = pVar.m20212c(4);
            }
        }
        if (z) {
            if (a != 17) {
                switch (a) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        break;
                    default:
                        switch (a) {
                            case 6:
                            case 7:
                                break;
                            default:
                                switch (a) {
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                        break;
                                    default:
                                        throw new ParserException("Unsupported audio object type: " + a);
                                }
                        }
                }
            }
            m20299a(pVar, a, c);
            switch (a) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int c2 = pVar.m20212c(2);
                    if (c2 == 2 || c2 == 3) {
                        throw new ParserException("Unsupported epConfig: " + c2);
                    }
                    break;
            }
        }
        int i = f18355e[c];
        Assertions.m20402a(i != -1);
        return Pair.create(Integer.valueOf(b), Integer.valueOf(i));
    }

    /* renamed from: a */
    public static byte[] m20302a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f18353c;
            if (i4 >= iArr.length) {
                break;
            }
            if (i == iArr[i4]) {
                i5 = i4;
            }
            i4++;
        }
        int i6 = -1;
        while (true) {
            int[] iArr2 = f18355e;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i != -1 && i6 != -1) {
            return m20301a(2, i5, i6);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i + ", " + i2);
    }

    /* renamed from: a */
    public static byte[] m20301a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* renamed from: a */
    public static byte[] m20295a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = f18351a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, f18351a.length, i2);
        return bArr3;
    }

    /* renamed from: b */
    public static byte[][] m20293b(byte[] bArr) {
        if (!m20292b(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(Integer.valueOf(i));
            i = m20296a(bArr, i + f18351a.length);
        } while (i != -1);
        byte[][] bArr2 = new byte[arrayList.size()];
        int i2 = 0;
        while (i2 < arrayList.size()) {
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            byte[] bArr3 = new byte[(i2 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i2 + 1)).intValue() : bArr.length) - intValue];
            System.arraycopy(bArr, intValue, bArr3, 0, bArr3.length);
            bArr2[i2] = bArr3;
            i2++;
        }
        return bArr2;
    }

    /* renamed from: a */
    private static int m20296a(byte[] bArr, int i) {
        int length = bArr.length - f18351a.length;
        while (i <= length) {
            if (m20292b(bArr, i)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: b */
    private static boolean m20292b(byte[] bArr, int i) {
        if (bArr.length - i <= f18351a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f18351a;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    /* renamed from: a */
    private static int m20300a(ParsableBitArray pVar) {
        int c = pVar.m20212c(5);
        return c == 31 ? pVar.m20212c(6) + 32 : c;
    }

    /* renamed from: b */
    private static int m20294b(ParsableBitArray pVar) {
        int c = pVar.m20212c(4);
        if (c == 15) {
            return pVar.m20212c(24);
        }
        Assertions.m20402a(c < 13);
        return f18353c[c];
    }

    /* renamed from: a */
    private static void m20299a(ParsableBitArray pVar, int i, int i2) {
        pVar.m20215b(1);
        if (pVar.m20209e()) {
            pVar.m20215b(14);
        }
        boolean e = pVar.m20209e();
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                pVar.m20215b(3);
            }
            if (e) {
                if (i == 22) {
                    pVar.m20215b(16);
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    pVar.m20215b(3);
                }
                pVar.m20215b(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }
}
