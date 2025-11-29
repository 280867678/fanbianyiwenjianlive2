package org.greenrobot.eventbus;

import android.os.Looper;
import java.io.PrintStream;
import java.util.logging.Level;
import org.greenrobot.eventbus.p479r.C7781a;

/* renamed from: org.greenrobot.eventbus.g */
/* loaded from: classes2.dex */
public interface AbstractC7766g {

    /* renamed from: org.greenrobot.eventbus.g$a */
    /* loaded from: classes2.dex */
    public static class C7767a {
        /* renamed from: a */
        public static AbstractC7766g m32707a() {
            return (!C7781a.m32734c() || m32708b() == null) ? new C7768b() : new C7781a("EventBus");
        }

        /* renamed from: b */
        static Object m32708b() {
            try {
                return Looper.getMainLooper();
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* renamed from: org.greenrobot.eventbus.g$b */
    /* loaded from: classes2.dex */
    public static class C7768b implements AbstractC7766g {
        @Override // org.greenrobot.eventbus.AbstractC7766g
        /* renamed from: a */
        public void mo26434a(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
        }

        @Override // org.greenrobot.eventbus.AbstractC7766g
        /* renamed from: b */
        public void mo26435b(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    /* renamed from: a */
    void mo26434a(Level level, String str);

    /* renamed from: b */
    void mo26435b(Level level, String str, Throwable th);
}
