package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.AbstractC2704k;

/* renamed from: com.google.android.gms.common.internal.al */
/* loaded from: classes.dex */
final class C2807al extends AbstractDialogInterface$OnClickListenerC2870i {

    /* renamed from: a */
    private final /* synthetic */ Intent f19445a;

    /* renamed from: b */
    private final /* synthetic */ AbstractC2704k f19446b;

    /* renamed from: c */
    private final /* synthetic */ int f19447c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2807al(Intent intent, AbstractC2704k kVar, int i) {
        this.f19445a = intent;
        this.f19446b = kVar;
        this.f19447c = i;
    }

    @Override // com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC2870i
    /* renamed from: a */
    public final void mo18897a() {
        Intent intent = this.f19445a;
        if (intent != null) {
            this.f19446b.startActivityForResult(intent, this.f19447c);
        }
    }
}
