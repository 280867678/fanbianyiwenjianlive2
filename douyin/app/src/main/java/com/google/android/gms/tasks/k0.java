package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class k0 implements c<Void, List<TResult>> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Collection f6728a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k0(Collection collection) {
        this.f6728a = collection;
    }

    @Override // com.google.android.gms.tasks.c
    public final /* synthetic */ Object a(@NonNull k<Void> kVar) throws Exception {
        if (this.f6728a.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (k kVar2 : this.f6728a) {
            arrayList.add(kVar2.b());
        }
        return arrayList;
    }
}
