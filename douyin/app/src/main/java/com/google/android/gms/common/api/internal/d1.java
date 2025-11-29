package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d1 extends r1 {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<w0> f5798a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d1(w0 w0Var) {
        this.f5798a = new WeakReference<>(w0Var);
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void a() {
        w0 w0Var = this.f5798a.get();
        if (w0Var != null) {
            w0Var.p();
        }
    }
}
