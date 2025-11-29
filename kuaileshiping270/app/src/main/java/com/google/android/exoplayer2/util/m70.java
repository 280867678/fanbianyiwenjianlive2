package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes6.dex */
public final class m70 {
    public final x50 OooO00o;
    public final int OooO0O0;
    public final String OooO0OO;

    public m70(x50 x50Var, int i, String str) {
        this.OooO00o = x50Var;
        this.OooO0O0 = i;
        this.OooO0OO = str;
    }

    public static m70 OooO00o(String str) throws IOException {
        x50 x50Var;
        String str2;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                x50Var = x50.HTTP_1_0;
            } else if (charAt == 1) {
                x50Var = x50.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else if (str.startsWith("ICY ")) {
            x50Var = x50.HTTP_1_0;
            i = 4;
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        int i2 = i + 3;
        if (str.length() >= i2) {
            try {
                int parseInt = Integer.parseInt(str.substring(i, i2));
                if (str.length() <= i2) {
                    str2 = "";
                } else if (str.charAt(i2) == ' ') {
                    str2 = str.substring(i + 4);
                } else {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                return new m70(x50Var, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.OooO00o == x50.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(WebvttCueParser.CHAR_SPACE);
        sb.append(this.OooO0O0);
        if (this.OooO0OO != null) {
            sb.append(WebvttCueParser.CHAR_SPACE);
            sb.append(this.OooO0OO);
        }
        return sb.toString();
    }
}
