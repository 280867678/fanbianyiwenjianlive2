package com.google.android.exoplayer2.util;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import com.tencent.ugc.TXRecordCommon;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.util.d */
/* loaded from: classes4.dex */
public final class C6818d {

    /* renamed from: b */
    private static final int f22497b = 15;

    /* renamed from: d */
    private static final int f22499d = -1;

    /* renamed from: f */
    private static final int f22501f = 2;

    /* renamed from: g */
    private static final int f22502g = 5;

    /* renamed from: h */
    private static final int f22503h = 22;

    /* renamed from: i */
    private static final int f22504i = 29;

    /* renamed from: j */
    private static final int f22505j = 31;

    /* renamed from: a */
    private static final byte[] f22496a = {0, 0, 0, 1};

    /* renamed from: c */
    private static final int[] f22498c = {96000, 88200, C17720u.f56317ao, TXRecordCommon.AUDIO_SAMPLERATE_48000, TXRecordCommon.AUDIO_SAMPLERATE_44100, TXRecordCommon.AUDIO_SAMPLERATE_32000, 24000, 22050, TXRecordCommon.AUDIO_SAMPLERATE_16000, 12000, 11025, 8000, 7350};

    /* renamed from: e */
    private static final int[] f22500e = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    private C6818d() {
    }

    /* renamed from: a */
    public static Pair<Integer, Integer> m47705a(byte[] bArr) throws ParserException {
        return m47706a(new C6835q(bArr), false);
    }

    /* renamed from: a */
    public static Pair<Integer, Integer> m47706a(C6835q qVar, boolean z) throws ParserException {
        int a = m47708a(qVar);
        int b = m47702b(qVar);
        int c = qVar.m47618c(4);
        if (a == 5 || a == 29) {
            b = m47702b(qVar);
            a = m47708a(qVar);
            if (a == 22) {
                c = qVar.m47618c(4);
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
            m47707a(qVar, a, c);
            switch (a) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int c2 = qVar.m47618c(2);
                    if (c2 == 2 || c2 == 3) {
                        throw new ParserException("Unsupported epConfig: " + c2);
                    }
            }
        }
        int i = f22500e[c];
        if (i == -1) {
            z2 = false;
        }
        C6808a.m47824a(z2);
        return Pair.create(Integer.valueOf(b), Integer.valueOf(i));
    }

    /* renamed from: a */
    public static byte[] m47710a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int[] iArr = f22498c;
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
            int[] iArr2 = f22500e;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i != -1 && i6 != -1) {
            return m47709a(2, i5, i6);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i + ", " + i2);
    }

    /* renamed from: a */
    public static byte[] m47709a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* renamed from: a */
    public static byte[] m47703a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = f22496a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, f22496a.length, i2);
        return bArr3;
    }

    /* renamed from: b */
    public static byte[][] m47701b(byte[] bArr) {
        if (!m47700b(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(Integer.valueOf(i));
            i = m47704a(bArr, i + f22496a.length);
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
    private static int m47704a(byte[] bArr, int i) {
        int length = bArr.length - f22496a.length;
        while (i <= length) {
            if (m47700b(bArr, i)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: b */
    private static boolean m47700b(byte[] bArr, int i) {
        if (bArr.length - i <= f22496a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f22496a;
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
    private static int m47708a(C6835q qVar) {
        int c = qVar.m47618c(5);
        return c == 31 ? qVar.m47618c(6) + 32 : c;
    }

    /* renamed from: b */
    private static int m47702b(C6835q qVar) {
        int c = qVar.m47618c(4);
        if (c == 15) {
            return qVar.m47618c(24);
        }
        C6808a.m47824a(c < 13);
        return f22498c[c];
    }

    /* renamed from: a */
    private static void m47707a(C6835q qVar, int i, int i2) {
        qVar.m47621b(1);
        if (qVar.m47615e()) {
            qVar.m47621b(14);
        }
        boolean e = qVar.m47615e();
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                qVar.m47621b(3);
            }
            if (e) {
                if (i == 22) {
                    qVar.m47621b(16);
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    qVar.m47621b(3);
                }
                qVar.m47621b(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }
}
