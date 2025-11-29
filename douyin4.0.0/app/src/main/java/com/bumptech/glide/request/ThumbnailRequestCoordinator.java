package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* renamed from: com.bumptech.glide.request.j */
/* loaded from: classes.dex */
public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {
    @Nullable

    /* renamed from: a */
    private final RequestCoordinator f14316a;

    /* renamed from: b */
    private final Object f14317b;

    /* renamed from: c */
    private volatile Request f14318c;

    /* renamed from: d */
    private volatile Request f14319d;
    @GuardedBy("requestLock")

    /* renamed from: e */
    private RequestCoordinator.RequestState f14320e = RequestCoordinator.RequestState.CLEARED;
    @GuardedBy("requestLock")

    /* renamed from: f */
    private RequestCoordinator.RequestState f14321f = RequestCoordinator.RequestState.CLEARED;
    @GuardedBy("requestLock")

    /* renamed from: g */
    private boolean f14322g;

    public ThumbnailRequestCoordinator(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        this.f14317b = obj;
        this.f14316a = requestCoordinator;
    }

    /* renamed from: a */
    public void m27402a(Request dVar, Request dVar2) {
        this.f14318c = dVar;
        this.f14319d = dVar2;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public boolean mo27400b(Request dVar) {
        boolean z;
        synchronized (this.f14317b) {
            z = m27389i() && (dVar.equals(this.f14318c) || this.f14320e != RequestCoordinator.RequestState.SUCCESS);
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: i */
    private boolean m27389i() {
        RequestCoordinator requestCoordinator = this.f14316a;
        return requestCoordinator == null || requestCoordinator.mo27400b(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo27398c(Request dVar) {
        boolean z;
        synchronized (this.f14317b) {
            z = m27387k() && dVar.equals(this.f14318c) && !mo27391g();
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public boolean mo27396d(Request dVar) {
        boolean z;
        synchronized (this.f14317b) {
            z = m27388j() && dVar.equals(this.f14318c) && this.f14320e != RequestCoordinator.RequestState.PAUSED;
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    private boolean m27388j() {
        RequestCoordinator requestCoordinator = this.f14316a;
        return requestCoordinator == null || requestCoordinator.mo27396d(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    private boolean m27387k() {
        RequestCoordinator requestCoordinator = this.f14316a;
        return requestCoordinator == null || requestCoordinator.mo27398c(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    /* renamed from: g */
    public boolean mo27391g() {
        boolean z;
        synchronized (this.f14317b) {
            if (!this.f14319d.mo27391g() && !this.f14318c.mo27391g()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: e */
    public void mo27394e(Request dVar) {
        synchronized (this.f14317b) {
            if (dVar.equals(this.f14319d)) {
                this.f14321f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f14320e = RequestCoordinator.RequestState.SUCCESS;
            if (this.f14316a != null) {
                this.f14316a.mo27394e(this);
            }
            if (!this.f14321f.m27586a()) {
                this.f14319d.mo27401b();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public void mo27392f(Request dVar) {
        synchronized (this.f14317b) {
            if (!dVar.equals(this.f14318c)) {
                this.f14321f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f14320e = RequestCoordinator.RequestState.FAILED;
            if (this.f14316a != null) {
                this.f14316a.mo27392f(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: h */
    public RequestCoordinator mo27390h() {
        RequestCoordinator h;
        synchronized (this.f14317b) {
            h = this.f14316a != null ? this.f14316a.mo27390h() : this;
        }
        return h;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public void mo27404a() {
        synchronized (this.f14317b) {
            this.f14322g = true;
            if (!(this.f14320e == RequestCoordinator.RequestState.SUCCESS || this.f14321f == RequestCoordinator.RequestState.RUNNING)) {
                this.f14321f = RequestCoordinator.RequestState.RUNNING;
                this.f14319d.mo27404a();
            }
            if (this.f14322g && this.f14320e != RequestCoordinator.RequestState.RUNNING) {
                this.f14320e = RequestCoordinator.RequestState.RUNNING;
                this.f14318c.mo27404a();
            }
            this.f14322g = false;
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public void mo27401b() {
        synchronized (this.f14317b) {
            this.f14322g = false;
            this.f14320e = RequestCoordinator.RequestState.CLEARED;
            this.f14321f = RequestCoordinator.RequestState.CLEARED;
            this.f14319d.mo27401b();
            this.f14318c.mo27401b();
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: c */
    public void mo27399c() {
        synchronized (this.f14317b) {
            if (!this.f14321f.m27586a()) {
                this.f14321f = RequestCoordinator.RequestState.PAUSED;
                this.f14319d.mo27399c();
            }
            if (!this.f14320e.m27586a()) {
                this.f14320e = RequestCoordinator.RequestState.PAUSED;
                this.f14318c.mo27399c();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo27397d() {
        boolean z;
        synchronized (this.f14317b) {
            z = this.f14320e == RequestCoordinator.RequestState.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public boolean mo27395e() {
        boolean z;
        synchronized (this.f14317b) {
            z = this.f14320e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: f */
    public boolean mo27393f() {
        boolean z;
        synchronized (this.f14317b) {
            z = this.f14320e == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo27403a(Request dVar) {
        if (!(dVar instanceof ThumbnailRequestCoordinator)) {
            return false;
        }
        ThumbnailRequestCoordinator jVar = (ThumbnailRequestCoordinator) dVar;
        if (this.f14318c == null) {
            if (jVar.f14318c != null) {
                return false;
            }
        } else if (!this.f14318c.mo27403a(jVar.f14318c)) {
            return false;
        }
        if (this.f14319d == null) {
            if (jVar.f14319d != null) {
                return false;
            }
        } else if (!this.f14319d.mo27403a(jVar.f14319d)) {
            return false;
        }
        return true;
    }
}
