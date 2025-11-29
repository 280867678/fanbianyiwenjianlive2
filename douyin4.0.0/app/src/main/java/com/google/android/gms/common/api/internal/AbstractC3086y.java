package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2917a.AbstractC2919b;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.tasks.C4190l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.y */
/* loaded from: classes.dex */
public abstract class AbstractC3086y<A extends C2917a.AbstractC2919b, L> {

    /* renamed from: a */
    private final C3068l.C3069a<L> f21273a;

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC3086y(C3068l.C3069a<L> aVar) {
        this.f21273a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public abstract void mo21944a(A a, C4190l<Boolean> lVar) throws RemoteException;

    @KeepForSdk
    /* renamed from: a */
    public C3068l.C3069a<L> m21945a() {
        return this.f21273a;
    }
}
