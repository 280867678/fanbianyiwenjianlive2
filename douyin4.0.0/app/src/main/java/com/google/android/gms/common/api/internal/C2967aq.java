package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC3242p;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.aq */
/* loaded from: classes.dex */
public final class C2967aq extends AbstractRunnableC2971au {

    /* renamed from: a */
    private final ArrayList<C2917a.AbstractC2929f> f20990a;

    /* renamed from: b */
    private final /* synthetic */ C2961ak f20991b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2967aq(C2961ak akVar, ArrayList<C2917a.AbstractC2929f> arrayList) {
        super(akVar, null);
        this.f20991b = akVar;
        this.f20990a = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractRunnableC2971au
    @WorkerThread
    /* renamed from: a */
    public final void mo22293a() {
        C2983bf bfVar;
        Set<Scope> i;
        AbstractC3242p pVar;
        C2983bf bfVar2;
        bfVar = this.f20991b.f20960a;
        C2973aw awVar = bfVar.f21038f;
        i = this.f20991b.m22299i();
        awVar.f21002f = i;
        ArrayList<C2917a.AbstractC2929f> arrayList = this.f20990a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            C2917a.AbstractC2929f fVar = arrayList.get(i2);
            i2++;
            pVar = this.f20991b.f20974o;
            bfVar2 = this.f20991b.f20960a;
            fVar.m22434a(pVar, bfVar2.f21038f.f21002f);
        }
    }
}
