package tencent.p740x3;

import java.lang.Thread;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: tencent.x3.v7 */
/* loaded from: classes.dex */
public final class C6627v7 {

    /* renamed from: c */
    public static C6627v7 f24762c;

    /* renamed from: b */
    public final Map<Thread.UncaughtExceptionHandler, Void> f24764b = new WeakHashMap();

    /* renamed from: a */
    public final Thread.UncaughtExceptionHandler f24763a = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: tencent.x3.v7$a */
    /* loaded from: classes.dex */
    public final class C6628a implements Thread.UncaughtExceptionHandler {
        public C6628a(byte b) {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            Set<Thread.UncaughtExceptionHandler> keySet;
            C6627v7 v7Var = C6627v7.this;
            synchronized (v7Var.f24764b) {
                keySet = v7Var.f24764b.keySet();
            }
            for (Thread.UncaughtExceptionHandler uncaughtExceptionHandler : keySet) {
                try {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } catch (Throwable unused) {
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = C6627v7.this.f24763a;
            if (uncaughtExceptionHandler2 != null) {
                try {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public C6627v7() {
        Thread.setDefaultUncaughtExceptionHandler(new C6628a((byte) 0));
    }
}
