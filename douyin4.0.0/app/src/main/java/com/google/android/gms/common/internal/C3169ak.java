package com.google.android.gms.common.internal;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* renamed from: com.google.android.gms.common.internal.ak */
/* loaded from: classes.dex */
final class C3169ak extends AbstractDialogInterface$OnClickListenerC3233i {

    /* renamed from: a */
    private final /* synthetic */ Intent f21468a;

    /* renamed from: b */
    private final /* synthetic */ Fragment f21469b;

    /* renamed from: c */
    private final /* synthetic */ int f21470c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3169ak(Intent intent, Fragment fragment, int i) {
        this.f21468a = intent;
        this.f21469b = fragment;
        this.f21470c = i;
    }

    @Override // com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC3233i
    /* renamed from: a */
    public final void mo21482a() {
        Intent intent = this.f21468a;
        if (intent != null) {
            this.f21469b.startActivityForResult(intent, this.f21470c);
        }
    }
}
