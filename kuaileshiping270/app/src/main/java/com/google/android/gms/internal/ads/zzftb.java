package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzftb<E> extends zzfsl<E> {
    @CheckForNull
    public Object[] zzd;
    public int zze;

    public zzftb() {
        super(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzfsl, com.google.android.gms.internal.ads.zzfsm
    public final /* bridge */ /* synthetic */ zzfsm zzb(Object obj) {
        zze((zzftb<E>) obj);
        return this;
    }

    public final zzftb<E> zze(E e) {
        if (e != null) {
            if (this.zzd != null) {
                int zzh = zzftc.zzh(this.zzb);
                Object[] objArr = this.zzd;
                int length = objArr.length;
                if (zzh <= length) {
                    objArr.getClass();
                    int i = length - 1;
                    int hashCode = e.hashCode();
                    int zza = zzfsk.zza(hashCode);
                    while (true) {
                        int i2 = zza & i;
                        Object[] objArr2 = this.zzd;
                        Object obj = objArr2[i2];
                        if (obj != null) {
                            if (obj.equals(e)) {
                                break;
                            }
                            zza = i2 + 1;
                        } else {
                            objArr2[i2] = e;
                            this.zze += hashCode;
                            super.zza(e);
                            break;
                        }
                    }
                    return this;
                }
            }
            this.zzd = null;
            super.zza(e);
            return this;
        }
        throw null;
    }

    public final zzftb<E> zzf(Iterable<? extends E> iterable) {
        if (this.zzd != null) {
            for (E e : iterable) {
                zze((zzftb<E>) e);
            }
        } else {
            super.zzc(iterable);
        }
        return this;
    }

    public final zzftc<E> zzg() {
        zzftc<E> zzftcVar;
        boolean zzq;
        int i = this.zzb;
        if (i == 0) {
            return zzfum.zza;
        }
        if (i != 1) {
            if (this.zzd == null || zzftc.zzh(i) != this.zzd.length) {
                zzftcVar = zzftc.zzp(this.zzb, this.zza);
                this.zzb = zzftcVar.size();
            } else {
                zzq = zzftc.zzq(this.zzb, this.zza.length);
                Object[] copyOf = zzq ? Arrays.copyOf(this.zza, this.zzb) : this.zza;
                int i2 = this.zze;
                Object[] objArr = this.zzd;
                zzftcVar = new zzfum<>(copyOf, i2, objArr, objArr.length - 1, this.zzb);
            }
            this.zzc = true;
            this.zzd = null;
            return zzftcVar;
        }
        Object obj = this.zza[0];
        obj.getClass();
        return new zzfur(obj);
    }

    public zzftb(int i) {
        super(i);
        this.zzd = new Object[zzftc.zzh(i)];
    }
}
