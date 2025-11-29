package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fw */
/* loaded from: classes.dex */
public abstract class AbstractC3643fw extends C3644fx {

    /* renamed from: a */
    private boolean f21033a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3643fw(C3622fb fbVar) {
        super(fbVar);
        this.f21034x.m16334a(this);
    }

    /* renamed from: a */
    protected abstract boolean mo15925a();

    /* renamed from: b */
    protected void mo15885b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public final boolean m16216z() {
        return this.f21033a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public final void m16219A() {
        if (!m16216z()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: B */
    public final void m16218B() {
        if (this.f21033a) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!mo15925a()) {
            this.f21034x.m16344F();
            this.f21033a = true;
        }
    }

    /* renamed from: C */
    public final void m16217C() {
        if (!this.f21033a) {
            mo15885b();
            this.f21034x.m16344F();
            this.f21033a = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }
}
