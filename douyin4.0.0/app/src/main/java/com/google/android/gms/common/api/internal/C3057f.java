package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC3096m;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.f */
/* loaded from: classes.dex */
public class C3057f implements AbstractC3096m, AbstractC3099p {
    @KeepForSdk

    /* renamed from: a */
    protected final Status f21202a;
    @KeepForSdk

    /* renamed from: b */
    protected final DataHolder f21203b;

    @KeepForSdk
    protected C3057f(DataHolder dataHolder) {
        this(dataHolder, new Status(dataHolder.m21849b()));
    }

    @KeepForSdk
    protected C3057f(DataHolder dataHolder, Status status) {
        this.f21202a = status;
        this.f21203b = dataHolder;
    }

    @Override // com.google.android.gms.common.api.AbstractC3099p
    @KeepForSdk
    /* renamed from: a */
    public Status mo18209a() {
        return this.f21202a;
    }

    @Override // com.google.android.gms.common.api.AbstractC3096m
    @KeepForSdk
    /* renamed from: f */
    public void mo21829f() {
        DataHolder dataHolder = this.f21203b;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
