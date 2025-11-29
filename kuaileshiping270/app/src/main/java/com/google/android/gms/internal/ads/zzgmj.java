package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzgmj {
    public final ArrayDeque<zzgjf> zza = new ArrayDeque<>();

    public zzgmj() {
    }

    public static /* bridge */ /* synthetic */ zzgjf zza(zzgmj zzgmjVar, zzgjf zzgjfVar, zzgjf zzgjfVar2) {
        zzgmjVar.zzb(zzgjfVar);
        zzgmjVar.zzb(zzgjfVar2);
        zzgjf pop = zzgmjVar.zza.pop();
        while (!zzgmjVar.zza.isEmpty()) {
            pop = new zzgmn(zzgmjVar.zza.pop(), pop);
        }
        return pop;
    }

    private final void zzb(zzgjf zzgjfVar) {
        zzgjf zzgjfVar2;
        zzgjf zzgjfVar3;
        if (zzgjfVar.zzh()) {
            int zzc = zzc(zzgjfVar.zzd());
            int zzc2 = zzgmn.zzc(zzc + 1);
            if (this.zza.isEmpty() || this.zza.peek().zzd() >= zzc2) {
                this.zza.push(zzgjfVar);
                return;
            }
            int zzc3 = zzgmn.zzc(zzc);
            zzgjf pop = this.zza.pop();
            while (!this.zza.isEmpty() && this.zza.peek().zzd() < zzc3) {
                pop = new zzgmn(this.zza.pop(), pop);
            }
            zzgmn zzgmnVar = new zzgmn(pop, zzgjfVar);
            while (!this.zza.isEmpty()) {
                if (this.zza.peek().zzd() >= zzgmn.zzc(zzc(zzgmnVar.zzd()) + 1)) {
                    break;
                }
                zzgmnVar = new zzgmn(this.zza.pop(), zzgmnVar);
            }
            this.zza.push(zzgmnVar);
        } else if (zzgjfVar instanceof zzgmn) {
            zzgmn zzgmnVar2 = (zzgmn) zzgjfVar;
            zzgjfVar2 = zzgmnVar2.zzd;
            zzb(zzgjfVar2);
            zzgjfVar3 = zzgmnVar2.zze;
            zzb(zzgjfVar3);
        } else {
            String valueOf = String.valueOf(zzgjfVar.getClass());
            String.valueOf(valueOf).length();
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(valueOf)));
        }
    }

    public static final int zzc(int i) {
        int binarySearch = Arrays.binarySearch(zzgmn.zza, i);
        return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
    }

    public /* synthetic */ zzgmj(zzgmi zzgmiVar) {
    }
}
