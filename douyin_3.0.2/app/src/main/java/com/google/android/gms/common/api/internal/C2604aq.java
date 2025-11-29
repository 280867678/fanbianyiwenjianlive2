package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC2879p;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.aq */
/* loaded from: classes.dex */
public final class C2604aq extends AbstractRunnableC2608au {

    /* renamed from: a */
    private final ArrayList<C2554a.AbstractC2566f> f18964a;

    /* renamed from: b */
    private final /* synthetic */ C2598ak f18965b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2604aq(C2598ak akVar, ArrayList<C2554a.AbstractC2566f> arrayList) {
        super(akVar, null);
        this.f18965b = akVar;
        this.f18964a = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractRunnableC2608au
    @WorkerThread
    /* renamed from: a */
    public final void mo19708a() {
        C2620bf bfVar;
        Set<Scope> i;
        AbstractC2879p pVar;
        C2620bf bfVar2;
        bfVar = this.f18965b.f18934a;
        C2610aw awVar = bfVar.f19012f;
        i = this.f18965b.m19714i();
        awVar.f18976f = i;
        ArrayList<C2554a.AbstractC2566f> arrayList = this.f18964a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            C2554a.AbstractC2566f fVar = arrayList.get(i2);
            i2++;
            pVar = this.f18965b.f18948o;
            bfVar2 = this.f18965b.f18934a;
            fVar.m19849a(pVar, bfVar2.f19012f.f18976f);
        }
    }
}
