package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* renamed from: com.google.android.gms.common.api.internal.df */
/* loaded from: classes.dex */
final class C3041df extends AbstractC2995br {

    /* renamed from: a */
    private final /* synthetic */ Dialog f21146a;

    /* renamed from: b */
    private final /* synthetic */ RunnableC3040de f21147b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3041df(RunnableC3040de deVar, Dialog dialog) {
        this.f21147b = deVar;
        this.f21146a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2995br
    /* renamed from: a */
    public final void mo22156a() {
        this.f21147b.f21144a.m22159h();
        if (this.f21146a.isShowing()) {
            this.f21146a.dismiss();
        }
    }
}
