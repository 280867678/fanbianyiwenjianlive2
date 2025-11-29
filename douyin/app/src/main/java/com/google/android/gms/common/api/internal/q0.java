package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.p;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class q0 extends u0 {
    private final ArrayList<a.f> p0;
    private final /* synthetic */ k0 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(k0 k0Var, ArrayList<a.f> arrayList) {
        super(k0Var, null);
        this.q0 = k0Var;
        this.p0 = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.u0
    @WorkerThread
    public final void a() {
        f1 f1Var;
        Set<Scope> g;
        p pVar;
        f1 f1Var2;
        f1Var = this.q0.f5836a;
        w0 w0Var = f1Var.p;
        g = this.q0.g();
        w0Var.t = g;
        ArrayList<a.f> arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            a.f fVar = arrayList.get(i);
            i++;
            pVar = this.q0.o;
            f1Var2 = this.q0.f5836a;
            fVar.a(pVar, f1Var2.p.t);
        }
    }
}
