package com.coloros.ocs.base.p129b;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.coloros.ocs.base.b.aa */
/* loaded from: classes2.dex */
final class C4024aa<TResult> implements AbstractC4023a<Void, List<TResult>> {

    /* renamed from: a */
    private Collection<? extends AbstractC4032g<?>> f11737a;

    public C4024aa(Collection<? extends AbstractC4032g<?>> collection) {
        this.f11737a = collection;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4023a
    /* renamed from: a */
    public final /* synthetic */ Object mo57052a(@NonNull AbstractC4032g<Void> gVar) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC4032g<?> gVar2 : this.f11737a) {
            arrayList.add(gVar2.mo57083d());
        }
        return arrayList;
    }
}
