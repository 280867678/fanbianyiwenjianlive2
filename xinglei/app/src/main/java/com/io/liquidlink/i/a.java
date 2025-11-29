package com.io.liquidlink.i;

import android.util.Base64;
import java.nio.charset.Charset;

/* loaded from: classes6.dex */
public class a {
    public static String a(String str) {
        return a(str, 0);
    }

    public static String a(String str, int i) {
        try {
            return new String(Base64.decode(str, i), Charset.forName("UTF-8"));
        } catch (Exception unused) {
            return str;
        }
    }
}
