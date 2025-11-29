package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.common.api.internal.C2713q;
import com.google.android.gms.tasks.C3827l;

/* renamed from: com.google.android.gms.common.api.internal.cc */
/* loaded from: classes.dex */
final class C2645cc extends AbstractC2723y<A, L> {

    /* renamed from: a */
    private final /* synthetic */ C2713q.C2714a f19051a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2645cc(C2713q.C2714a aVar, C2705l.C2706a aVar2) {
        super(aVar2);
        this.f19051a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<Ljava/lang/Boolean;>;)V */
    @Override // com.google.android.gms.common.api.internal.AbstractC2723y
    /* renamed from: a */
    public final void mo19359a(C2554a.AbstractC2556b bVar, C3827l lVar) throws RemoteException {
        AbstractC2715r rVar;
        rVar = this.f19051a.f19237b;
        rVar.mo19376a(bVar, lVar);
    }
}
