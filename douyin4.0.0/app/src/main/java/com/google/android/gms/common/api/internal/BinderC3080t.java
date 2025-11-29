package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC3063i;
import com.google.android.gms.common.api.internal.C3032d;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.t */
/* loaded from: classes.dex */
public class BinderC3080t extends AbstractC3063i.AbstractBinderC3064a {
    @KeepForSdk

    /* renamed from: a */
    private final C3032d.AbstractC3034b<Status> f21267a;

    @KeepForSdk
    public BinderC3080t(C3032d.AbstractC3034b<Status> bVar) {
        this.f21267a = bVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3063i
    @KeepForSdk
    /* renamed from: a */
    public void mo21959a(Status status) {
        this.f21267a.mo22176a((C3032d.AbstractC3034b<Status>) status);
    }
}
