package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzaj extends zzbr {
    private static final String ID = zzbg.CONTAINER_VERSION.toString();
    private final String zzffg;

    public zzaj(String str) {
        super(ID, new String[0]);
        this.zzffg = str;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        String str = this.zzffg;
        return str == null ? zzgk.zzbgs() : zzgk.zzam(str);
    }
}
