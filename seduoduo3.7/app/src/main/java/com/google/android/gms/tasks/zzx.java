package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class zzx implements Continuation<Void, Task<List<Task<?>>>> {

    /* renamed from: a */
    public final /* synthetic */ Collection f22111a;

    @Override // com.google.android.gms.tasks.Continuation
    /* renamed from: a */
    public final /* synthetic */ Task<List<Task<?>>> mo16221a(@NonNull Task<Void> task) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f22111a);
        return Tasks.m21879a(arrayList);
    }
}
