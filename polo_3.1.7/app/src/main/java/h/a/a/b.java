package h.a.a;

import java.util.logging.Level;

/* compiled from: BackgroundPoster.java */
/* loaded from: classes2.dex */
public final class b implements Runnable, k {

    /* renamed from: b  reason: collision with root package name */
    public final j f14642b = new j();

    /* renamed from: c  reason: collision with root package name */
    public final c f14643c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f14644d;

    public b(c cVar) {
        this.f14643c = cVar;
    }

    @Override // h.a.a.k
    public void a(p pVar, Object obj) {
        i a2 = i.a(pVar, obj);
        synchronized (this) {
            this.f14642b.a(a2);
            if (!this.f14644d) {
                this.f14644d = true;
                this.f14643c.a().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                i a2 = this.f14642b.a(1000);
                if (a2 == null) {
                    synchronized (this) {
                        a2 = this.f14642b.a();
                        if (a2 == null) {
                            return;
                        }
                    }
                }
                this.f14643c.a(a2);
            } catch (InterruptedException e2) {
                f b2 = this.f14643c.b();
                Level level = Level.WARNING;
                b2.a(level, Thread.currentThread().getName() + " was interruppted", e2);
                return;
            } finally {
                this.f14644d = false;
            }
        }
    }
}
