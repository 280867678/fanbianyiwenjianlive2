package com.kwad.sdk.crash;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.kwad.sdk.crash.f;
import com.kwad.sdk.crash.handler.AnrHandler;
import com.kwad.sdk.crash.handler.NativeCrashHandler;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f3547a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f3548b;
    private static Handler c = new Handler(Looper.getMainLooper());
    private static final AtomicBoolean d = new AtomicBoolean(false);
    private static final String[] e = {"c++_shared", "kscutils", "exception-handler"};
    private static boolean f = false;
    private static boolean g = false;

    private static void a(Context context) {
        com.kwad.sdk.crash.handler.c.a().init(com.kwad.sdk.crash.kwai.a.b(), new e() { // from class: com.kwad.sdk.crash.a.3
            @Override // com.kwad.sdk.crash.e
            public final void a(int i, ExceptionMessage exceptionMessage) {
                d.a().a(i, exceptionMessage);
            }
        }, new com.kwad.sdk.crash.report.c() { // from class: com.kwad.sdk.crash.a.4
            @Override // com.kwad.sdk.crash.report.e
            public final File a() {
                return new File(com.kwad.sdk.crash.kwai.a.a(), "java_crash/upload");
            }

            @Override // com.kwad.sdk.crash.report.e
            public final void a(ExceptionMessage exceptionMessage, CountDownLatch countDownLatch) {
                a(exceptionMessage, 1, countDownLatch);
            }
        });
        Thread.setDefaultUncaughtExceptionHandler(new com.kwad.sdk.crash.handler.d(context));
    }

    public static void a(b bVar) {
        if (bVar.j != null && !f3548b) {
            f3548b = true;
            f = bVar.g;
            g = bVar.h;
            try {
                com.kwad.sdk.crash.utils.d.a(bVar.j);
                com.kwad.sdk.crash.kwai.a.a(bVar.j, bVar.q);
                d.a().a(bVar);
                a(bVar.j);
                if (f || g) {
                    f.a(bVar, new f.a() { // from class: com.kwad.sdk.crash.a.1
                        @Override // com.kwad.sdk.crash.f.a
                        public final void a() {
                            a.c.post(new Runnable() { // from class: com.kwad.sdk.crash.a.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (a.f) {
                                        a.g();
                                    }
                                    if (a.g) {
                                        a.b(false, "/sdcard/");
                                    }
                                }
                            });
                        }
                    });
                }
                h();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(final Throwable th) {
        com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.sdk.crash.a.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!com.kwad.sdk.crash.a.a.a(th)) {
                        return;
                    }
                    com.kwad.sdk.crash.handler.a.a(new SdkCaughtException(th));
                } catch (Throwable th2) {
                    com.kwad.sdk.core.d.b.a(th2);
                }
            }
        });
    }

    public static boolean a() {
        if (d.get()) {
            return true;
        }
        try {
            for (String str : e) {
                System.loadLibrary(str);
            }
            d.set(true);
            return true;
        } catch (Throwable unused) {
            d.set(false);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, String str) {
        if (!com.kwad.sdk.crash.kwai.a.a(com.kwad.sdk.crash.kwai.a.d())) {
            return;
        }
        NativeCrashHandler.getInstance().init(com.kwad.sdk.crash.kwai.a.d(), z, str, new com.kwad.sdk.crash.report.c() { // from class: com.kwad.sdk.crash.a.7
            @Override // com.kwad.sdk.crash.report.e
            public final File a() {
                return new File(com.kwad.sdk.crash.kwai.a.a(), "native_crash_log/upload");
            }

            @Override // com.kwad.sdk.crash.report.e
            public final void a(ExceptionMessage exceptionMessage, CountDownLatch countDownLatch) {
                com.kwad.sdk.core.d.b.a("ExceptionCollector", "Native upload");
                a(exceptionMessage, 4, countDownLatch);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g() {
        AnrHandler.getInstance().init(com.kwad.sdk.crash.kwai.a.c(), new e() { // from class: com.kwad.sdk.crash.a.5
            @Override // com.kwad.sdk.crash.e
            public final void a(int i, ExceptionMessage exceptionMessage) {
                d.a().a(i, exceptionMessage);
            }
        }, new com.kwad.sdk.crash.report.c() { // from class: com.kwad.sdk.crash.a.6
            @Override // com.kwad.sdk.crash.report.e
            public final File a() {
                return new File(com.kwad.sdk.crash.kwai.a.a(), "anr_log/upload");
            }

            @Override // com.kwad.sdk.crash.report.e
            public final void a(ExceptionMessage exceptionMessage, CountDownLatch countDownLatch) {
                com.kwad.sdk.core.d.b.a("ExceptionCollector", "ANR upload");
                a(exceptionMessage, 3, countDownLatch);
            }
        });
    }

    private static synchronized void h() {
        synchronized (a.class) {
            if (!f3547a) {
                f3547a = true;
                com.kwad.sdk.core.threads.a.a().postDelayed(new Runnable() { // from class: com.kwad.sdk.crash.a.8
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            a.i();
                        } catch (Throwable unused) {
                        }
                    }
                }, TimeUnit.SECONDS.toMillis(c.f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i() {
        j();
        if (f) {
            k();
        }
        if (g) {
            l();
        }
    }

    private static void j() {
        com.kwad.sdk.core.d.b.a("ExceptionCollector", "reportJavaException");
        com.kwad.sdk.crash.report.f fVar = new com.kwad.sdk.crash.report.f();
        fVar.a(com.kwad.sdk.crash.handler.c.a().getUploader());
        fVar.a(com.kwad.sdk.crash.kwai.a.b());
    }

    private static void k() {
        com.kwad.sdk.core.d.b.a("ExceptionCollector", "reportAnrException");
        com.kwad.sdk.crash.report.b bVar = new com.kwad.sdk.crash.report.b();
        bVar.a(AnrHandler.getInstance().getUploader());
        bVar.a(com.kwad.sdk.crash.kwai.a.c());
    }

    private static void l() {
        com.kwad.sdk.core.d.b.a("ExceptionCollector", "reportNativeException");
        com.kwad.sdk.crash.report.g gVar = new com.kwad.sdk.crash.report.g();
        gVar.a(NativeCrashHandler.getInstance().getUploader());
        gVar.a(com.kwad.sdk.crash.kwai.a.d());
    }
}
