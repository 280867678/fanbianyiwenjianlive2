package org.greenrobot.eventbus;

import android.os.Looper;
import java.io.PrintStream;
import java.util.logging.Level;
import org.greenrobot.eventbus.p484r.C8184a;

/* renamed from: org.greenrobot.eventbus.g */
/* loaded from: classes2.dex */
public interface AbstractC8169g {

    /* renamed from: org.greenrobot.eventbus.g$a */
    /* loaded from: classes2.dex */
    public static class C8170a {
        /* renamed from: a */
        public static AbstractC8169g m156a() {
            return (!C8184a.m131c() || m155b() == null) ? new C8171b() : new C8184a("EventBus");
        }

        /* renamed from: b */
        static Object m155b() {
            try {
                return Looper.getMainLooper();
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* renamed from: org.greenrobot.eventbus.g$b */
    /* loaded from: classes2.dex */
    public static class C8171b implements AbstractC8169g {
        @Override // org.greenrobot.eventbus.AbstractC8169g
        /* renamed from: a */
        public void mo133a(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
        }

        @Override // org.greenrobot.eventbus.AbstractC8169g
        /* renamed from: b */
        public void mo132b(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    /* renamed from: a */
    void mo133a(Level level, String str);

    /* renamed from: b */
    void mo132b(Level level, String str, Throwable th);
}
