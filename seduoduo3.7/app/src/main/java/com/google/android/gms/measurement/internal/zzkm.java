package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzkm extends zzkn {

    /* renamed from: c */
    public boolean f21902c;

    public zzkm(zzkp zzkpVar) {
        super(zzkpVar);
        this.f21903b.m22120a(this);
    }

    /* renamed from: r */
    public final boolean m22144r() {
        return this.f21902c;
    }

    /* renamed from: s */
    public final void m22143s() {
        if (!m22144r()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: t */
    public final void m22142t() {
        if (!this.f21902c) {
            mo21953u();
            this.f21903b.m22070x();
            this.f21902c = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    /* renamed from: u */
    public abstract boolean mo21953u();
}
