package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzdl extends zzbr {
    private static final String ID = zzbg.LOWERCASE_STRING.toString();
    private static final String zzkfo = zzbh.ARG0.toString();

    public zzdl() {
        super(ID, zzkfo);
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        return zzgk.zzam(zzgk.zzb(map.get(zzkfo)).toLowerCase());
    }
}
