package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public final class h70 {
    public static boolean OooO00o(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    public static boolean OooO0O0(String str) {
        return !str.equals("GET") && !str.equals("HEAD");
    }

    public static boolean OooO0OO(String str) {
        return !str.equals("PROPFIND");
    }

    public static boolean OooO0Oo(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean OooO0o0(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }
}
