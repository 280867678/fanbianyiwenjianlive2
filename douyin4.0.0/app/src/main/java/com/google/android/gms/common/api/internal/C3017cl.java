package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.AbstractC3083w;
import com.google.android.gms.tasks.C4190l;

/* renamed from: com.google.android.gms.common.api.internal.cl */
/* loaded from: classes.dex */
final class C3017cl extends AbstractC3083w<A, ResultT> {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3083w.C3084a f21092a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3017cl(AbstractC3083w.C3084a aVar, Feature[] featureArr, boolean z) {
        super(featureArr, z);
        this.f21092a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<TResultT;>;)V */
    @Override // com.google.android.gms.common.api.internal.AbstractC3083w
    /* renamed from: a */
    public final void mo21957a(C2917a.AbstractC2919b bVar, C4190l lVar) throws RemoteException {
        AbstractC3078r rVar;
        rVar = this.f21092a.f21270a;
        rVar.mo21961a(bVar, lVar);
    }
}
