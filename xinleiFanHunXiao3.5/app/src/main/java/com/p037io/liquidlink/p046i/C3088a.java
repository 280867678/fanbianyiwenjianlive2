package com.p037io.liquidlink.p046i;

import android.util.Base64;
import java.nio.charset.Charset;

/* renamed from: com.io.liquidlink.i.a */
/* loaded from: classes7.dex */
public class C3088a {
    /* renamed from: a */
    public static String m1331a(String str) {
        return m1330a(str, 0);
    }

    /* renamed from: a */
    public static String m1330a(String str, int i) {
        try {
            return new String(Base64.decode(str, i), Charset.forName("UTF-8"));
        } catch (Exception unused) {
            return str;
        }
    }
}
