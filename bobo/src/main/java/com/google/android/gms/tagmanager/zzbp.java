package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzbp extends zzbr {
    private static final String ID = zzbg.EVENT.toString();
    private final zzfc zzkdf;

    public zzbp(zzfc zzfc) {
        super(ID, new String[0]);
        this.zzkdf = zzfc;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        String zzbfv = this.zzkdf.zzbfv();
        return zzbfv == null ? zzgk.zzbgs() : zzgk.zzam(zzbfv);
    }
}
