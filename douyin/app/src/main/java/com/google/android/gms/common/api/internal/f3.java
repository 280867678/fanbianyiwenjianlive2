package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* loaded from: classes.dex */
final class f3 extends r1 {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Dialog f5809a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ e3 f5810b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f3(e3 e3Var, Dialog dialog) {
        this.f5810b = e3Var;
        this.f5809a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.r1
    public final void a() {
        this.f5810b.p0.g();
        if (this.f5809a.isShowing()) {
            this.f5809a.dismiss();
        }
    }
}
