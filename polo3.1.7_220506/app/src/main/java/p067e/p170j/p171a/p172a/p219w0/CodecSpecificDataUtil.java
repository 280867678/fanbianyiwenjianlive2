package p067e.p170j.p171a.p172a.p219w0;

import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import io.agora.rtc.audio.AudioManagerAndroid;
import java.util.ArrayList;

/* renamed from: e.j.a.a.w0.h */
/* loaded from: classes.dex */
public final class CodecSpecificDataUtil {

    /* renamed from: a */
    public static final byte[] f16416a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final int[] f16417b = {96000, 88200, 64000, 48000, AudioManagerAndroid.DEFAULT_SAMPLING_RATE, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: c */
    public static final int[] f16418c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: a */
    public static Pair<Integer, Integer> m6303a(byte[] bArr) throws ParserException {
        return m6304a(new ParsableBitArray(bArr), false);
    }

    /* renamed from: a */
    public static byte[] m6307a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* renamed from: b */
    public static String m6300b(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    /* renamed from: a */
    public static Pair<Integer, Integer> m6304a(ParsableBitArray uVar, boolean z) throws ParserException {
        int a = m6306a(uVar);
        int b = m6299b(uVar);
        int a2 = uVar.m6148a(4);
        if (a == 5 || a == 29) {
            b = m6299b(uVar);
            a = m6306a(uVar);
            if (a == 22) {
                a2 = uVar.m6148a(4);
            }
        }
        boolean z2 = true;
        if (z) {
            if (!(a == 1 || a == 2 || a == 3 || a == 4 || a == 6 || a == 7 || a == 17)) {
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
            m6305a(uVar, a, a2);
            switch (a) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int a3 = uVar.m6148a(2);
                    if (a3 == 2 || a3 == 3) {
                        throw new ParserException("Unsupported epConfig: " + a3);
                    }
            }
        }
        int i = f16418c[a2];
        if (i == -1) {
            z2 = false;
        }
        Assertions.m6343a(z2);
        return Pair.create(Integer.valueOf(b), Integer.valueOf(i));
    }

    @Nullable
    /* renamed from: b */
    public static byte[][] m6298b(byte[] bArr) {
        if (!m6297b(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(Integer.valueOf(i));
            i = m6302a(bArr, i + f16416a.length);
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

    /* renamed from: b */
    public static boolean m6297b(byte[] bArr, int i) {
        if (bArr.length - i <= f16416a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f16416a;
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
    public static byte[] m6308a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f16417b;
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
            int[] iArr2 = f16418c;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i != -1 && i6 != -1) {
            return m6307a(2, i5, i6);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i + ", " + i2);
    }

    /* renamed from: b */
    public static int m6299b(ParsableBitArray uVar) {
        int a = uVar.m6148a(4);
        if (a == 15) {
            return uVar.m6148a(24);
        }
        Assertions.m6343a(a < 13);
        return f16417b[a];
    }

    /* renamed from: a */
    public static byte[] m6301a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = f16416a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, f16416a.length, i2);
        return bArr3;
    }

    /* renamed from: a */
    public static int m6302a(byte[] bArr, int i) {
        int length = bArr.length - f16416a.length;
        while (i <= length) {
            if (m6297b(bArr, i)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: a */
    public static int m6306a(ParsableBitArray uVar) {
        int a = uVar.m6148a(5);
        return a == 31 ? uVar.m6148a(6) + 32 : a;
    }

    /* renamed from: a */
    public static void m6305a(ParsableBitArray uVar, int i, int i2) {
        uVar.m6138c(1);
        if (uVar.m6134f()) {
            uVar.m6138c(14);
        }
        boolean f = uVar.m6134f();
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                uVar.m6138c(3);
            }
            if (f) {
                if (i == 22) {
                    uVar.m6138c(16);
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    uVar.m6138c(3);
                }
                uVar.m6138c(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }
}
