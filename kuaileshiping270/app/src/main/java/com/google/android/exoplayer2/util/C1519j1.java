package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.CssParser;
import java.net.URL;
import java.util.Random;

/* renamed from: com.google.android.exoplayer2.util.j1 */
/* loaded from: classes3.dex */
public final class C1519j1 {
    public static final C1519j1 OooO00o = new C1519j1();

    public static final String OooO0Oo(String str) {
        C1907tw.OooO0o0(str, "str");
        char[] charArray = str.toCharArray();
        C1907tw.OooO0Oo(charArray, "(this as java.lang.String).toCharArray()");
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            charArray[i] = (char) (charArray[i] ^ 5013);
        }
        return new String(charArray);
    }

    public final String OooO00o(String str) {
        C1907tw.OooO0o0(str, "oldUrl");
        if (!C1766py.OooOOo0(str, "http", false, 2, null)) {
            return str;
        }
        URL url = new URL(str);
        return url.getProtocol() + "://" + url.getHost();
    }

    public final boolean OooO0O0(String str) {
        C1907tw.OooO0o0(str, "s");
        if (!C1766py.OooOO0o(str)) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = C1907tw.OooO0oO(str.charAt(!z ? i : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            String obj = str.subSequence(i, length + 1).toString();
            if (C1766py.OooOOo0(obj, CssParser.RULE_START, false, 2, null) && C1766py.OooOO0O(obj, CssParser.RULE_END, false, 2, null)) {
                return true;
            }
            if (C1766py.OooOOo0(obj, "[", false, 2, null) && C1766py.OooOO0O(obj, "]", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public final String OooO0OO(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("zxcvbnmlkjhgfdsaqwertyuiopQWERTYUIOPASDFGHJKLZXCVBNM1234567890".charAt(random.nextInt(62)));
        }
        String sb2 = sb.toString();
        C1907tw.OooO0Oo(sb2, "stringBuffer.toString()");
        return sb2;
    }
}
