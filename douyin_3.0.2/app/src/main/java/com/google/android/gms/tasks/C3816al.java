package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.tasks.al */
/* loaded from: classes.dex */
public final class C3816al implements AbstractC3818c<Void, AbstractC3826k<List<AbstractC3826k<?>>>> {

    /* renamed from: a */
    private final /* synthetic */ Collection f21633a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3816al(Collection collection) {
        this.f21633a = collection;
    }

    @Override // com.google.android.gms.tasks.AbstractC3818c
    /* renamed from: a */
    public final /* synthetic */ AbstractC3826k<List<AbstractC3826k<?>>> mo13921a(@NonNull AbstractC3826k<Void> kVar) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f21633a);
        return C3830n.m15556a(arrayList);
    }
}
