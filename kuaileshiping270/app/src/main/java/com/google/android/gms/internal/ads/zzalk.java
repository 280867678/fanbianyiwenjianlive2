package com.google.android.gms.internal.ads;

import java.io.File;
import java.security.GeneralSecurityException;

/* loaded from: classes6.dex */
public final class zzalk implements zzfoc {
    public final /* synthetic */ zzfmc zza;

    public zzalk(zzalm zzalmVar, zzfmc zzfmcVar) {
        this.zza = zzfmcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfoc
    public final boolean zza(File file) {
        try {
            return this.zza.zza(file);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
