package com.google.android.gms.common.api.internal;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.internal.C3241o;
import com.google.android.gms.signin.AbstractC4151e;
import java.util.ArrayList;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.an */
/* loaded from: classes.dex */
public final class C2964an extends AbstractRunnableC2971au {

    /* renamed from: a */
    final /* synthetic */ C2961ak f20985a;

    /* renamed from: b */
    private final Map<C2917a.AbstractC2929f, C2963am> f20986b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2964an(C2961ak akVar, Map<C2917a.AbstractC2929f, C2963am> map) {
        super(akVar, null);
        this.f20985a = akVar;
        this.f20986b = map;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractRunnableC2971au
    @GuardedBy("mLock")
    @WorkerThread
    /* renamed from: a */
    public final void mo22293a() {
        C3135e eVar;
        boolean z;
        Context context;
        C2983bf bfVar;
        AbstractC4151e eVar2;
        AbstractC4151e eVar3;
        C2983bf bfVar2;
        Context context2;
        Context context3;
        boolean z2;
        eVar = this.f20985a.f20963d;
        C3241o oVar = new C3241o(eVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C2917a.AbstractC2929f fVar : this.f20986b.keySet()) {
            if (fVar.m22429f()) {
                z2 = this.f20986b.get(fVar).f20984c;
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
                context3 = this.f20985a.f20962c;
                i = oVar.m21423a(context3, (C2917a.AbstractC2929f) obj);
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
                context2 = this.f20985a.f20962c;
                i = oVar.m21423a(context2, (C2917a.AbstractC2929f) obj2);
                if (i != 0) {
                    break;
                }
            }
        }
        if (i != 0) {
            ConnectionResult connectionResult = new ConnectionResult(i, null);
            bfVar2 = this.f20985a.f20960a;
            bfVar2.m22242a(new C2965ao(this, this.f20985a, connectionResult));
            return;
        }
        z = this.f20985a.f20972m;
        if (z) {
            eVar2 = this.f20985a.f20970k;
            if (eVar2 != null) {
                eVar3 = this.f20985a.f20970k;
                eVar3.mo18228D();
            }
        }
        for (C2917a.AbstractC2929f fVar2 : this.f20986b.keySet()) {
            C2963am amVar = this.f20986b.get(fVar2);
            if (fVar2.m22429f()) {
                context = this.f20985a.f20962c;
                if (oVar.m21423a(context, fVar2) != 0) {
                    bfVar = this.f20985a.f20960a;
                    bfVar.m22242a(new C2966ap(this, this.f20985a, amVar));
                }
            }
            fVar2.m22436a(amVar);
        }
    }
}
