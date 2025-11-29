package tv.danmaku.ijk.media.player.p360b;

import android.util.Log;
import java.util.Locale;

/* renamed from: tv.danmaku.ijk.media.player.b.a */
/* loaded from: classes2.dex */
public class DebugLog {

    /* renamed from: a */
    public static final boolean f37859a = true;

    /* renamed from: b */
    public static final boolean f37860b = true;

    /* renamed from: c */
    public static final boolean f37861c = true;

    /* renamed from: d */
    public static final boolean f37862d = true;

    /* renamed from: e */
    public static final boolean f37863e = true;

    /* renamed from: a */
    public static void m199a(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: a */
    public static void m198a(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    /* renamed from: a */
    public static void m197a(String str, String str2, Object... objArr) {
        Log.e(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: b */
    public static void m195b(String str, String str2) {
        Log.i(str, str2);
    }

    /* renamed from: b */
    public static void m194b(String str, String str2, Throwable th) {
        Log.i(str, str2, th);
    }

    /* renamed from: b */
    public static void m193b(String str, String str2, Object... objArr) {
        Log.i(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: c */
    public static void m191c(String str, String str2) {
        Log.w(str, str2);
    }

    /* renamed from: c */
    public static void m190c(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }

    /* renamed from: c */
    public static void m189c(String str, String str2, Object... objArr) {
        Log.w(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: d */
    public static void m188d(String str, String str2) {
        Log.d(str, str2);
    }

    /* renamed from: d */
    public static void m187d(String str, String str2, Throwable th) {
        Log.d(str, str2, th);
    }

    /* renamed from: d */
    public static void m186d(String str, String str2, Object... objArr) {
        Log.d(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: e */
    public static void m185e(String str, String str2) {
        Log.v(str, str2);
    }

    /* renamed from: e */
    public static void m184e(String str, String str2, Throwable th) {
        Log.v(str, str2, th);
    }

    /* renamed from: e */
    public static void m183e(String str, String str2, Object... objArr) {
        Log.v(str, String.format(Locale.US, str2, objArr));
    }

    /* renamed from: a */
    public static void m196a(Throwable th) {
        th.printStackTrace();
    }

    /* renamed from: b */
    public static void m192b(Throwable th) {
        Throwable cause = th.getCause();
        if (cause != null) {
            th = cause;
        }
        m196a(th);
    }
}
