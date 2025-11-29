package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzf extends zzbr {
    private static final String ID = zzbg.ADVERTISING_TRACKING_ENABLED.toString();
    private final zza zzkcu;

    public zzf(Context context) {
        this(zza.zzeb(context));
    }

    private zzf(zza zza) {
        super(ID, new String[0]);
        this.zzkcu = zza;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        return zzgk.zzam(Boolean.valueOf(!this.zzkcu.isLimitAdTrackingEnabled()));
    }
}
