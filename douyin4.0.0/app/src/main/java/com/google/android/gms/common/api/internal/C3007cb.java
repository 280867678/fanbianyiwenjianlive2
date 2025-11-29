package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.C3076q;
import com.google.android.gms.tasks.C4190l;

/* renamed from: com.google.android.gms.common.api.internal.cb */
/* loaded from: classes.dex */
final class C3007cb extends AbstractC3075p<A, L> {

    /* renamed from: a */
    private final /* synthetic */ C3076q.C3077a f21076a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3007cb(C3076q.C3077a aVar, C3068l lVar, Feature[] featureArr, boolean z) {
        super(lVar, featureArr, z);
        this.f21076a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<Ljava/lang/Void;>;)V */
    @Override // com.google.android.gms.common.api.internal.AbstractC3075p
    /* renamed from: a */
    public final void mo21977a(C2917a.AbstractC2919b bVar, C4190l lVar) throws RemoteException {
        AbstractC3078r rVar;
        rVar = this.f21076a.f21262a;
        rVar.mo21961a(bVar, lVar);
    }
}
