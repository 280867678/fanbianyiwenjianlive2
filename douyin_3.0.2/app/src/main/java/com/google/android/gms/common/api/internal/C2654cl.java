package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.internal.AbstractC2720w;
import com.google.android.gms.tasks.C3827l;

/* renamed from: com.google.android.gms.common.api.internal.cl */
/* loaded from: classes.dex */
final class C2654cl extends AbstractC2720w<A, ResultT> {

    /* renamed from: a */
    private final /* synthetic */ AbstractC2720w.C2721a f19066a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2654cl(AbstractC2720w.C2721a aVar, Feature[] featureArr, boolean z) {
        super(featureArr, z);
        this.f19066a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<TResultT;>;)V */
    @Override // com.google.android.gms.common.api.internal.AbstractC2720w
    /* renamed from: a */
    public final void mo19372a(C2554a.AbstractC2556b bVar, C3827l lVar) throws RemoteException {
        AbstractC2715r rVar;
        rVar = this.f19066a.f19244a;
        rVar.mo19376a(bVar, lVar);
    }
}
