package com.google.android.gms.common.api.internal;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.o;
import java.util.ArrayList;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class n0 extends u0 {
    private final Map<a.f, m0> p0;
    final /* synthetic */ k0 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(k0 k0Var, Map<a.f, m0> map) {
        super(k0Var, null);
        this.q0 = k0Var;
        this.p0 = map;
    }

    @Override // com.google.android.gms.common.api.internal.u0
    @GuardedBy("mLock")
    @WorkerThread
    public final void a() {
        e eVar;
        boolean z;
        Context context;
        f1 f1Var;
        c.c.a.a.g.e eVar2;
        c.c.a.a.g.e eVar3;
        f1 f1Var2;
        Context context2;
        Context context3;
        boolean z2;
        eVar = this.q0.f5839d;
        o oVar = new o(eVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (a.f fVar : this.p0.keySet()) {
            if (fVar.g()) {
                z2 = this.p0.get(fVar).f5852c;
                if (!z2) {
                    arrayList.add(fVar);
                }
            }
            arrayList2.add(fVar);
        }
        int i = -1;
        int i2 = 0;
        if (arrayList.isEmpty()) {
            int size = arrayList2.size();
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                context3 = this.q0.f5838c;
                i = oVar.a(context3, (a.f) obj);
                if (i == 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                context2 = this.q0.f5838c;
                i = oVar.a(context2, (a.f) obj2);
                if (i != 0) {
                    break;
                }
            }
        }
        if (i != 0) {
            ConnectionResult connectionResult = new ConnectionResult(i, null);
            f1Var2 = this.q0.f5836a;
            f1Var2.a(new o0(this, this.q0, connectionResult));
            return;
        }
        z = this.q0.m;
        if (z) {
            eVar2 = this.q0.k;
            if (eVar2 != null) {
                eVar3 = this.q0.k;
                eVar3.connect();
            }
        }
        for (a.f fVar2 : this.p0.keySet()) {
            m0 m0Var = this.p0.get(fVar2);
            if (fVar2.g()) {
                context = this.q0.f5838c;
                if (oVar.a(context, fVar2) != 0) {
                    f1Var = this.q0.f5836a;
                    f1Var.a(new p0(this, this.q0, m0Var));
                }
            }
            fVar2.a(m0Var);
        }
    }
}
