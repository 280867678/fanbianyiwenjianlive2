package org1.greenrobot.eventbus;

import android.os.Looper;
import java.io.PrintStream;
import java.util.logging.Level;
import org1.greenrobot.eventbus.p525q.AndroidLogger;

/* renamed from: h.a.a.f */
/* loaded from: classes2.dex */
public interface Logger {

    /* compiled from: Logger.java */
    /* renamed from: h.a.a.f$a */
    /* loaded from: classes2.dex */
    public static class C6263a {
        /* renamed from: a */
        public static Logger m304a() {
            if (!AndroidLogger.m281a() || m303b() == null) {
                return new C6264b();
            }
            return new AndroidLogger("EventBus");
        }

        /* renamed from: b */
        public static Object m303b() {
            try {
                return Looper.getMainLooper();
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* compiled from: Logger.java */
    /* renamed from: h.a.a.f$b */
    /* loaded from: classes2.dex */
    public static class C6264b implements Logger {
        @Override // p522h.p523a.p524a.Logger
        /* renamed from: a */
        public void mo279a(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
        }

        @Override // p522h.p523a.p524a.Logger
        /* renamed from: a */
        public void mo278a(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    /* renamed from: a */
    void mo279a(Level level, String str);

    /* renamed from: a */
    void mo278a(Level level, String str, Throwable th);
}
