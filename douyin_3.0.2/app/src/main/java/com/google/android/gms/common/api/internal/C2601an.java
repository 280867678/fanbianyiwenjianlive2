package com.google.android.gms.common.api.internal;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.internal.C2878o;
import com.google.android.gms.signin.AbstractC3788e;
import java.util.ArrayList;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.an */
/* loaded from: classes.dex */
public final class C2601an extends AbstractRunnableC2608au {

    /* renamed from: a */
    final /* synthetic */ C2598ak f18959a;

    /* renamed from: b */
    private final Map<C2554a.AbstractC2566f, C2600am> f18960b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2601an(C2598ak akVar, Map<C2554a.AbstractC2566f, C2600am> map) {
        super(akVar, null);
        this.f18959a = akVar;
        this.f18960b = map;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractRunnableC2608au
    @GuardedBy("mLock")
    @WorkerThread
    /* renamed from: a */
    public final void mo19708a() {
        C2772e eVar;
        boolean z;
        Context context;
        C2620bf bfVar;
        AbstractC3788e eVar2;
        AbstractC3788e eVar3;
        C2620bf bfVar2;
        Context context2;
        Context context3;
        boolean z2;
        eVar = this.f18959a.f18937d;
        C2878o oVar = new C2878o(eVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C2554a.AbstractC2566f fVar : this.f18960b.keySet()) {
            if (fVar.m19844f()) {
                z2 = this.f18960b.get(fVar).f18958c;
                if (!z2) {
                    arrayList.add(fVar);
                }
            }
            arrayList2.add(fVar);
        }
        int i = -1;
        int i2 = 0;
        if (arrayList.isEmpty()) {
            ArrayList arrayList3 = arrayList2;
            int size = arrayList3.size();
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                context3 = this.f18959a.f18936c;
                i = oVar.m18838a(context3, (C2554a.AbstractC2566f) obj);
                if (i == 0) {
                    break;
                }
            }
        } else {
            ArrayList arrayList4 = arrayList;
            int size2 = arrayList4.size();
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                context2 = this.f18959a.f18936c;
                i = oVar.m18838a(context2, (C2554a.AbstractC2566f) obj2);
                if (i != 0) {
                    break;
                }
            }
        }
        if (i != 0) {
            ConnectionResult connectionResult = new ConnectionResult(i, null);
            bfVar2 = this.f18959a.f18934a;
            bfVar2.m19657a(new C2602ao(this, this.f18959a, connectionResult));
            return;
        }
        z = this.f18959a.f18946m;
        if (z) {
            eVar2 = this.f18959a.f18944k;
            if (eVar2 != null) {
                eVar3 = this.f18959a.f18944k;
                eVar3.mo15643D();
            }
        }
        for (C2554a.AbstractC2566f fVar2 : this.f18960b.keySet()) {
            C2600am amVar = this.f18960b.get(fVar2);
            if (fVar2.m19844f()) {
                context = this.f18959a.f18936c;
                if (oVar.m18838a(context, fVar2) != 0) {
                    bfVar = this.f18959a.f18934a;
                    bfVar.m19657a(new C2603ap(this, this.f18959a, amVar));
                }
            }
            fVar2.m19851a(amVar);
        }
    }
}
