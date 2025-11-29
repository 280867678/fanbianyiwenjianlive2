package tencent.p374l9;

import android.util.Log;

/* renamed from: tencent.l9.f */
/* loaded from: classes.dex */
public class Logger {

    /* renamed from: a */
    public static final Logger f13258a = new Logger("FirebaseCrashlytics");

    public Logger(String str) {
    }

    /* renamed from: a */
    public final boolean m7188a(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    /* renamed from: b */
    public void m7187b(String str) {
        if (m7188a(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    /* renamed from: c */
    public void m7186c(String str) {
        if (m7188a(6)) {
            Log.e("FirebaseCrashlytics", str, null);
        }
    }

    /* renamed from: d */
    public void m7185d(String str, Throwable th) {
        if (m7188a(6)) {
            Log.e("FirebaseCrashlytics", str, th);
        }
    }

    /* renamed from: e */
    public void m7184e(String str) {
        if (m7188a(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    /* renamed from: f */
    public void m7183f(String str) {
        if (m7188a(5)) {
            Log.w("FirebaseCrashlytics", str, null);
        }
    }

    /* renamed from: g */
    public void m7182g(String str, Throwable th) {
        if (m7188a(5)) {
            Log.w("FirebaseCrashlytics", str, th);
        }
    }
}
