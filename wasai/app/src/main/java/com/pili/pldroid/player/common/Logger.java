package com.pili.pldroid.player.common;

import android.util.Log;

/* renamed from: com.pili.pldroid.player.common.a */
/* loaded from: classes.dex */
public class Logger {

    /* renamed from: a */
    public static int f17305a = 4;

    /* renamed from: b */
    private static int f17306b = 1;

    /* renamed from: a */
    public static void m6764a(int i) {
        f17306b = i;
    }

    /* renamed from: a */
    public static void m6763a(String str, String str2) {
        if (f17306b <= 2) {
            Log.i(str, str2);
        }
    }

    /* renamed from: b */
    public static void m6762b(String str, String str2) {
        if (f17306b <= 3) {
            Log.w(str, str2);
        }
    }

    /* renamed from: c */
    public static void m6761c(String str, String str2) {
        if (f17306b <= 4) {
            Log.e(str, str2);
        }
    }
}
