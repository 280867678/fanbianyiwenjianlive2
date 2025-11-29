package androidx.work;

import androidx.annotation.NonNull;
import androidx.work.Data;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class OverwritingInputMerger extends InputMerger {
    @Override // androidx.work.InputMerger
    @NonNull
    /* renamed from: a */
    public Data mo34861a(@NonNull List<Data> list) {
        Data.C1300a aVar = new Data.C1300a();
        HashMap hashMap = new HashMap();
        for (Data dVar : list) {
            hashMap.putAll(dVar.m34911a());
        }
        aVar.m34868a(hashMap);
        return aVar.m34885a();
    }
}
