package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2554a.AbstractC2556b;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.tasks.C3827l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.p */
/* loaded from: classes.dex */
public abstract class AbstractC2712p<A extends C2554a.AbstractC2556b, L> {

    /* renamed from: a */
    private final C2705l<L> f19231a;

    /* renamed from: b */
    private final Feature[] f19232b;

    /* renamed from: c */
    private final boolean f19233c;

    @KeepForSdk
    protected AbstractC2712p(C2705l<L> lVar) {
        this.f19231a = lVar;
        this.f19232b = null;
        this.f19233c = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public abstract void mo19392a(A a, C3827l<Void> lVar) throws RemoteException;

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC2712p(C2705l<L> lVar, Feature[] featureArr, boolean z) {
        this.f19231a = lVar;
        this.f19232b = featureArr;
        this.f19233c = z;
    }

    @KeepForSdk
    /* renamed from: a */
    public C2705l.C2706a<L> m19393a() {
        return this.f19231a.m19400c();
    }

    @KeepForSdk
    /* renamed from: b */
    public void m19391b() {
        this.f19231a.m19402b();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: c */
    public Feature[] m19390c() {
        return this.f19232b;
    }

    /* renamed from: d */
    public final boolean m19389d() {
        return this.f19233c;
    }
}
