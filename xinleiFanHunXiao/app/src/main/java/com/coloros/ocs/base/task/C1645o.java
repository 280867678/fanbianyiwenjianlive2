package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.coloros.ocs.base.task.o */
/* loaded from: classes6.dex */
final class C1645o implements Continuation<Void, Task<List<Task<?>>>> {

    /* renamed from: a */
    private Collection f1051a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1645o(Collection collection) {
        this.f1051a = collection;
    }

    @Override // com.coloros.ocs.base.task.Continuation
    public final /* synthetic */ Task<List<Task<?>>> then(@NonNull Task<Void> task) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f1051a);
        return Tasks.forResult(arrayList);
    }
}
