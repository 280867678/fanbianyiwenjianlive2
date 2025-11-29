package com.io.liquidlink.p074i;

import android.util.Base64;
import com.bumptech.glide.load.Key;
import java.nio.charset.Charset;

/* renamed from: com.io.liquidlink.i.a */
public class C2106a {
    /* renamed from: a */
    public static String m1921a(String str) {
        return m1922a(str, 0);
    }

    /* renamed from: a */
    public static String m1922a(String str, int i) {
        try {
            return new String(Base64.decode(str, i), Charset.forName(Key.STRING_CHARSET_NAME));
        } catch (Exception unused) {
            return str;
        }
    }
}
