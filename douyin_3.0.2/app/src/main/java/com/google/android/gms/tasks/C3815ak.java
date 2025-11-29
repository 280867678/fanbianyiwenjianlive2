package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.tasks.ak */
/* loaded from: classes.dex */
final class C3815ak implements AbstractC3818c<Void, List<TResult>> {

    /* renamed from: a */
    private final /* synthetic */ Collection f21632a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3815ak(Collection collection) {
        this.f21632a = collection;
    }

    @Override // com.google.android.gms.tasks.AbstractC3818c
    /* renamed from: a */
    public final /* synthetic */ Object mo13921a(@NonNull AbstractC3826k<Void> kVar) throws Exception {
        if (this.f21632a.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC3826k kVar2 : this.f21632a) {
            arrayList.add(kVar2.mo15569d());
        }
        return arrayList;
    }
}
