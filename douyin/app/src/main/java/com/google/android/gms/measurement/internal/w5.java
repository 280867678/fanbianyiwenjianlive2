package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public abstract class w5 extends x5 {

    /* renamed from: b  reason: collision with root package name */
    private boolean f6668b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w5(b5 b5Var) {
        super(b5Var);
        this.f6673a.a(this);
    }

    protected void n() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void o() {
        if (!t()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void p() {
        if (this.f6668b) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!s()) {
            this.f6673a.j();
            this.f6668b = true;
        }
    }

    public final void r() {
        if (!this.f6668b) {
            n();
            this.f6673a.j();
            this.f6668b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    protected abstract boolean s();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean t() {
        return this.f6668b;
    }
}
