package com.google.android.gms.common.api.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.internal.C2532b;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.AbstractC2737q;
import com.google.android.gms.common.api.Status;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bb */
/* loaded from: classes.dex */
public final class C2616bb implements AbstractC2737q<Status> {

    /* renamed from: a */
    private final /* synthetic */ C2719v f19003a;

    /* renamed from: b */
    private final /* synthetic */ boolean f19004b;

    /* renamed from: c */
    private final /* synthetic */ AbstractC2581i f19005c;

    /* renamed from: d */
    private final /* synthetic */ C2610aw f19006d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2616bb(C2610aw awVar, C2719v vVar, boolean z, AbstractC2581i iVar) {
        this.f19006d = awVar;
        this.f19003a = vVar;
        this.f19004b = z;
        this.f19005c = iVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2737q
    /* renamed from: b */
    public final /* synthetic */ void mo19320b(@NonNull Status status) {
        Context context;
        Status status2 = status;
        context = this.f19006d.f18984n;
        C2532b.m19932a(context).m19923d();
        if (status2.m19865d() && this.f19006d.mo19677j()) {
            this.f19006d.mo19679h();
        }
        this.f19003a.m19768b((C2719v) status2);
        if (this.f19004b) {
            this.f19005c.mo19680g();
        }
    }
}
