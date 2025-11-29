package com.github.p275a.p276a;

import io.agora.rtc.internal.RtcEngineEvent;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.github.a.a.a */
/* loaded from: classes.dex */
public final class Pinyin {
    /* renamed from: a */
    public static String m9927a(char c) {
        if (m9925b(c)) {
            return c == 12295 ? "LING" : PinyinData.f14873b[m9924c(c)];
        }
        return String.valueOf(c);
    }

    /* renamed from: b */
    public static boolean m9925b(char c) {
        return (19968 <= c && c <= 40869 && m9924c(c) > 0) || 12295 == c;
    }

    /* renamed from: c */
    private static int m9924c(char c) {
        int i = c - 19968;
        if (i >= 0 && i < 7000) {
            return m9926a(PinyinCode1.f14866a, PinyinCode1.f14867b, i);
        }
        if (7000 > i || i >= 14000) {
            return m9926a(PinyinCode3.f14870a, PinyinCode3.f14871b, i - RtcEngineEvent.EvtType.EVT_RECAP_INDICATION);
        }
        return m9926a(PinyinCode2.f14868a, PinyinCode2.f14869b, i - 7000);
    }

    /* renamed from: a */
    private static short m9926a(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i % 8;
        short s = (short) (bArr2[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
        return (bArr[i / 8] & PinyinData.f14872a[i2]) != 0 ? (short) (s | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE) : s;
    }
}
