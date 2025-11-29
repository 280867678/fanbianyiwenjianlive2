package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbs;
import java.util.Map;
import kbuild.autoconf;

/* access modifiers changed from: package-private */
public final class zzef extends zzbr {
    private static final String ID = zzbg.PLATFORM.toString();
    private static final zzbs zzkhk = zzgk.zzam(autoconf.CONFIG_USERLAND_NAME);

    public zzef() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        return zzkhk;
    }
}
