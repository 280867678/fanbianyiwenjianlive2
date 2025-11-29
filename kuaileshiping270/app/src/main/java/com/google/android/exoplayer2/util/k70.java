package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.net.Proxy;

/* loaded from: classes6.dex */
public final class k70 {
    public static String OooO00o(z50 z50Var, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(z50Var.OooO0oO());
        sb.append(WebvttCueParser.CHAR_SPACE);
        if (OooO0O0(z50Var, type)) {
            sb.append(z50Var.OooOO0());
        } else {
            sb.append(OooO0OO(z50Var.OooOO0()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    public static boolean OooO0O0(z50 z50Var, Proxy.Type type) {
        return !z50Var.OooO0o() && type == Proxy.Type.HTTP;
    }

    public static String OooO0OO(s50 s50Var) {
        String OooO0oo = s50Var.OooO0oo();
        String OooOO0 = s50Var.OooOO0();
        if (OooOO0 == null) {
            return OooO0oo;
        }
        return OooO0oo + '?' + OooOO0;
    }
}
