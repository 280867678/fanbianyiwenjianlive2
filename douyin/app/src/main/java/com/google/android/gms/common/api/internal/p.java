package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.internal.l;
import com.google.android.gms.tasks.l;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class p<A extends a.b, L> {

    /* renamed from: a  reason: collision with root package name */
    private final l<L> f5864a;

    /* renamed from: b  reason: collision with root package name */
    private final Feature[] f5865b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f5866c;

    @KeepForSdk
    protected p(l<L> lVar) {
        this.f5864a = lVar;
        this.f5865b = null;
        this.f5866c = false;
    }

    @KeepForSdk
    public void a() {
        this.f5864a.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public abstract void a(A a2, l<Void> lVar) throws RemoteException;

    @KeepForSdk
    public l.a<L> b() {
        return this.f5864a.b();
    }

    @Nullable
    @KeepForSdk
    public Feature[] c() {
        return this.f5865b;
    }

    public final boolean d() {
        return this.f5866c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public p(l<L> lVar, Feature[] featureArr, boolean z) {
        this.f5864a = lVar;
        this.f5865b = featureArr;
        this.f5866c = z;
    }
}
