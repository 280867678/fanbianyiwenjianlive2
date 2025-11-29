package e.i.a.a;

import com.flurry.android.Constants;
import io.agora.rtc.internal.RtcEngineEvent;

/* compiled from: Pinyin.java */
/* loaded from: classes.dex */
public final class a {
    public static int a(char c2) {
        int i2 = c2 - 19968;
        if (i2 >= 0 && i2 < 7000) {
            return a(b.f8857a, b.f8858b, i2);
        }
        if (7000 > i2 || i2 >= 14000) {
            return a(d.f8861a, d.f8862b, i2 - RtcEngineEvent.EvtType.EVT_RECAP_INDICATION);
        }
        return a(c.f8859a, c.f8860b, i2 - 7000);
    }

    public static boolean b(char c2) {
        return (19968 <= c2 && c2 <= 40869 && a(c2) > 0) || 12295 == c2;
    }

    public static String c(char c2) {
        if (b(c2)) {
            return c2 == 12295 ? "LING" : e.f8864b[a(c2)];
        }
        return String.valueOf(c2);
    }

    public static short a(byte[] bArr, byte[] bArr2, int i2) {
        int i3 = i2 % 8;
        short s = (short) (bArr2[i2] & Constants.UNKNOWN);
        return (bArr[i2 / 8] & e.f8863a[i3]) != 0 ? (short) (s | 256) : s;
    }
}
