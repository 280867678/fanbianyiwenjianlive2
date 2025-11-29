package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class zzfsl<E> extends zzfsm<E> {
    public Object[] zza;
    public int zzb = 0;
    public boolean zzc;

    public zzfsl(int i) {
        this.zza = new Object[i];
    }

    private final void zze(int i) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (length < i) {
            this.zza = Arrays.copyOf(objArr, zzfsm.zzd(length, i));
            this.zzc = false;
        } else if (this.zzc) {
            this.zza = (Object[]) objArr.clone();
            this.zzc = false;
        }
    }

    public final zzfsl<E> zza(E e) {
        if (e != null) {
            zze(this.zzb + 1);
            Object[] objArr = this.zza;
            int i = this.zzb;
            this.zzb = i + 1;
            objArr[i] = e;
            return this;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfsm
    public /* bridge */ /* synthetic */ zzfsm zzb(Object obj) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzfsm<E> zzc(Iterable<? extends E> iterable) {
        zze(this.zzb + iterable.size());
        if (!(iterable instanceof zzfsn)) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                zzb(it.next());
            }
            return this;
        }
        this.zzb = ((zzfsn) iterable).zza(this.zza, this.zzb);
        return this;
    }
}
