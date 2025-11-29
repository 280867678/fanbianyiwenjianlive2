package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.coloros.ocs.base.task.p */
/* loaded from: classes7.dex */
final class C1645p<TResult> implements Continuation<Void, List<TResult>> {

    /* renamed from: a */
    private Collection<? extends Task<?>> f1052a;

    public C1645p(Collection<? extends Task<?>> collection) {
        this.f1052a = collection;
    }

    @Override // com.coloros.ocs.base.task.Continuation
    public final /* synthetic */ Object then(@NonNull Task<Void> task) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Task<?>> it2 = this.f1052a.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Task) it2.next()).getResult());
        }
        return arrayList;
    }
}
