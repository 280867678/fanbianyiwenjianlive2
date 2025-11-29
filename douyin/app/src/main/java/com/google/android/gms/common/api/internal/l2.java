package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.tasks.l;

/* loaded from: classes.dex */
final class l2 extends w<A, ResultT> {

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ w.a f5847c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(w.a aVar, Feature[] featureArr, boolean z) {
        super(featureArr, z);
        this.f5847c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<TResultT;>;)V */
    @Override // com.google.android.gms.common.api.internal.w
    public final void a(a.b bVar, l lVar) throws RemoteException {
        r rVar;
        rVar = this.f5847c.f5897a;
        rVar.a(bVar, lVar);
    }
}
