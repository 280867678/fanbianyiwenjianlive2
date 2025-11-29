package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.tasks.ak */
/* loaded from: classes.dex */
final class C4178ak implements AbstractC4181c<Void, List<TResult>> {

    /* renamed from: a */
    private final /* synthetic */ Collection f23658a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4178ak(Collection collection) {
        this.f23658a = collection;
    }

    @Override // com.google.android.gms.tasks.AbstractC4181c
    /* renamed from: a */
    public final /* synthetic */ Object mo16506a(@NonNull AbstractC4189k<Void> kVar) throws Exception {
        if (this.f23658a.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC4189k kVar2 : this.f23658a) {
            arrayList.add(kVar2.mo18154d());
        }
        return arrayList;
    }
}
