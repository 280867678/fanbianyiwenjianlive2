package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.common.api.internal.C3076q;
import com.google.android.gms.tasks.C4190l;

/* renamed from: com.google.android.gms.common.api.internal.cc */
/* loaded from: classes.dex */
final class C3008cc extends AbstractC3086y<A, L> {

    /* renamed from: a */
    private final /* synthetic */ C3076q.C3077a f21077a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3008cc(C3076q.C3077a aVar, C3068l.C3069a aVar2) {
        super(aVar2);
        this.f21077a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<Ljava/lang/Boolean;>;)V */
    @Override // com.google.android.gms.common.api.internal.AbstractC3086y
    /* renamed from: a */
    public final void mo21944a(C2917a.AbstractC2919b bVar, C4190l lVar) throws RemoteException {
        AbstractC3078r rVar;
        rVar = this.f21077a.f21263b;
        rVar.mo21961a(bVar, lVar);
    }
}
