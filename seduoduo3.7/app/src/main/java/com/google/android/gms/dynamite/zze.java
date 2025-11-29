package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* loaded from: classes.dex */
public final class zze implements DynamiteModule.VersionPolicy {
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    /* renamed from: a */
    public final DynamiteModule.VersionPolicy.zzb mo24652a(Context context, String str, DynamiteModule.VersionPolicy.zza zzaVar) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.zzb zzbVar = new DynamiteModule.VersionPolicy.zzb();
        zzbVar.f20155a = zzaVar.mo24654a(context, str);
        if (zzbVar.f20155a != 0) {
            zzbVar.f20156b = zzaVar.mo24653a(context, str, false);
        } else {
            zzbVar.f20156b = zzaVar.mo24653a(context, str, true);
        }
        if (zzbVar.f20155a == 0 && zzbVar.f20156b == 0) {
            zzbVar.f20157c = 0;
        } else if (zzbVar.f20155a >= zzbVar.f20156b) {
            zzbVar.f20157c = -1;
        } else {
            zzbVar.f20157c = 1;
        }
        return zzbVar;
    }
}
