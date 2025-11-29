package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jh */
/* loaded from: classes.dex */
public abstract class AbstractC3736jh extends C3738jj {

    /* renamed from: b */
    private boolean f21288b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3736jh(C3740jl jlVar) {
        super(jlVar);
        this.f21294a.m16006a(this);
    }

    /* renamed from: a */
    protected abstract boolean mo15861a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public final boolean m16023v() {
        return this.f21288b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final void m16022w() {
        if (!m16023v()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: x */
    public final void m16021x() {
        if (!this.f21288b) {
            mo15861a();
            this.f21294a.m15968r();
            this.f21288b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }
}
