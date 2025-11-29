package p067e.p167i.p168a.p169a;

import com.flurry.android.Constants;
import io.agora.rtc.internal.RtcEngineEvent;

/* renamed from: e.i.a.a.a */
/* loaded from: classes.dex */
public final class Pinyin {
    /* renamed from: a */
    public static int m8836a(char c) {
        int i = c - 19968;
        if (i >= 0 && i < 7000) {
            return m8835a(PinyinCode1.f13338a, PinyinCode1.f13339b, i);
        }
        if (7000 > i || i >= 14000) {
            return m8835a(PinyinCode3.f13342a, PinyinCode3.f13343b, i - RtcEngineEvent.EvtType.EVT_RECAP_INDICATION);
        }
        return m8835a(PinyinCode2.f13340a, PinyinCode2.f13341b, i - 7000);
    }

    /* renamed from: b */
    public static boolean m8834b(char c) {
        return (19968 <= c && c <= 40869 && m8836a(c) > 0) || 12295 == c;
    }

    /* renamed from: c */
    public static String m8833c(char c) {
        if (m8834b(c)) {
            return c == 12295 ? "LING" : PinyinData.f13345b[m8836a(c)];
        }
        return String.valueOf(c);
    }

    /* renamed from: a */
    public static short m8835a(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i % 8;
        short s = (short) (bArr2[i] & Constants.UNKNOWN);
        return (bArr[i / 8] & PinyinData.f13344a[i2]) != 0 ? (short) (s | 256) : s;
    }
}
