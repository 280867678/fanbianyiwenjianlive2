package com.google.android.gms.common.api.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.internal.C2895b;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.AbstractC3100q;
import com.google.android.gms.common.api.Status;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bb */
/* loaded from: classes.dex */
public final class C2979bb implements AbstractC3100q<Status> {

    /* renamed from: a */
    private final /* synthetic */ C3082v f21029a;

    /* renamed from: b */
    private final /* synthetic */ boolean f21030b;

    /* renamed from: c */
    private final /* synthetic */ AbstractC2944i f21031c;

    /* renamed from: d */
    private final /* synthetic */ C2973aw f21032d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2979bb(C2973aw awVar, C3082v vVar, boolean z, AbstractC2944i iVar) {
        this.f21032d = awVar;
        this.f21029a = vVar;
        this.f21030b = z;
        this.f21031c = iVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC3100q
    /* renamed from: b */
    public final /* synthetic */ void mo21905b(@NonNull Status status) {
        Context context;
        Status status2 = status;
        context = this.f21032d.f21010n;
        C2895b.m22517a(context).m22508d();
        if (status2.m22450d() && this.f21032d.mo22262j()) {
            this.f21032d.mo22264h();
        }
        this.f21029a.m22353b((C3082v) status2);
        if (this.f21030b) {
            this.f21031c.mo22265g();
        }
    }
}
