package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzabl extends zzabn {
    public final long zza;
    public final List<zzabm> zzb = new ArrayList();
    public final List<zzabl> zzc = new ArrayList();

    public zzabl(int i, long j) {
        super(i);
        this.zza = j;
    }

    @Override // com.google.android.gms.internal.ads.zzabn
    public final String toString() {
        String zzf = zzabn.zzf(this.zzd);
        String arrays = Arrays.toString(this.zzb.toArray());
        String arrays2 = Arrays.toString(this.zzc.toArray());
        int length = String.valueOf(arrays).length();
        StringBuilder sb = new StringBuilder(zzf.length() + 22 + length + String.valueOf(arrays2).length());
        sb.append(zzf);
        sb.append(" leaves: ");
        sb.append(arrays);
        sb.append(" containers: ");
        sb.append(arrays2);
        return sb.toString();
    }

    @Nullable
    public final zzabl zza(int i) {
        int size = this.zzc.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzabl zzablVar = this.zzc.get(i2);
            if (zzablVar.zzd == i) {
                return zzablVar;
            }
        }
        return null;
    }

    @Nullable
    public final zzabm zzb(int i) {
        int size = this.zzb.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzabm zzabmVar = this.zzb.get(i2);
            if (zzabmVar.zzd == i) {
                return zzabmVar;
            }
        }
        return null;
    }

    public final void zzc(zzabl zzablVar) {
        this.zzc.add(zzablVar);
    }

    public final void zzd(zzabm zzabmVar) {
        this.zzb.add(zzabmVar);
    }
}
