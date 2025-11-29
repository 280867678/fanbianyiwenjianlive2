package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.List;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzaz extends zzgi {
    private static final String ID = zzbg.DATA_LAYER_WRITE.toString();
    private static final String VALUE = zzbh.VALUE.toString();
    private static final String zzkfe = zzbh.CLEAR_PERSISTENT_DATA_LAYER_PREFIX.toString();
    private final DataLayer zzkde;

    public zzaz(DataLayer dataLayer) {
        super(ID, VALUE);
        this.zzkde = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzgi
    public final void zzx(Map<String, zzbs> map) {
        String zzb;
        zzbs zzbs = map.get(VALUE);
        if (!(zzbs == null || zzbs == zzgk.zzbgm())) {
            Object zzg = zzgk.zzg(zzbs);
            if (zzg instanceof List) {
                for (Object obj : (List) zzg) {
                    if (obj instanceof Map) {
                        this.zzkde.push((Map) obj);
                    }
                }
            }
        }
        zzbs zzbs2 = map.get(zzkfe);
        if (!(zzbs2 == null || zzbs2 == zzgk.zzbgm() || (zzb = zzgk.zzb(zzbs2)) == zzgk.zzbgr())) {
            this.zzkde.zzlg(zzb);
        }
    }
}
