package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbs;
import java.util.Map;

abstract class zzgi extends zzbr {
    public zzgi(String str, String... strArr) {
        super(str, strArr);
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public boolean zzbdp() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public zzbs zzv(Map<String, zzbs> map) {
        zzx(map);
        return zzgk.zzbgs();
    }

    public abstract void zzx(Map<String, zzbs> map);
}
