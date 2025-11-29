package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* renamed from: com.bumptech.glide.request.b */
/* loaded from: classes.dex */
public final class ErrorRequestCoordinator implements RequestCoordinator, Request {

    /* renamed from: a */
    private final Object f12487a;
    @Nullable

    /* renamed from: b */
    private final RequestCoordinator f12488b;

    /* renamed from: c */
    private volatile Request f12489c;

    /* renamed from: d */
    private volatile Request f12490d;
    @GuardedBy("requestLock")

    /* renamed from: e */
    private RequestCoordinator.RequestState f12491e = RequestCoordinator.RequestState.CLEARED;
    @GuardedBy("requestLock")

    /* renamed from: f */
    private RequestCoordinator.RequestState f12492f = RequestCoordinator.RequestState.CLEARED;

    public ErrorRequestCoordinator(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        this.f12487a = obj;
        this.f12488b = requestCoordinator;
    }

    /* renamed from: a */
    public void m24350a(Request dVar, Request dVar2) {
        this.f12489c = dVar;
        this.f12490d = dVar2;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public void mo24271a() {
        synchronized (this.f12487a) {
            if (this.f12491e != RequestCoordinator.RequestState.RUNNING) {
                this.f12491e = RequestCoordinator.RequestState.RUNNING;
                this.f12489c.mo24271a();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public void mo24268b() {
        synchronized (this.f12487a) {
            this.f12491e = RequestCoordinator.RequestState.CLEARED;
            this.f12489c.mo24268b();
            if (this.f12492f != RequestCoordinator.RequestState.CLEARED) {
                this.f12492f = RequestCoordinator.RequestState.CLEARED;
                this.f12490d.mo24268b();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: c */
    public void mo24266c() {
        synchronized (this.f12487a) {
            if (this.f12491e == RequestCoordinator.RequestState.RUNNING) {
                this.f12491e = RequestCoordinator.RequestState.PAUSED;
                this.f12489c.mo24266c();
            }
            if (this.f12492f == RequestCoordinator.RequestState.RUNNING) {
                this.f12492f = RequestCoordinator.RequestState.PAUSED;
                this.f12490d.mo24266c();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo24264d() {
        boolean z;
        synchronized (this.f12487a) {
            if (!(this.f12491e == RequestCoordinator.RequestState.RUNNING || this.f12492f == RequestCoordinator.RequestState.RUNNING)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public boolean mo24262e() {
        boolean z;
        synchronized (this.f12487a) {
            if (!(this.f12491e == RequestCoordinator.RequestState.SUCCESS || this.f12492f == RequestCoordinator.RequestState.SUCCESS)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: f */
    public boolean mo24260f() {
        boolean z;
        synchronized (this.f12487a) {
            z = this.f12491e == RequestCoordinator.RequestState.CLEARED && this.f12492f == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo24270a(Request dVar) {
        if (!(dVar instanceof ErrorRequestCoordinator)) {
            return false;
        }
        ErrorRequestCoordinator bVar = (ErrorRequestCoordinator) dVar;
        return this.f12489c.mo24270a(bVar.f12489c) && this.f12490d.mo24270a(bVar.f12490d);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public boolean mo24267b(Request dVar) {
        boolean z;
        synchronized (this.f12487a) {
            z = m24348i() && m24349g(dVar);
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: i */
    private boolean m24348i() {
        RequestCoordinator requestCoordinator = this.f12488b;
        return requestCoordinator == null || requestCoordinator.mo24267b(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo24265c(Request dVar) {
        boolean z;
        synchronized (this.f12487a) {
            z = m24346k() && m24349g(dVar);
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public boolean mo24263d(Request dVar) {
        boolean z;
        synchronized (this.f12487a) {
            z = m24347j() && m24349g(dVar);
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    private boolean m24347j() {
        RequestCoordinator requestCoordinator = this.f12488b;
        return requestCoordinator == null || requestCoordinator.mo24263d(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    private boolean m24346k() {
        RequestCoordinator requestCoordinator = this.f12488b;
        return requestCoordinator == null || requestCoordinator.mo24265c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: g */
    private boolean m24349g(Request dVar) {
        return dVar.equals(this.f12489c) || (this.f12491e == RequestCoordinator.RequestState.FAILED && dVar.equals(this.f12490d));
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    /* renamed from: g */
    public boolean mo24258g() {
        boolean z;
        synchronized (this.f12487a) {
            if (!this.f12489c.mo24258g() && !this.f12490d.mo24258g()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: e */
    public void mo24261e(Request dVar) {
        synchronized (this.f12487a) {
            if (dVar.equals(this.f12489c)) {
                this.f12491e = RequestCoordinator.RequestState.SUCCESS;
            } else if (dVar.equals(this.f12490d)) {
                this.f12492f = RequestCoordinator.RequestState.SUCCESS;
            }
            if (this.f12488b != null) {
                this.f12488b.mo24261e(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public void mo24259f(Request dVar) {
        synchronized (this.f12487a) {
            if (!dVar.equals(this.f12490d)) {
                this.f12491e = RequestCoordinator.RequestState.FAILED;
                if (this.f12492f != RequestCoordinator.RequestState.RUNNING) {
                    this.f12492f = RequestCoordinator.RequestState.RUNNING;
                    this.f12490d.mo24271a();
                }
                return;
            }
            this.f12492f = RequestCoordinator.RequestState.FAILED;
            if (this.f12488b != null) {
                this.f12488b.mo24259f(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: h */
    public RequestCoordinator mo24257h() {
        RequestCoordinator h;
        synchronized (this.f12487a) {
            h = this.f12488b != null ? this.f12488b.mo24257h() : this;
        }
        return h;
    }
}
