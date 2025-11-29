package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* loaded from: classes6.dex */
public final class zzfud extends zzfuf<Comparable<?>> implements Serializable {
    public static final zzfud zza = new zzfud();

    @Override // com.google.android.gms.internal.ads.zzfuf, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        if (comparable == null) {
            throw null;
        } else if (comparable2 != null) {
            return comparable.compareTo(comparable2);
        } else {
            throw null;
        }
    }

    public final String toString() {
        return "Ordering.natural()";
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final <S extends Comparable> zzfuf<S> zza() {
        return zzfun.zza;
    }
}
