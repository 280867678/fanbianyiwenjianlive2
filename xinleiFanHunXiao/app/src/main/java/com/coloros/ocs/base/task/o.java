package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes6.dex */
final class o implements Continuation<Void, Task<List<Task<?>>>> {
    private Collection a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Collection collection) {
        this.a = collection;
    }

    @Override // com.coloros.ocs.base.task.Continuation
    public final /* synthetic */ Task<List<Task<?>>> then(@NonNull Task<Void> task) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a);
        return Tasks.forResult(arrayList);
    }
}
