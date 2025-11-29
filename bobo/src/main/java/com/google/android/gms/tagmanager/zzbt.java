package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzbt extends zzdz {
    private static final String ID = zzbg.GREATER_EQUALS.toString();

    public zzbt() {
        super(ID);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.tagmanager.zzdz
    public final boolean zza(zzgj zzgj, zzgj zzgj2, Map<String, zzbs> map) {
        return zzgj.compareTo(zzgj2) >= 0;
    }
}
