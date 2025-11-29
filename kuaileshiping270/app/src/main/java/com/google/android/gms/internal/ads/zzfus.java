package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class zzfus<F, T> implements Iterator<T> {
    public final Iterator<? extends F> zzb;

    public zzfus(Iterator<? extends F> it) {
        if (it != null) {
            this.zzb = it;
            return;
        }
        throw null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return zza(this.zzb.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zzb.remove();
    }

    public abstract T zza(F f);
}
