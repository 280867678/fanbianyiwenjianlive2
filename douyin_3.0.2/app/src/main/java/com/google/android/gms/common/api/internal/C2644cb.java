package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.internal.C2713q;
import com.google.android.gms.tasks.C3827l;

/* renamed from: com.google.android.gms.common.api.internal.cb */
/* loaded from: classes.dex */
final class C2644cb extends AbstractC2712p<A, L> {

    /* renamed from: a */
    private final /* synthetic */ C2713q.C2714a f19050a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2644cb(C2713q.C2714a aVar, C2705l lVar, Feature[] featureArr, boolean z) {
        super(lVar, featureArr, z);
        this.f19050a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<Ljava/lang/Void;>;)V */
    @Override // com.google.android.gms.common.api.internal.AbstractC2712p
    /* renamed from: a */
    public final void mo19392a(C2554a.AbstractC2556b bVar, C3827l lVar) throws RemoteException {
        AbstractC2715r rVar;
        rVar = this.f19050a.f19236a;
        rVar.mo19376a(bVar, lVar);
    }
}
