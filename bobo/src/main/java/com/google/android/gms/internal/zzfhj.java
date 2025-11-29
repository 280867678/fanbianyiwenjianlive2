package com.google.android.gms.internal;

import java.util.Iterator;
import java.util.Map;

final class zzfhj<T> implements zzfhv<T> {
    private final zzfhe zzpiu;
    private final zzfin<?, ?> zzpiv;
    private final boolean zzpiw;
    private final zzffn<?> zzpix;

    private zzfhj(Class<T> cls, zzfin<?, ?> zzfin, zzffn<?> zzffn, zzfhe zzfhe) {
        this.zzpiv = zzfin;
        this.zzpiw = zzffn.zzh(cls);
        this.zzpix = zzffn;
        this.zzpiu = zzfhe;
    }

    static <T> zzfhj<T> zza(Class<T> cls, zzfin<?, ?> zzfin, zzffn<?> zzffn, zzfhe zzfhe) {
        return new zzfhj<>(cls, zzfin, zzffn, zzfhe);
    }

    @Override // com.google.android.gms.internal.zzfhv
    public final void zza(T t, zzfji zzfji) {
        int i;
        Object obj;
        Iterator<Map.Entry<?, Object>> it2 = this.zzpix.zzcn(t).iterator();
        while (it2.hasNext()) {
            Map.Entry<?, Object> next = it2.next();
            zzffs zzffs = (zzffs) next.getKey();
            if (zzffs.zzcxi() != zzfjd.MESSAGE || zzffs.zzcxj() || zzffs.zzcxk()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (next instanceof zzfgi) {
                i = zzffs.zzhq();
                obj = ((zzfgi) next).zzcyk().toByteString();
            } else {
                i = zzffs.zzhq();
                obj = next.getValue();
            }
            zzfji.zzb(i, obj);
        }
        zzfin<?, ?> zzfin = this.zzpiv;
        zzfin.zzb(zzfin.zzcq(t), zzfji);
    }

    @Override // com.google.android.gms.internal.zzfhv
    public final int zzcp(T t) {
        zzfin<?, ?> zzfin = this.zzpiv;
        int zzcr = zzfin.zzcr(zzfin.zzcq(t)) + 0;
        return this.zzpiw ? zzcr + this.zzpix.zzcn(t).zzcxg() : zzcr;
    }
}
