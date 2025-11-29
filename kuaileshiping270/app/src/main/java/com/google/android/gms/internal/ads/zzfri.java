package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class zzfri implements Iterator {
    public final Iterator zza;
    public final Collection zzb;
    public final /* synthetic */ zzfrj zzc;

    public zzfri(zzfrj zzfrjVar) {
        Iterator it;
        this.zzc = zzfrjVar;
        this.zzb = this.zzc.zzb;
        Collection collection = zzfrjVar.zzb;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.zza = it;
    }

    public zzfri(zzfrj zzfrjVar, Iterator it) {
        this.zzc = zzfrjVar;
        this.zzb = this.zzc.zzb;
        this.zza = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        zza();
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i;
        this.zza.remove();
        zzfrm zzfrmVar = this.zzc.zze;
        i = zzfrmVar.zzb;
        zzfrmVar.zzb = i - 1;
        this.zzc.zzc();
    }

    public final void zza() {
        this.zzc.zzb();
        if (this.zzc.zzb != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }
}
