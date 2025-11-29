package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dc */
/* loaded from: classes.dex */
public abstract class AbstractC3932dc extends C3960ed {

    /* renamed from: a */
    private boolean f22772a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3932dc(C3985fb fbVar) {
        super(fbVar);
        this.f23060x.m18921a(this);
    }

    /* renamed from: A */
    protected void mo19054A() {
    }

    /* renamed from: z */
    protected abstract boolean mo18633z();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public final boolean m19072v() {
        return this.f22772a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final void m19071w() {
        if (!m19072v()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: x */
    public final void m19070x() {
        if (this.f22772a) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!mo18633z()) {
            this.f23060x.m18929F();
            this.f22772a = true;
        }
    }

    /* renamed from: y */
    public final void m19069y() {
        if (!this.f22772a) {
            mo19054A();
            this.f23060x.m18929F();
            this.f22772a = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }
}
