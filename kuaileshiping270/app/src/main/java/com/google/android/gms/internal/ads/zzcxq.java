package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzcxq implements zzgpr<JSONObject> {
    public final zzgqe<zzfdn> zza;

    public zzcxq(zzgqe<zzfdn> zzgqeVar) {
        this.zza = zzgqeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        try {
            return new JSONObject(((zzdbl) this.zza).zza().zzA);
        } catch (JSONException unused) {
            return null;
        }
    }
}
