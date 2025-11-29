package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.coloros.ocs.base.task.p */
/* loaded from: classes6.dex */
final class C1646p<TResult> implements Continuation<Void, List<TResult>> {

    /* renamed from: a */
    private Collection<? extends Task<?>> f1052a;

    public C1646p(Collection<? extends Task<?>> collection) {
        this.f1052a = collection;
    }

    @Override // com.coloros.ocs.base.task.Continuation
    public final /* synthetic */ Object then(@NonNull Task<Void> task) {
        ArrayList arrayList = new ArrayList();
        for (Task<?> task2 : this.f1052a) {
            arrayList.add(task2.getResult());
        }
        return arrayList;
    }
}
