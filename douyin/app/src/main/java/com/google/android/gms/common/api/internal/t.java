package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.i;

@KeepForSdk
/* loaded from: classes.dex */
public class t extends i.a {
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    private final d.b<Status> f5887d;

    @KeepForSdk
    public t(d.b<Status> bVar) {
        this.f5887d = bVar;
    }

    @Override // com.google.android.gms.common.api.internal.i
    @KeepForSdk
    public void a(Status status) {
        this.f5887d.a((d.b<Status>) status);
    }
}
