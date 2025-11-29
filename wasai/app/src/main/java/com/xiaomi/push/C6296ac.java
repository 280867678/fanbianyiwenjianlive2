package com.xiaomi.push;

import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.xiaomi.push.ac */
/* loaded from: classes2.dex */
public class C6296ac {
    /* renamed from: a */
    public static int m2695a(byte[] bArr) {
        if (bArr.length == 4) {
            return (bArr[3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | 0 | ((bArr[0] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 24) | ((bArr[1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((bArr[2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
        }
        throw new IllegalArgumentException("the length of bytes must be 4");
    }

    /* renamed from: a */
    public static byte[] m2696a(int i) {
        return new byte[]{(byte) (i >> 24), (byte) (i >> 16), (byte) (i >> 8), (byte) i};
    }
}
