package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zzw implements Continuation<Void, List<TResult>> {

    /* renamed from: a */
    public final /* synthetic */ Collection f22110a;

    @Override // com.google.android.gms.tasks.Continuation
    /* renamed from: a */
    public final /* synthetic */ Object mo16221a(@NonNull Task<Void> task) throws Exception {
        if (this.f22110a.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Task task2 : this.f22110a) {
            arrayList.add(task2.mo21843b());
        }
        return arrayList;
    }
}
