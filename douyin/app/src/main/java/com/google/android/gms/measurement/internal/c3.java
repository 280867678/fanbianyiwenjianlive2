package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public abstract class c3 extends d4 {

    /* renamed from: b  reason: collision with root package name */
    private boolean f6448b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c3(b5 b5Var) {
        super(b5Var);
        this.f6673a.a(this);
    }

    protected abstract boolean A();

    protected void v() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean w() {
        return this.f6448b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void x() {
        if (!w()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void y() {
        if (this.f6448b) {
            throw new IllegalStateException("Can't initialize twice");
        } else if (!A()) {
            this.f6673a.j();
            this.f6448b = true;
        }
    }

    public final void z() {
        if (!this.f6448b) {
            v();
            this.f6673a.j();
            this.f6448b = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }
}
