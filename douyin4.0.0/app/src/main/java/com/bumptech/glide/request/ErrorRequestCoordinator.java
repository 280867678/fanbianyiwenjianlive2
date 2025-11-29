package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* renamed from: com.bumptech.glide.request.b */
/* loaded from: classes.dex */
public final class ErrorRequestCoordinator implements RequestCoordinator, Request {

    /* renamed from: a */
    private final Object f14231a;
    @Nullable

    /* renamed from: b */
    private final RequestCoordinator f14232b;

    /* renamed from: c */
    private volatile Request f14233c;

    /* renamed from: d */
    private volatile Request f14234d;
    @GuardedBy("requestLock")

    /* renamed from: e */
    private RequestCoordinator.RequestState f14235e = RequestCoordinator.RequestState.CLEARED;
    @GuardedBy("requestLock")

    /* renamed from: f */
    private RequestCoordinator.RequestState f14236f = RequestCoordinator.RequestState.CLEARED;

    public ErrorRequestCoordinator(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        this.f14231a = obj;
        this.f14232b = requestCoordinator;
    }

    /* renamed from: a */
    public void m27483a(Request dVar, Request dVar2) {
        this.f14233c = dVar;
        this.f14234d = dVar2;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public void mo27404a() {
        synchronized (this.f14231a) {
            if (this.f14235e != RequestCoordinator.RequestState.RUNNING) {
                this.f14235e = RequestCoordinator.RequestState.RUNNING;
                this.f14233c.mo27404a();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public void mo27401b() {
        synchronized (this.f14231a) {
            this.f14235e = RequestCoordinator.RequestState.CLEARED;
            this.f14233c.mo27401b();
            if (this.f14236f != RequestCoordinator.RequestState.CLEARED) {
                this.f14236f = RequestCoordinator.RequestState.CLEARED;
                this.f14234d.mo27401b();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: c */
    public void mo27399c() {
        synchronized (this.f14231a) {
            if (this.f14235e == RequestCoordinator.RequestState.RUNNING) {
                this.f14235e = RequestCoordinator.RequestState.PAUSED;
                this.f14233c.mo27399c();
            }
            if (this.f14236f == RequestCoordinator.RequestState.RUNNING) {
                this.f14236f = RequestCoordinator.RequestState.PAUSED;
                this.f14234d.mo27399c();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo27397d() {
        boolean z;
        synchronized (this.f14231a) {
            if (!(this.f14235e == RequestCoordinator.RequestState.RUNNING || this.f14236f == RequestCoordinator.RequestState.RUNNING)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public boolean mo27395e() {
        boolean z;
        synchronized (this.f14231a) {
            if (!(this.f14235e == RequestCoordinator.RequestState.SUCCESS || this.f14236f == RequestCoordinator.RequestState.SUCCESS)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: f */
    public boolean mo27393f() {
        boolean z;
        synchronized (this.f14231a) {
            z = this.f14235e == RequestCoordinator.RequestState.CLEARED && this.f14236f == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo27403a(Request dVar) {
        if (!(dVar instanceof ErrorRequestCoordinator)) {
            return false;
        }
        ErrorRequestCoordinator bVar = (ErrorRequestCoordinator) dVar;
        return this.f14233c.mo27403a(bVar.f14233c) && this.f14234d.mo27403a(bVar.f14234d);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public boolean mo27400b(Request dVar) {
        boolean z;
        synchronized (this.f14231a) {
            z = m27481i() && m27482g(dVar);
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: i */
    private boolean m27481i() {
        RequestCoordinator requestCoordinator = this.f14232b;
        return requestCoordinator == null || requestCoordinator.mo27400b(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo27398c(Request dVar) {
        boolean z;
        synchronized (this.f14231a) {
            z = m27479k() && m27482g(dVar);
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public boolean mo27396d(Request dVar) {
        boolean z;
        synchronized (this.f14231a) {
            z = m27480j() && m27482g(dVar);
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    private boolean m27480j() {
        RequestCoordinator requestCoordinator = this.f14232b;
        return requestCoordinator == null || requestCoordinator.mo27396d(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    private boolean m27479k() {
        RequestCoordinator requestCoordinator = this.f14232b;
        return requestCoordinator == null || requestCoordinator.mo27398c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: g */
    private boolean m27482g(Request dVar) {
        return dVar.equals(this.f14233c) || (this.f14235e == RequestCoordinator.RequestState.FAILED && dVar.equals(this.f14234d));
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    /* renamed from: g */
    public boolean mo27391g() {
        boolean z;
        synchronized (this.f14231a) {
            if (!this.f14233c.mo27391g() && !this.f14234d.mo27391g()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: e */
    public void mo27394e(Request dVar) {
        synchronized (this.f14231a) {
            if (dVar.equals(this.f14233c)) {
                this.f14235e = RequestCoordinator.RequestState.SUCCESS;
            } else if (dVar.equals(this.f14234d)) {
                this.f14236f = RequestCoordinator.RequestState.SUCCESS;
            }
            if (this.f14232b != null) {
                this.f14232b.mo27394e(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public void mo27392f(Request dVar) {
        synchronized (this.f14231a) {
            if (!dVar.equals(this.f14234d)) {
                this.f14235e = RequestCoordinator.RequestState.FAILED;
                if (this.f14236f != RequestCoordinator.RequestState.RUNNING) {
                    this.f14236f = RequestCoordinator.RequestState.RUNNING;
                    this.f14234d.mo27404a();
                }
                return;
            }
            this.f14236f = RequestCoordinator.RequestState.FAILED;
            if (this.f14232b != null) {
                this.f14232b.mo27392f(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: h */
    public RequestCoordinator mo27390h() {
        RequestCoordinator h;
        synchronized (this.f14231a) {
            h = this.f14232b != null ? this.f14232b.mo27390h() : this;
        }
        return h;
    }
}
