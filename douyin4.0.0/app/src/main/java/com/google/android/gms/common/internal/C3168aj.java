package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* renamed from: com.google.android.gms.common.internal.aj */
/* loaded from: classes.dex */
final class C3168aj extends AbstractDialogInterface$OnClickListenerC3233i {

    /* renamed from: a */
    private final /* synthetic */ Intent f21465a;

    /* renamed from: b */
    private final /* synthetic */ Activity f21466b;

    /* renamed from: c */
    private final /* synthetic */ int f21467c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3168aj(Intent intent, Activity activity, int i) {
        this.f21465a = intent;
        this.f21466b = activity;
        this.f21467c = i;
    }

    @Override // com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC3233i
    /* renamed from: a */
    public final void mo21482a() {
        Intent intent = this.f21465a;
        if (intent != null) {
            this.f21466b.startActivityForResult(intent, this.f21467c);
        }
    }
}
