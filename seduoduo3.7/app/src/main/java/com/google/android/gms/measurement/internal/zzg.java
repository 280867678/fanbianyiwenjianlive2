package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzg extends zzd {

    /* renamed from: b */
    public boolean f21514b;

    public zzg(zzgb zzgbVar) {
        super(zzgbVar);
        this.f21601a.m22398a(this);
    }

    /* renamed from: u */
    public final boolean m22413u() {
        return this.f21514b;
    }

    /* renamed from: v */
    public final void m22412v() {
        if (!m22413u()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: w */
    public final void m22411w() {
        if (this.f21514b) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!mo22167y()) {
            this.f21601a.m22383k();
            this.f21514b = true;
        }
    }

    /* renamed from: x */
    public final void m22410x() {
        if (!this.f21514b) {
            mo22409z();
            this.f21601a.m22383k();
            this.f21514b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    /* renamed from: y */
    public abstract boolean mo22167y();

    /* renamed from: z */
    public void mo22409z() {
    }
}
