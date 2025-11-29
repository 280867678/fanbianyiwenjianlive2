package e.m.a.b.b;

import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* compiled from: LogUtils.java */
/* loaded from: classes.dex */
public class a {
    public static void a(String str, String str2) {
        Log.e(str, str2);
    }

    public static void b(String str, String str2) {
        Log.i(str, str2);
    }

    public static <T> void a(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.e(str, a(str2, tArr));
        }
    }

    public static <T> void b(String str, String str2, T... tArr) {
        if (str2 != null) {
            Log.i(str, a(str2, tArr));
        }
    }

    public static <T> String a(String str, T[] tArr) {
        try {
            return String.format(Locale.ENGLISH, str.replaceAll("\\{\\}", "%s"), tArr);
        } catch (IllegalFormatException | PatternSyntaxException e2) {
            return "log message error : " + e2.getMessage();
        }
    }
}
