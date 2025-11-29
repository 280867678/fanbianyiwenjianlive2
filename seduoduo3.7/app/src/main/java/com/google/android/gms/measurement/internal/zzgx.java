package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzgx extends zzgu {

    /* renamed from: b */
    public boolean f21607b;

    public zzgx(zzgb zzgbVar) {
        super(zzgbVar);
        this.f21601a.m22395a(this);
    }

    /* renamed from: m */
    public void mo21964m() {
    }

    /* renamed from: n */
    public final void m22336n() {
        if (!m22333r()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: o */
    public final void m22335o() {
        if (this.f21607b) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!mo21963q()) {
            this.f21601a.m22383k();
            this.f21607b = true;
        }
    }

    /* renamed from: p */
    public final void m22334p() {
        if (!this.f21607b) {
            mo21964m();
            this.f21601a.m22383k();
            this.f21607b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    /* renamed from: q */
    public abstract boolean mo21963q();

    /* renamed from: r */
    public final boolean m22333r() {
        return this.f21607b;
    }
}
