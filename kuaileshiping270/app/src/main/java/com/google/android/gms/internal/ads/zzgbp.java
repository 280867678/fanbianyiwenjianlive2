package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* loaded from: classes6.dex */
public final class zzgbp implements zzfys<zzfym, zzfym> {
    public static final Logger zza = Logger.getLogger(zzgbp.class.getName());

    @Override // com.google.android.gms.internal.ads.zzfys
    public final Class<zzfym> zza() {
        return zzfym.class;
    }

    @Override // com.google.android.gms.internal.ads.zzfys
    public final Class<zzfym> zzb() {
        return zzfym.class;
    }

    @Override // com.google.android.gms.internal.ads.zzfys
    public final /* synthetic */ zzfym zzc(zzfyr<zzfym> zzfyrVar) throws GeneralSecurityException {
        return new zzgbo(zzfyrVar, null);
    }
}
