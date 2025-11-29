package d.c.c.c.g;

import android.os.SystemClock;
import d.c.c.c.f;
import d.c.c.c.l;
import d.c.c.c.m.j;
import d.c.c.c.m.m;
import d.c.c.c.o;
import java.lang.Thread;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

/* compiled from: CrashCatchDispatcher.java */
/* loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: e  reason: collision with root package name */
    private static a f7561e;

    /* renamed from: a  reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f7562a;

    /* renamed from: c  reason: collision with root package name */
    private b f7564c;

    /* renamed from: b  reason: collision with root package name */
    private HashSet<Thread.UncaughtExceptionHandler> f7563b = new HashSet<>();

    /* renamed from: d  reason: collision with root package name */
    private long f7565d = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashCatchDispatcher.java */
    /* renamed from: d.c.c.c.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0194a extends Thread {
        C0194a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            try {
                while (true) {
                    SystemClock.sleep(Math.abs(new Random().nextLong()) % 5000);
                    a.this.c();
                }
            } catch (Throwable unused) {
            }
        }
    }

    private a() {
        c();
        b();
    }

    private void b() {
        try {
            new C0194a().start();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            Thread.setDefaultUncaughtExceptionHandler(this);
            if (this.f7562a == null) {
                this.f7562a = defaultUncaughtExceptionHandler;
            } else {
                this.f7563b.add(defaultUncaughtExceptionHandler);
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        boolean a2;
        if (SystemClock.uptimeMillis() - this.f7565d >= 20000) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                this.f7565d = SystemClock.uptimeMillis();
                a2 = a(thread, th);
            } finally {
                try {
                } finally {
                }
            }
            if (a2) {
                f fVar = f.JAVA;
                b(thread, th);
                if (a2 && this.f7564c != null && this.f7564c.a(th)) {
                    this.f7564c.a(currentTimeMillis, thread, th);
                    j.a("[uncaughtException] mLaunchCrashDisposer " + th.toString());
                }
            }
        }
    }

    public static a a() {
        if (f7561e == null) {
            f7561e = new a();
        }
        return f7561e;
    }

    private void b(Thread thread, Throwable th) {
        List<d.c.c.c.j> b2 = o.b().b();
        f fVar = f.JAVA;
        for (d.c.c.c.j jVar : b2) {
            try {
                jVar.a(fVar, m.a(th), thread);
            } catch (Throwable th2) {
                j.b(th2);
            }
        }
    }

    public void a(b bVar) {
        this.f7564c = bVar;
    }

    private boolean a(Thread thread, Throwable th) {
        l d2 = o.b().d();
        if (d2 == null) {
            return true;
        }
        try {
            return d2.a(th, thread);
        } catch (Throwable unused) {
            return true;
        }
    }

    private void c(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f7562a;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
