package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzfwa<V, C> extends zzfvp<V, C> {
    @CheckForNull
    public List<zzfvz<V>> zza;

    public zzfwa(zzfsn<? extends zzfxa<? extends V>> zzfsnVar, boolean z) {
        super(zzfsnVar, true, true);
        List<zzfvz<V>> list;
        if (zzfsnVar.isEmpty()) {
            list = Collections.emptyList();
        } else {
            list = zzftk.zza(zzfsnVar.size());
        }
        for (int i = 0; i < zzfsnVar.size(); i++) {
            list.add(null);
        }
        this.zza = list;
    }

    @Override // com.google.android.gms.internal.ads.zzfvp
    public final void zzA(int i) {
        super.zzA(i);
        this.zza = null;
    }

    public abstract C zzI(List<zzfvz<V>> list);

    @Override // com.google.android.gms.internal.ads.zzfvp
    public final void zzb(int i, V v) {
        List<zzfvz<V>> list = this.zza;
        if (list != null) {
            list.set(i, new zzfvz<>(v));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzfvp
    public final void zzw() {
        List<zzfvz<V>> list = this.zza;
        if (list != null) {
            zzs(zzI(list));
        }
    }
}
