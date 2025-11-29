package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC2700i;
import com.google.android.gms.common.api.internal.C2669d;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.t */
/* loaded from: classes.dex */
public class BinderC2717t extends AbstractC2700i.AbstractBinderC2701a {
    @KeepForSdk

    /* renamed from: a */
    private final C2669d.AbstractC2671b<Status> f19241a;

    @KeepForSdk
    public BinderC2717t(C2669d.AbstractC2671b<Status> bVar) {
        this.f19241a = bVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2700i
    @KeepForSdk
    /* renamed from: a */
    public void mo19374a(Status status) {
        this.f19241a.mo19591a((C2669d.AbstractC2671b<Status>) status);
    }
}
