package com.huawei.multimedia.audiokit.p259b;

import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* renamed from: com.huawei.multimedia.audiokit.b.b */
/* loaded from: classes4.dex */
public class C7621b {

    /* renamed from: a */
    public static final int f25413a = 6;

    /* renamed from: b */
    public static final int f25414b = 1;

    /* renamed from: c */
    public static final int f25415c = 2;

    /* renamed from: d */
    public static final int f25416d = 3;

    /* renamed from: e */
    public static final int f25417e = 4;

    /* renamed from: f */
    public static final int f25418f = 5;

    /* renamed from: g */
    private static final String f25419g = "log message error : ";

    private C7621b() {
    }

    /* renamed from: a */
    public static void m44324a(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: a */
    public static <T> void m44323a(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.e(str, m44322a(str2, tArr));
        }
    }

    /* renamed from: b */
    public static void m44321b(String str, String str2) {
        Log.w(str, str2);
    }

    /* renamed from: c */
    public static void m44319c(String str, String str2) {
        Log.i(str, str2);
    }

    /* renamed from: b */
    public static <T> void m44320b(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.i(str, m44322a(str2, tArr));
        }
    }

    /* renamed from: d */
    public static void m44317d(String str, String str2) {
        Log.d(str, str2);
    }

    /* renamed from: c */
    public static <T> void m44318c(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.d(str, m44322a(str2, tArr));
        }
    }

    /* renamed from: e */
    public static void m44316e(String str, String str2) {
        Log.v(str, str2);
    }

    /* renamed from: a */
    private static <T> String m44322a(String str, T[] tArr) {
        try {
            return String.format(Locale.ENGLISH, str.replaceAll("\\{\\}", "%s"), tArr);
        } catch (IllegalFormatException | PatternSyntaxException e) {
            return f25419g + e.getMessage();
        }
    }
}
