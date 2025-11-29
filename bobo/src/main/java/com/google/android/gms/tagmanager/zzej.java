package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzej extends zzbr {
    private static final String ID = zzbg.RANDOM.toString();
    private static final String zzkhu = zzbh.MIN.toString();
    private static final String zzkhv = zzbh.MAX.toString();

    public zzej() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003e, code lost:
        if (r0 <= r2) goto L_0x0048;
     */
    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        double d;
        double d2;
        zzbs zzbs = map.get(zzkhu);
        zzbs zzbs2 = map.get(zzkhv);
        if (!(zzbs == null || zzbs == zzgk.zzbgs() || zzbs2 == null || zzbs2 == zzgk.zzbgs())) {
            zzgj zzc = zzgk.zzc(zzbs);
            zzgj zzc2 = zzgk.zzc(zzbs2);
            if (!(zzc == zzgk.zzbgq() || zzc2 == zzgk.zzbgq())) {
                d2 = zzc.doubleValue();
                d = zzc2.doubleValue();
            }
        }
        d2 = 0.0d;
        d = 2.147483647E9d;
        return zzgk.zzam(Long.valueOf(Math.round((Math.random() * (d - d2)) + d2)));
    }
}
