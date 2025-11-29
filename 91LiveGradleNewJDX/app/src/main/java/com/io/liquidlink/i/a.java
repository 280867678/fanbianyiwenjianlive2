package com.io.liquidlink.i;

import android.util.Base64;
import com.bumptech.glide.load.Key;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public class a {
    public static String a(String str) {
        return a(str, 0);
    }

    public static String a(String str, int i) {
        try {
            return new String(Base64.decode(str, i), Charset.forName(Key.STRING_CHARSET_NAME));
        } catch (Exception unused) {
            return str;
        }
    }
}
