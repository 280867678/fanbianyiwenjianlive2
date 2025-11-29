package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jh */
/* loaded from: classes.dex */
public abstract class AbstractC4099jh extends C4101jj {

    /* renamed from: b */
    private boolean f23314b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC4099jh(C4103jl jlVar) {
        super(jlVar);
        this.f23320a.m18591a(this);
    }

    /* renamed from: a */
    protected abstract boolean mo18446a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public final boolean m18608v() {
        return this.f23314b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final void m18607w() {
        if (!m18608v()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: x */
    public final void m18606x() {
        if (!this.f23314b) {
            mo18446a();
            this.f23320a.m18553r();
            this.f23314b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }
}
