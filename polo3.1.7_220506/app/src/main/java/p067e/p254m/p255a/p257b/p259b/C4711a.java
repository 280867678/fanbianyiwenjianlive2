package p067e.p254m.p255a.p257b.p259b;

import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* compiled from: LogUtils.java */
/* renamed from: e.m.a.b.b.a */
/* loaded from: classes.dex */
public class C4711a {
    /* renamed from: a */
    public static void m4964a(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: b */
    public static void m4961b(String str, String str2) {
        Log.i(str, str2);
    }

    /* renamed from: a */
    public static <T> void m4963a(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.e(str, m4962a(str2, tArr));
        }
    }

    /* renamed from: b */
    public static <T> void m4960b(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.i(str, m4962a(str2, tArr));
        }
    }

    /* renamed from: a */
    public static <T> String m4962a(String str, T[] tArr) {
        try {
            return String.format(Locale.ENGLISH, str.replaceAll("\\{\\}", "%s"), tArr);
        } catch (IllegalFormatException | PatternSyntaxException e) {
            return "log message error : " + e.getMessage();
        }
    }
}
