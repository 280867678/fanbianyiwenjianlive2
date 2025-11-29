package com.google.android.gms.tagmanager;

import android.os.Build;
import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzfl extends zzbr {
    private static final String ID = zzbg.SDK_VERSION.toString();

    public zzfl() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        return zzgk.zzam(Integer.valueOf(Build.VERSION.SDK_INT));
    }
}
