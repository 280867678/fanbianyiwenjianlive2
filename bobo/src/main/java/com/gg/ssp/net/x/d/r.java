package com.gg.ssp.net.x.d;

import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.d.b.h;
import com.gg.ssp.net.x.d.f.e;

/* access modifiers changed from: package-private */
/* compiled from: RequestTrackerWrapper */
public final class r implements h {
    private final h a;

    public r(h hVar) {
        this.a = hVar;
    }

    @Override // com.gg.ssp.net.x.d.b.h
    public void a(m mVar) {
        try {
            this.a.a(mVar);
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
    }

    @Override // com.gg.ssp.net.x.d.b.h
    public void b(m mVar) {
        try {
            this.a.b(mVar);
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
    }

    @Override // com.gg.ssp.net.x.d.b.h
    public void a(e eVar) {
        try {
            this.a.a(eVar);
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
    }

    @Override // com.gg.ssp.net.x.d.b.h
    public void a(e eVar, Object obj) {
        try {
            this.a.a(eVar, obj);
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
    }

    @Override // com.gg.ssp.net.x.d.b.h
    public void b(e eVar, Object obj) {
        try {
            this.a.b(eVar, obj);
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
    }

    @Override // com.gg.ssp.net.x.d.b.h
    public void b(e eVar) {
        try {
            this.a.b(eVar);
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
    }

    @Override // com.gg.ssp.net.x.d.b.h
    public void a(e eVar, Throwable th, boolean z) {
        try {
            this.a.a(eVar, th, z);
        } catch (Throwable th2) {
            f.b(th2.getMessage(), th2);
        }
    }

    @Override // com.gg.ssp.net.x.d.b.h
    public void c(e eVar) {
        try {
            this.a.c(eVar);
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
    }
}
