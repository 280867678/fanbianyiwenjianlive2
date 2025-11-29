package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

final class p<TResult> implements Continuation<Void, List<TResult>> {
    private Collection<? extends Task<?>> a;

    public p(Collection<? extends Task<?>> collection) {
        this.a = collection;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.coloros.ocs.base.task.Task] */
    @Override // com.coloros.ocs.base.task.Continuation
    public final /* synthetic */ Object then(@NonNull Task<Void> task) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Task<?>> it2 = this.a.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Task) it2.next()).getResult());
        }
        return arrayList;
    }
}
