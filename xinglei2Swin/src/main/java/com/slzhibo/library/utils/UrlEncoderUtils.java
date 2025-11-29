package com.slzhibo.library.utils;

import android.text.TextUtils;
import java.net.URLEncoder;
import org.slf4j.Marker;

public class UrlEncoderUtils {
    private UrlEncoderUtils() {
    }

    public static String encode(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return URLEncoder.encode(str).replace(Marker.ANY_NON_NULL_MARKER, "%20");
    }

    public static java.lang.String encode(java.lang.String r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r2);
        if (r0 == 0) goto L_0x0009;
    L_0x0006:
        r2 = "";
        return r2;
    L_0x0009:
        r3 = java.net.URLEncoder.encode(r2, r3);	 Catch:{ UnsupportedEncodingException -> 0x0016 }
        r0 = "+";	 Catch:{ UnsupportedEncodingException -> 0x0016 }
        r1 = "%20";	 Catch:{ UnsupportedEncodingException -> 0x0016 }
        r2 = r3.replace(r0, r1);	 Catch:{ UnsupportedEncodingException -> 0x0016 }
        return r2;
    L_0x0016:
        r2 = encode(r2);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.UrlEncoderUtils.encode(java.lang.String, java.lang.String):java.lang.String");
    }

    public static String escape(String str) {
        StringBuilder stringBuilder = new StringBuilder(20);
        stringBuilder.ensureCapacity(str.length() * 6);
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!(Character.isDigit(charAt) || Character.isLowerCase(charAt))) {
                if (!Character.isUpperCase(charAt)) {
                    if (charAt < 'Ā') {
                        stringBuilder.append("%");
                        if (charAt < '\u0010') {
                            stringBuilder.append("0");
                        }
                        stringBuilder.append(Integer.toString(charAt, 16));
                    } else {
                        stringBuilder.append("%u");
                        stringBuilder.append(Integer.toString(charAt, 16));
                    }
                }
            }
            stringBuilder.append(charAt);
        }
        return stringBuilder.toString();
    }
}
