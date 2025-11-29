package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.tasks.al */
/* loaded from: classes.dex */
public final class C4179al implements AbstractC4181c<Void, AbstractC4189k<List<AbstractC4189k<?>>>> {

    /* renamed from: a */
    private final /* synthetic */ Collection f23659a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4179al(Collection collection) {
        this.f23659a = collection;
    }

    @Override // com.google.android.gms.tasks.AbstractC4181c
    /* renamed from: a */
    public final /* synthetic */ AbstractC4189k<List<AbstractC4189k<?>>> mo16506a(@NonNull AbstractC4189k<Void> kVar) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f23659a);
        return C4193n.m18141a(arrayList);
    }
}
