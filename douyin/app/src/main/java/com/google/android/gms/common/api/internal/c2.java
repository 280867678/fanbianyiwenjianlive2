package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.l;
import com.google.android.gms.common.api.internal.q;

/* loaded from: classes.dex */
final class c2 extends y<A, L> {

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ q.a f5795b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(q.a aVar, l.a aVar2) {
        super(aVar2);
        this.f5795b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Incorrect types in method signature: (TA;Lcom/google/android/gms/tasks/l<Ljava/lang/Boolean;>;)V */
    @Override // com.google.android.gms.common.api.internal.y
    public final void a(a.b bVar, com.google.android.gms.tasks.l lVar) throws RemoteException {
        r rVar;
        rVar = this.f5795b.f5872b;
        rVar.a(bVar, lVar);
    }
}
