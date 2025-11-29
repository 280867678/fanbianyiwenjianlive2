package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public abstract class h9 extends j9 {

    /* renamed from: c  reason: collision with root package name */
    private boolean f6503c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h9(l9 l9Var) {
        super(l9Var);
        this.f6524b.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean s() {
        return this.f6503c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void t() {
        if (!s()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void u() {
        if (!this.f6503c) {
            v();
            this.f6524b.s();
            this.f6503c = true;
            return;
        }
        throw new IllegalStateException("Can't initialize twice");
    }

    protected abstract boolean v();
}
