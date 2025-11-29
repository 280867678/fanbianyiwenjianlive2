package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

final class o implements Continuation<Void, Task<List<Task<?>>>> {
    private Collection a;

    o(Collection collection) {
        this.a = collection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.coloros.ocs.base.task.Task] */
    @Override // com.coloros.ocs.base.task.Continuation
    public final /* synthetic */ Task<List<Task<?>>> then(@NonNull Task<Void> task) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a);
        return Tasks.forResult(arrayList);
    }
}
