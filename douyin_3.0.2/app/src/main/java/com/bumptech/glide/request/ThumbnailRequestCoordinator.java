package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* renamed from: com.bumptech.glide.request.j */
/* loaded from: classes.dex */
public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {
    @Nullable

    /* renamed from: a */
    private final RequestCoordinator f12572a;

    /* renamed from: b */
    private final Object f12573b;

    /* renamed from: c */
    private volatile Request f12574c;

    /* renamed from: d */
    private volatile Request f12575d;
    @GuardedBy("requestLock")

    /* renamed from: e */
    private RequestCoordinator.RequestState f12576e = RequestCoordinator.RequestState.CLEARED;
    @GuardedBy("requestLock")

    /* renamed from: f */
    private RequestCoordinator.RequestState f12577f = RequestCoordinator.RequestState.CLEARED;
    @GuardedBy("requestLock")

    /* renamed from: g */
    private boolean f12578g;

    public ThumbnailRequestCoordinator(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        this.f12573b = obj;
        this.f12572a = requestCoordinator;
    }

    /* renamed from: a */
    public void m24269a(Request dVar, Request dVar2) {
        this.f12574c = dVar;
        this.f12575d = dVar2;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public boolean mo24267b(Request dVar) {
        boolean z;
        synchronized (this.f12573b) {
            z = m24256i() && (dVar.equals(this.f12574c) || this.f12576e != RequestCoordinator.RequestState.SUCCESS);
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: i */
    private boolean m24256i() {
        RequestCoordinator requestCoordinator = this.f12572a;
        return requestCoordinator == null || requestCoordinator.mo24267b(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo24265c(Request dVar) {
        boolean z;
        synchronized (this.f12573b) {
            z = m24254k() && dVar.equals(this.f12574c) && !mo24258g();
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public boolean mo24263d(Request dVar) {
        boolean z;
        synchronized (this.f12573b) {
            z = m24255j() && dVar.equals(this.f12574c) && this.f12576e != RequestCoordinator.RequestState.PAUSED;
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    private boolean m24255j() {
        RequestCoordinator requestCoordinator = this.f12572a;
        return requestCoordinator == null || requestCoordinator.mo24263d(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    private boolean m24254k() {
        RequestCoordinator requestCoordinator = this.f12572a;
        return requestCoordinator == null || requestCoordinator.mo24265c(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    /* renamed from: g */
    public boolean mo24258g() {
        boolean z;
        synchronized (this.f12573b) {
            if (!this.f12575d.mo24258g() && !this.f12574c.mo24258g()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: e */
    public void mo24261e(Request dVar) {
        synchronized (this.f12573b) {
            if (dVar.equals(this.f12575d)) {
                this.f12577f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f12576e = RequestCoordinator.RequestState.SUCCESS;
            if (this.f12572a != null) {
                this.f12572a.mo24261e(this);
            }
            if (!this.f12577f.m24453a()) {
                this.f12575d.mo24268b();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public void mo24259f(Request dVar) {
        synchronized (this.f12573b) {
            if (!dVar.equals(this.f12574c)) {
                this.f12577f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f12576e = RequestCoordinator.RequestState.FAILED;
            if (this.f12572a != null) {
                this.f12572a.mo24259f(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: h */
    public RequestCoordinator mo24257h() {
        RequestCoordinator h;
        synchronized (this.f12573b) {
            h = this.f12572a != null ? this.f12572a.mo24257h() : this;
        }
        return h;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public void mo24271a() {
        synchronized (this.f12573b) {
            this.f12578g = true;
            if (!(this.f12576e == RequestCoordinator.RequestState.SUCCESS || this.f12577f == RequestCoordinator.RequestState.RUNNING)) {
                this.f12577f = RequestCoordinator.RequestState.RUNNING;
                this.f12575d.mo24271a();
            }
            if (this.f12578g && this.f12576e != RequestCoordinator.RequestState.RUNNING) {
                this.f12576e = RequestCoordinator.RequestState.RUNNING;
                this.f12574c.mo24271a();
            }
            this.f12578g = false;
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public void mo24268b() {
        synchronized (this.f12573b) {
            this.f12578g = false;
            this.f12576e = RequestCoordinator.RequestState.CLEARED;
            this.f12577f = RequestCoordinator.RequestState.CLEARED;
            this.f12575d.mo24268b();
            this.f12574c.mo24268b();
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: c */
    public void mo24266c() {
        synchronized (this.f12573b) {
            if (!this.f12577f.m24453a()) {
                this.f12577f = RequestCoordinator.RequestState.PAUSED;
                this.f12575d.mo24266c();
            }
            if (!this.f12576e.m24453a()) {
                this.f12576e = RequestCoordinator.RequestState.PAUSED;
                this.f12574c.mo24266c();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo24264d() {
        boolean z;
        synchronized (this.f12573b) {
            z = this.f12576e == RequestCoordinator.RequestState.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public boolean mo24262e() {
        boolean z;
        synchronized (this.f12573b) {
            z = this.f12576e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: f */
    public boolean mo24260f() {
        boolean z;
        synchronized (this.f12573b) {
            z = this.f12576e == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo24270a(Request dVar) {
        if (!(dVar instanceof ThumbnailRequestCoordinator)) {
            return false;
        }
        ThumbnailRequestCoordinator jVar = (ThumbnailRequestCoordinator) dVar;
        if (this.f12574c == null) {
            if (jVar.f12574c != null) {
                return false;
            }
        } else if (!this.f12574c.mo24270a(jVar.f12574c)) {
            return false;
        }
        if (this.f12575d == null) {
            if (jVar.f12575d != null) {
                return false;
            }
        } else if (!this.f12575d.mo24270a(jVar.f12575d)) {
            return false;
        }
        return true;
    }
}
