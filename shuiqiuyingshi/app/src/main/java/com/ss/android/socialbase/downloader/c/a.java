package com.ss.android.socialbase.downloader.c;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: Logger.java */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static int f4574a = 4;

    /* renamed from: b  reason: collision with root package name */
    private static AbstractC0371a f4575b;

    /* compiled from: Logger.java */
    /* renamed from: com.ss.android.socialbase.downloader.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static abstract class AbstractC0371a {
        public void a(String str, String str2) {
        }

        public void a(String str, String str2, Throwable th) {
        }

        public void b(String str, String str2) {
        }

        public void c(String str, String str2) {
        }

        public void d(String str, String str2) {
        }

        public void e(String str, String str2) {
        }
    }

    public static void a(int i) {
        f4574a = i;
    }

    public static boolean a() {
        return f4574a <= 3;
    }

    public static void a(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f4574a <= 2) {
            Log.v(str, str2);
        }
        AbstractC0371a abstractC0371a = f4575b;
        if (abstractC0371a == null) {
            return;
        }
        abstractC0371a.a(b(str), str2);
    }

    public static void a(String str) {
        b("DownloaderLogger", str);
    }

    public static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return "Downloader-" + str;
        }
        return "DownloaderLogger";
    }

    public static void b(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f4574a <= 3) {
            Log.d(b(str), str2);
        }
        AbstractC0371a abstractC0371a = f4575b;
        if (abstractC0371a == null) {
            return;
        }
        abstractC0371a.b(b(str), str2);
    }

    public static void c(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f4574a <= 4) {
            Log.i(b(str), str2);
        }
        AbstractC0371a abstractC0371a = f4575b;
        if (abstractC0371a == null) {
            return;
        }
        abstractC0371a.c(b(str), str2);
    }

    public static void c(String str) {
        d("DownloaderLogger", str);
    }

    public static void d(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f4574a <= 5) {
            Log.w(b(str), str2);
        }
        AbstractC0371a abstractC0371a = f4575b;
        if (abstractC0371a == null) {
            return;
        }
        abstractC0371a.e(b(str), str2);
    }

    public static void e(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f4574a <= 6) {
            Log.e(b(str), str2);
        }
        AbstractC0371a abstractC0371a = f4575b;
        if (abstractC0371a == null) {
            return;
        }
        abstractC0371a.d(b(str), str2);
    }

    public static void a(String str, String str2, Throwable th) {
        if (str2 == null && th == null) {
            return;
        }
        if (f4574a <= 6) {
            Log.e(b(str), str2, th);
        }
        AbstractC0371a abstractC0371a = f4575b;
        if (abstractC0371a == null) {
            return;
        }
        abstractC0371a.a(b(str), str2, th);
    }
}
