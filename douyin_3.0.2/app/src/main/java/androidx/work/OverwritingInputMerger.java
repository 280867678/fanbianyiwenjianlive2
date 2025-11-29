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
    public Data mo30901a(@NonNull List<Data> list) {
        Data.C1116a aVar = new Data.C1116a();
        HashMap hashMap = new HashMap();
        for (Data dVar : list) {
            hashMap.putAll(dVar.m30939a());
        }
        aVar.m30903a(hashMap);
        return aVar.m30918a();
    }
}
