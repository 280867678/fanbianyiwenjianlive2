package com.heytap.p283a.p287d;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: com.heytap.a.d.a */
/* loaded from: classes.dex */
public class C3145a {
    /* renamed from: a */
    private static String m9598a() {
        byte[] a = m9596a(m9597a("com.nearme.mcs"));
        return a != null ? new String(a, Charset.forName("UTF-8")) : "";
    }

    /* renamed from: a */
    public static byte[] m9597a(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    /* renamed from: a */
    public static byte[] m9596a(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            byte b = bArr[i];
            int i2 = i + 1;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    /* renamed from: b */
    public static String m9595b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return AbstractC3146b.m9593a(str, m9598a());
        } catch (Exception e) {
            C3147c.m9591b("desDecrypt-" + e.getMessage());
            return "";
        }
    }
}
