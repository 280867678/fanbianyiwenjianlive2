package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l0 implements c<Void, k<List<k<?>>>> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Collection f6730a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0(Collection collection) {
        this.f6730a = collection;
    }

    @Override // com.google.android.gms.tasks.c
    public final /* synthetic */ k<List<k<?>>> a(@NonNull k<Void> kVar) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f6730a);
        return n.a(arrayList);
    }
}
