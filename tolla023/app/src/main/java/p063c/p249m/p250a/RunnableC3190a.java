package p063c.p249m.p250a;

import android.os.Handler;
import android.os.SystemClock;

/* renamed from: c.m.a.a */
/* loaded from: classes.dex */
public final class RunnableC3190a implements Runnable {

    /* renamed from: a */
    private final Runnable f13236a;

    /* renamed from: b */
    private boolean f13237b;

    public RunnableC3190a(Runnable runnable) {
        this.f13236a = runnable;
    }

    /* renamed from: a */
    public boolean m15909a(Handler handler, long j) {
        if (!handler.post(this)) {
            return false;
        }
        synchronized (this) {
            if (j > 0) {
                long uptimeMillis = SystemClock.uptimeMillis() + j;
                while (!this.f13237b) {
                    long uptimeMillis2 = uptimeMillis - SystemClock.uptimeMillis();
                    if (uptimeMillis2 <= 0) {
                        return false;
                    }
                    try {
                        wait(uptimeMillis2);
                    } catch (InterruptedException unused) {
                    }
                }
            } else {
                while (!this.f13237b) {
                    try {
                        wait();
                    } catch (InterruptedException unused2) {
                    }
                }
            }
            return true;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f13236a.run();
            synchronized (this) {
                this.f13237b = true;
                notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f13237b = true;
                notifyAll();
                throw th;
            }
        }
    }
}
