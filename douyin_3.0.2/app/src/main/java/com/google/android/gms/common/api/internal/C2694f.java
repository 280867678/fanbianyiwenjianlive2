package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2733m;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.f */
/* loaded from: classes.dex */
public class C2694f implements AbstractC2733m, AbstractC2736p {
    @KeepForSdk

    /* renamed from: a */
    protected final Status f19176a;
    @KeepForSdk

    /* renamed from: b */
    protected final DataHolder f19177b;

    @KeepForSdk
    protected C2694f(DataHolder dataHolder) {
        this(dataHolder, new Status(dataHolder.m19264b()));
    }

    @KeepForSdk
    protected C2694f(DataHolder dataHolder, Status status) {
        this.f19176a = status;
        this.f19177b = dataHolder;
    }

    @Override // com.google.android.gms.common.api.AbstractC2736p
    @KeepForSdk
    /* renamed from: a */
    public Status mo15624a() {
        return this.f19176a;
    }

    @Override // com.google.android.gms.common.api.AbstractC2733m
    @KeepForSdk
    /* renamed from: f */
    public void mo19244f() {
        DataHolder dataHolder = this.f19177b;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
