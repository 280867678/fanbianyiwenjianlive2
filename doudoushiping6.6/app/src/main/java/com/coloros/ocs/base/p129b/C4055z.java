package com.coloros.ocs.base.p129b;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.coloros.ocs.base.b.z */
/* loaded from: classes2.dex */
final class C4055z implements AbstractC4023a<Void, AbstractC4032g<List<AbstractC4032g<?>>>> {

    /* renamed from: a */
    private Collection f11791a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4055z(Collection collection) {
        this.f11791a = collection;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4023a
    /* renamed from: a */
    public final /* synthetic */ AbstractC4032g<List<AbstractC4032g<?>>> mo57052a(@NonNull AbstractC4032g<Void> gVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f11791a);
        return C4037k.m57071a(arrayList);
    }
}
