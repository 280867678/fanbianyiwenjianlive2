package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzenq {
    public final ConcurrentHashMap<String, zzbzo> zza = new ConcurrentHashMap<>();
    public final zzdww zzb;

    public zzenq(zzdww zzdwwVar) {
        this.zzb = zzdwwVar;
    }

    @CheckForNull
    public final zzbzo zza(String str) {
        if (this.zza.containsKey(str)) {
            return this.zza.get(str);
        }
        return null;
    }

    public final void zzb(String str) {
        try {
            this.zza.put(str, this.zzb.zza(str));
        } catch (RemoteException e) {
            zzciz.zzh("Couldn't create RTB adapter : ", e);
        }
    }
}
