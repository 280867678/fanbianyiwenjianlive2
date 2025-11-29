package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public abstract class zzeg extends zzbr {
    private static final String zzkfo = zzbh.ARG0.toString();
    private static final String zzkhl = zzbh.ARG1.toString();

    public zzeg(String str) {
        super(str, zzkfo, zzkhl);
    }

    /* access modifiers changed from: protected */
    public abstract boolean zza(zzbs zzbs, zzbs zzbs2, Map<String, zzbs> map);

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final /* bridge */ /* synthetic */ String zzbew() {
        return super.zzbew();
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final /* bridge */ /* synthetic */ Set zzbex() {
        return super.zzbex();
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        boolean z;
        Iterator<zzbs> it2 = map.values().iterator();
        while (true) {
            z = false;
            if (it2.hasNext()) {
                if (it2.next() == zzgk.zzbgs()) {
                    break;
                }
            } else {
                zzbs zzbs = map.get(zzkfo);
                zzbs zzbs2 = map.get(zzkhl);
                if (zzbs != null && zzbs2 != null) {
                    z = zza(zzbs, zzbs2, map);
                }
            }
        }
        return zzgk.zzam(Boolean.valueOf(z));
    }
}
