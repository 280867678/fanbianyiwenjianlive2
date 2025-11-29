package com.google.android.gms.common.internal;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* renamed from: com.google.android.gms.common.internal.ak */
/* loaded from: classes.dex */
final class C2806ak extends AbstractDialogInterface$OnClickListenerC2870i {

    /* renamed from: a */
    private final /* synthetic */ Intent f19442a;

    /* renamed from: b */
    private final /* synthetic */ Fragment f19443b;

    /* renamed from: c */
    private final /* synthetic */ int f19444c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2806ak(Intent intent, Fragment fragment, int i) {
        this.f19442a = intent;
        this.f19443b = fragment;
        this.f19444c = i;
    }

    @Override // com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC2870i
    /* renamed from: a */
    public final void mo18897a() {
        Intent intent = this.f19442a;
        if (intent != null) {
            this.f19443b.startActivityForResult(intent, this.f19444c);
        }
    }
}
