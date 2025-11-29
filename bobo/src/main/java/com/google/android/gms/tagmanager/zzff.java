package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzdjc;
import com.google.android.gms.internal.zzdjg;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* access modifiers changed from: package-private */
public final class zzff implements zzfh {
    private /* synthetic */ Map zzkix;
    private /* synthetic */ Map zzkiy;
    private /* synthetic */ Map zzkiz;
    private /* synthetic */ Map zzkja;

    zzff(zzfc zzfc, Map map, Map map2, Map map3, Map map4) {
        this.zzkix = map;
        this.zzkiy = map2;
        this.zzkiz = map3;
        this.zzkja = map4;
    }

    @Override // com.google.android.gms.tagmanager.zzfh
    public final void zza(zzdjg zzdjg, Set<zzdjc> set, Set<zzdjc> set2, zzer zzer) {
        List list = (List) this.zzkix.get(zzdjg);
        this.zzkiy.get(zzdjg);
        if (list != null) {
            set.addAll(list);
            zzer.zzbfe();
        }
        List list2 = (List) this.zzkiz.get(zzdjg);
        this.zzkja.get(zzdjg);
        if (list2 != null) {
            set2.addAll(list2);
            zzer.zzbff();
        }
    }
}
