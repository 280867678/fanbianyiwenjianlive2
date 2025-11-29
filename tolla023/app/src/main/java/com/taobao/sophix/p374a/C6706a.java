package com.taobao.sophix.p374a;

import com.taobao.sophix.p375b.C6729b;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6755j;
import java.lang.Thread;

/* renamed from: com.taobao.sophix.a.a */
/* loaded from: classes.dex */
public class C6706a implements Thread.UncaughtExceptionHandler {

    /* renamed from: e */
    private static C6706a f26362e = new C6706a();

    /* renamed from: b */
    private volatile boolean f26364b = false;

    /* renamed from: a */
    private volatile boolean f26363a = false;

    /* renamed from: c */
    private volatile int f26365c = C6755j.m4724a(C6729b.f26429b, "happ_crash_num", 0);

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f26366d = Thread.getDefaultUncaughtExceptionHandler();

    private C6706a() {
    }

    /* renamed from: a */
    public static void m4930a(boolean z) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (z == f26362e.f26364b) {
            return;
        }
        f26362e.f26364b = z;
        if (z) {
            Thread.setDefaultUncaughtExceptionHandler(f26362e);
            C6749e.m4744b("CrashHandler", "set", "crash number", String.valueOf(f26362e.f26365c));
            return;
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Object[] objArr = new Object[6];
        objArr[0] = "current";
        String str = "null";
        objArr[1] = defaultUncaughtExceptionHandler == null ? str : defaultUncaughtExceptionHandler.toString();
        objArr[2] = "sophix";
        C6706a c6706a = f26362e;
        objArr[3] = c6706a == null ? str : c6706a.toString();
        objArr[4] = "origin";
        C6706a c6706a2 = f26362e;
        objArr[5] = (c6706a2 == null || (uncaughtExceptionHandler = c6706a2.f26366d) == null) ? str : uncaughtExceptionHandler.toString();
        C6749e.m4744b("CrashHandler", "handlers", objArr);
        C6706a c6706a3 = f26362e;
        if (defaultUncaughtExceptionHandler != c6706a3) {
            return;
        }
        Object[] objArr2 = new Object[1];
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = c6706a3.f26366d;
        if (uncaughtExceptionHandler2 != null) {
            str = uncaughtExceptionHandler2.toString();
        }
        objArr2[0] = str;
        C6749e.m4744b("handler", "recove", objArr2);
        Thread.setDefaultUncaughtExceptionHandler(f26362e.f26366d);
    }

    /* renamed from: a */
    public static boolean m4931a() {
        return f26362e.f26364b;
    }

    /* renamed from: b */
    public static boolean m4929b() {
        return f26362e.f26363a;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C6749e.m4742d("CrashHandler", "crash happend", new Object[0]);
        if (f26362e.f26364b) {
            if (!(th instanceof OutOfMemoryError)) {
                this.f26363a = true;
                this.f26365c++;
                C6755j.m4721b(C6729b.f26429b, "happ_crash_num", this.f26365c);
                C6749e.m4742d("CrashHandler", "crash is found", "crashNum", Integer.valueOf(this.f26365c));
            }
            m4930a(false);
        }
        this.f26366d.uncaughtException(thread, th);
    }
}
