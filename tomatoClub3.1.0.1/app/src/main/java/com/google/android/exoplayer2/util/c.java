package com.google.android.exoplayer2.util;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import com.tencent.ugc.TXRecordCommon;

/* compiled from: CodecSpecificDataUtil.java */
/* loaded from: classes.dex */
public final class c {
    private static final byte[] a = {0, 0, 0, 1};
    private static final int[] b = {96000, 88200, 64000, TXRecordCommon.AUDIO_SAMPLERATE_48000, TXRecordCommon.AUDIO_SAMPLERATE_44100, TXRecordCommon.AUDIO_SAMPLERATE_32000, 24000, 22050, TXRecordCommon.AUDIO_SAMPLERATE_16000, 12000, 11025, TXRecordCommon.AUDIO_SAMPLERATE_8000, 7350};
    private static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static Pair<Integer, Integer> a(byte[] bArr) throws ParserException {
        return a(new n(bArr), false);
    }

    public static byte[] a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    private static int b(n nVar) {
        int a2 = nVar.a(4);
        if (a2 == 15) {
            return nVar.a(24);
        }
        a.a(a2 < 13);
        return b[a2];
    }

    public static Pair<Integer, Integer> a(n nVar, boolean z) throws ParserException {
        int a2 = a(nVar);
        int b2 = b(nVar);
        int a3 = nVar.a(4);
        if (a2 == 5 || a2 == 29) {
            b2 = b(nVar);
            a2 = a(nVar);
            if (a2 == 22) {
                a3 = nVar.a(4);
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
            a(nVar, a2, a3);
            switch (a2) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int a4 = nVar.a(2);
                    if (a4 == 2 || a4 == 3) {
                        throw new ParserException("Unsupported epConfig: " + a4);
                    }
            }
        }
        int i = c[a3];
        if (i == -1) {
            z2 = false;
        }
        a.a(z2);
        return Pair.create(Integer.valueOf(b2), Integer.valueOf(i));
    }

    public static byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, a.length, i2);
        return bArr3;
    }

    private static int a(n nVar) {
        int a2 = nVar.a(5);
        return a2 == 31 ? nVar.a(6) + 32 : a2;
    }

    private static void a(n nVar, int i, int i2) {
        nVar.c(1);
        if (nVar.e()) {
            nVar.c(14);
        }
        boolean e = nVar.e();
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                nVar.c(3);
            }
            if (e) {
                if (i == 22) {
                    nVar.c(16);
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    nVar.c(3);
                }
                nVar.c(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }
}
