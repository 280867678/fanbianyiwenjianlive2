package com;

/* compiled from: ۖۖۢۢۖۢۢۖۢۢۢۢۖۢۢۖۖۖۢۖۢۖۢۖۢۢۢۖۢۖ */
/* renamed from: com.cj */
/* loaded from: classes6.dex */
public final class C3989cj implements AbstractC3988ci {

    /* renamed from: a */
    public final C13445tf f11659a = new C13445tf();

    /* renamed from: b */
    public boolean f11660b;

    /* renamed from: c */
    public boolean f11661c;

    /* renamed from: d */
    public final /* synthetic */ C3994co f11662d;

    public C3989cj(C3994co coVar) {
        this.f11662d = coVar;
    }

    /* renamed from: a */
    public final void m57185a(boolean z) {
        long min;
        synchronized (this.f11662d) {
            this.f11662d.f11691j.m57174f();
            while (this.f11662d.f11683b <= 0 && !this.f11661c && !this.f11660b && this.f11662d.f11692k == null) {
                this.f11662d.m57159h();
            }
            this.f11662d.f11691j.m57171j();
            this.f11662d.m57167b();
            min = Math.min(this.f11662d.f11683b, this.f11659a.f47023b);
            this.f11662d.f11683b -= min;
        }
        this.f11662d.f11691j.m57174f();
        try {
            this.f11662d.f11685d.m33697a(this.f11662d.f11684c, z && min == this.f11659a.f47023b, this.f11659a, min);
        } finally {
            this.f11662d.f11691j.m57171j();
        }
    }

    @Override // com.AbstractC3988ci
    /* renamed from: b */
    public C3991cl mo33664b() {
        return this.f11662d.f11691j;
    }

    @Override // com.AbstractC3988ci, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f11662d) {
            if (!this.f11660b) {
                C3994co coVar = this.f11662d;
                if (!coVar.f11689h.f11661c) {
                    if (this.f11659a.f47023b > 0) {
                        while (this.f11659a.f47023b > 0) {
                            m57185a(true);
                        }
                    } else {
                        coVar.f11685d.m33697a(coVar.f11684c, true, (C13445tf) null, 0L);
                    }
                }
                synchronized (this.f11662d) {
                    this.f11660b = true;
                }
                this.f11662d.f11685d.f38987q.flush();
                this.f11662d.m57170a();
            }
        }
    }

    @Override // com.AbstractC3988ci, java.io.Flushable
    public void flush() {
        synchronized (this.f11662d) {
            this.f11662d.m57167b();
        }
        while (this.f11659a.f47023b > 0) {
            m57185a(false);
            this.f11662d.f11685d.flush();
        }
    }

    @Override // com.AbstractC3988ci
    /* renamed from: a */
    public void mo26149a(C13445tf tfVar, long j) {
        this.f11659a.mo26149a(tfVar, j);
        while (this.f11659a.f47023b >= 16384) {
            m57185a(false);
        }
    }
}
