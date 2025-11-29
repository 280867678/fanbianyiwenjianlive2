package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.AbstractC3067k;

/* renamed from: com.google.android.gms.common.internal.al */
/* loaded from: classes.dex */
final class C3170al extends AbstractDialogInterface$OnClickListenerC3233i {

    /* renamed from: a */
    private final /* synthetic */ Intent f21471a;

    /* renamed from: b */
    private final /* synthetic */ AbstractC3067k f21472b;

    /* renamed from: c */
    private final /* synthetic */ int f21473c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3170al(Intent intent, AbstractC3067k kVar, int i) {
        this.f21471a = intent;
        this.f21472b = kVar;
        this.f21473c = i;
    }

    @Override // com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC3233i
    /* renamed from: a */
    public final void mo21482a() {
        Intent intent = this.f21471a;
        if (intent != null) {
            this.f21472b.startActivityForResult(intent, this.f21473c);
        }
    }
}
