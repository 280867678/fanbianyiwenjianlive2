package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzdbc {
    public final List<? extends zzfxa<? extends zzdav>> zza;

    public zzdbc(zzdav zzdavVar) {
        this.zza = Collections.singletonList(zzfwq.zzi(zzdavVar));
    }

    public zzdbc(List<? extends zzfxa<? extends zzdav>> list) {
        this.zza = list;
    }

    public static zzeht<zzdbc> zza(@NonNull zzeht<? extends zzdav> zzehtVar) {
        return new zzehu(zzehtVar, zzdba.zza);
    }
}
