package com.p037io.liquidlink.p046i;

import android.util.Base64;
import java.nio.charset.Charset;

/* renamed from: com.io.liquidlink.i.a */
/* loaded from: classes6.dex */
public class C3090a {
    /* renamed from: a */
    public static String m1458a(String str) {
        return m1457a(str, 0);
    }

    /* renamed from: a */
    public static String m1457a(String str, int i) {
        try {
            return new String(Base64.decode(str, i), Charset.forName("UTF-8"));
        } catch (Exception unused) {
            return str;
        }
    }
}
