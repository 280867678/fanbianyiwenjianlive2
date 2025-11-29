package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dc */
/* loaded from: classes.dex */
public abstract class AbstractC3569dc extends C3597ed {

    /* renamed from: a */
    private boolean f20746a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3569dc(C3622fb fbVar) {
        super(fbVar);
        this.f21034x.m16336a(this);
    }

    /* renamed from: A */
    protected void mo16469A() {
    }

    /* renamed from: z */
    protected abstract boolean mo16048z();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public final boolean m16487v() {
        return this.f20746a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final void m16486w() {
        if (!m16487v()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: x */
    public final void m16485x() {
        if (this.f20746a) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!mo16048z()) {
            this.f21034x.m16344F();
            this.f20746a = true;
        }
    }

    /* renamed from: y */
    public final void m16484y() {
        if (!this.f20746a) {
            mo16469A();
            this.f21034x.m16344F();
            this.f20746a = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }
}
