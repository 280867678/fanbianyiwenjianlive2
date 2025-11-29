package e.t.a.d;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: TrackTaskManagerThread.java */
/* loaded from: classes2.dex */
public class u implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public t f11778b;

    /* renamed from: c  reason: collision with root package name */
    public ExecutorService f11779c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f11780d = false;

    public u() {
        try {
            this.f11778b = t.b();
            this.f11779c = Executors.newFixedThreadPool(1);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f11780d) {
            try {
                Runnable a2 = this.f11778b.a();
                if (a2 != null) {
                    this.f11779c.execute(a2);
                } else {
                    try {
                        Thread.sleep(300L);
                    } catch (InterruptedException unused) {
                    }
                }
            } catch (Exception unused2) {
                return;
            }
        }
        if (this.f11780d) {
            Runnable a3 = this.f11778b.a();
            while (a3 != null) {
                this.f11779c.execute(a3);
                a3 = this.f11778b.a();
            }
            this.f11779c.shutdown();
        }
    }
}
