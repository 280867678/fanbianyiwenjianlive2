package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fw */
/* loaded from: classes.dex */
public abstract class AbstractC4006fw extends C4007fx {

    /* renamed from: a */
    private boolean f23059a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4006fw(C3985fb fbVar) {
        super(fbVar);
        this.f23060x.m18919a(this);
    }

    /* renamed from: a */
    protected abstract boolean mo18510a();

    /* renamed from: b */
    protected void mo18470b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public final boolean m18801z() {
        return this.f23059a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public final void m18804A() {
        if (!m18801z()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: B */
    public final void m18803B() {
        if (this.f23059a) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!mo18510a()) {
            this.f23060x.m18929F();
            this.f23059a = true;
        }
    }

    /* renamed from: C */
    public final void m18802C() {
        if (!this.f23059a) {
            mo18470b();
            this.f23060x.m18929F();
            this.f23059a = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }
}
