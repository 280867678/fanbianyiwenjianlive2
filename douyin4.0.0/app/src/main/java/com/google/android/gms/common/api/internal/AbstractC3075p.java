package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2917a.AbstractC2919b;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.tasks.C4190l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.p */
/* loaded from: classes.dex */
public abstract class AbstractC3075p<A extends C2917a.AbstractC2919b, L> {

    /* renamed from: a */
    private final C3068l<L> f21257a;

    /* renamed from: b */
    private final Feature[] f21258b;

    /* renamed from: c */
    private final boolean f21259c;

    @KeepForSdk
    protected AbstractC3075p(C3068l<L> lVar) {
        this.f21257a = lVar;
        this.f21258b = null;
        this.f21259c = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public abstract void mo21977a(A a, C4190l<Void> lVar) throws RemoteException;

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC3075p(C3068l<L> lVar, Feature[] featureArr, boolean z) {
        this.f21257a = lVar;
        this.f21258b = featureArr;
        this.f21259c = z;
    }

    @KeepForSdk
    /* renamed from: a */
    public C3068l.C3069a<L> m21978a() {
        return this.f21257a.m21985c();
    }

    @KeepForSdk
    /* renamed from: b */
    public void m21976b() {
        this.f21257a.m21987b();
    }

    @Nullable
    @KeepForSdk
    /* renamed from: c */
    public Feature[] m21975c() {
        return this.f21258b;
    }

    /* renamed from: d */
    public final boolean m21974d() {
        return this.f21259c;
    }
}
