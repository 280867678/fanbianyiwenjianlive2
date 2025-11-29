package tencent.p334k0;

/* renamed from: tencent.k0.a */
/* loaded from: classes.dex */
public final class CancellationSignal {

    /* renamed from: a */
    public boolean f12329a;

    /* renamed from: b */
    public AbstractC2811a f12330b;

    /* renamed from: c */
    public boolean f12331c;

    /* compiled from: CancellationSignal.java */
    /* renamed from: tencent.k0.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2811a {
        /* renamed from: a */
        void mo818a();
    }

    /* renamed from: a */
    public void m7560a() {
        synchronized (this) {
            if (!this.f12329a) {
                this.f12329a = true;
                this.f12331c = true;
                AbstractC2811a aVar = this.f12330b;
                if (aVar != null) {
                    try {
                        aVar.mo818a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f12331c = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (this) {
                    this.f12331c = false;
                    notifyAll();
                }
            }
        }
    }

    /* renamed from: b */
    public void m7559b(AbstractC2811a aVar) {
        synchronized (this) {
            while (this.f12331c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f12330b != aVar) {
                this.f12330b = aVar;
                if (this.f12329a) {
                    aVar.mo818a();
                }
            }
        }
    }
}
