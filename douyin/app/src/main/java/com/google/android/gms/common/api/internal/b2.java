package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.q;
import com.google.android.gms.tasks.l;

/* loaded from: classes.dex */
final class b2 extends p<A, L> {

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ q.a f5787d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(q.a aVar, l lVar, Feature[] featureArr, boolean z) {
        super(lVar, featureArr, z);
        this.f5787d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<Ljava/lang/Void;>;)V */
    @Override // com.google.android.gms.common.api.internal.p
    public final void a(a.b bVar, l lVar) throws RemoteException {
        r rVar;
        rVar = this.f5787d.f5871a;
        rVar.a(bVar, lVar);
    }
}
