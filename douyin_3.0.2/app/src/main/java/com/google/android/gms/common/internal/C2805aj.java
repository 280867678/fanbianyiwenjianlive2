package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* renamed from: com.google.android.gms.common.internal.aj */
/* loaded from: classes.dex */
final class C2805aj extends AbstractDialogInterface$OnClickListenerC2870i {

    /* renamed from: a */
    private final /* synthetic */ Intent f19439a;

    /* renamed from: b */
    private final /* synthetic */ Activity f19440b;

    /* renamed from: c */
    private final /* synthetic */ int f19441c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2805aj(Intent intent, Activity activity, int i) {
        this.f19439a = intent;
        this.f19440b = activity;
        this.f19441c = i;
    }

    @Override // com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC2870i
    /* renamed from: a */
    public final void mo18897a() {
        Intent intent = this.f19439a;
        if (intent != null) {
            this.f19440b.startActivityForResult(intent, this.f19441c);
        }
    }
}
