package jaygoo.library.m3u8downloader.p476b;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import java.util.Collections;
import java.util.Set;

/* renamed from: jaygoo.library.m3u8downloader.b.e */
/* loaded from: classes2.dex */
public class C18691e {

    /* renamed from: a */
    private static final String f59437a = "NULL_KEY";

    /* renamed from: b */
    private static final String f59438b = "M3U8PreferenceHelper";

    /* renamed from: c */
    private static SharedPreferences f59439c;

    /* renamed from: a */
    public static void m14862a(Context context) {
        f59439c = context.getSharedPreferences(f59438b, 0);
    }

    /* renamed from: a */
    public static void m14857a(String str, Boolean bool, Context context) {
        if (str != null && bool != null && context != null) {
            context.getSharedPreferences(f59438b, 0).edit().putBoolean(str, bool.booleanValue()).commit();
        }
    }

    /* renamed from: c */
    private static String m14845c(String str) {
        if (str != null) {
            return str;
        }
        Log.e(f59437a, "Key is null!!!");
        return f59437a;
    }

    /* renamed from: b */
    private static SharedPreferences.Editor m14853b() {
        return f59439c.edit();
    }

    /* renamed from: a */
    public static void m14854a(@AbstractC0208af String str, boolean z) {
        m14853b().putBoolean(m14845c(str), z).apply();
    }

    /* renamed from: b */
    public static boolean m14846b(@AbstractC0208af String str, boolean z) {
        return f59439c.getBoolean(m14845c(str), z);
    }

    /* renamed from: a */
    public static void m14859a(@AbstractC0208af String str, int i) {
        m14853b().putInt(m14845c(str), i).apply();
    }

    /* renamed from: b */
    public static int m14850b(@AbstractC0208af String str, int i) {
        return f59439c.getInt(m14845c(str), i);
    }

    /* renamed from: a */
    public static void m14858a(@AbstractC0208af String str, long j) {
        m14853b().putLong(m14845c(str), j).apply();
    }

    /* renamed from: b */
    public static long m14849b(@AbstractC0208af String str, long j) {
        return f59439c.getLong(m14845c(str), j);
    }

    /* renamed from: a */
    public static void m14860a(@AbstractC0208af String str, float f) {
        m14853b().putFloat(m14845c(str), f).apply();
    }

    /* renamed from: b */
    public static float m14851b(@AbstractC0208af String str, float f) {
        return f59439c.getFloat(m14845c(str), f);
    }

    /* renamed from: a */
    public static void m14856a(@AbstractC0208af String str, @AbstractC0209ag String str2) {
        m14853b().putString(m14845c(str), str2).apply();
    }

    /* renamed from: b */
    public static String m14848b(@AbstractC0208af String str, @AbstractC0209ag String str2) {
        return f59439c.getString(m14845c(str), str2);
    }

    /* renamed from: a */
    public static void m14855a(@AbstractC0208af String str, @AbstractC0209ag Set<String> set) {
        m14853b().putStringSet(m14845c(str), set).apply();
    }

    /* renamed from: b */
    public static Set<String> m14847b(@AbstractC0208af String str, @AbstractC0209ag Set<String> set) {
        Set<String> stringSet = f59439c.getStringSet(m14845c(str), set);
        if (stringSet == null) {
            return null;
        }
        return Collections.unmodifiableSet(stringSet);
    }

    /* renamed from: a */
    public static void m14861a(String str) {
        m14859a(str, m14850b(str, 0) + 1);
    }

    /* renamed from: b */
    public static void m14852b(String str) {
        m14853b().remove(str).apply();
    }

    /* renamed from: a */
    public static void m14863a() {
        m14853b().clear().commit();
    }
}
