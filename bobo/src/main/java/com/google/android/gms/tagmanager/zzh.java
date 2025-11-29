package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzh extends zzbr {
    private static final String ID = zzbg.ADWORDS_CLICK_REFERRER.toString();
    private static final String zzkcv = zzbh.COMPONENT.toString();
    private static final String zzkcw = zzbh.CONVERSION_ID.toString();
    private final Context zzair;

    public zzh(Context context) {
        super(ID, zzkcw);
        this.zzair = context;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        zzbs zzbs = map.get(zzkcw);
        if (zzbs == null) {
            return zzgk.zzbgs();
        }
        String zzb = zzgk.zzb(zzbs);
        zzbs zzbs2 = map.get(zzkcv);
        String zzb2 = zzbs2 != null ? zzgk.zzb(zzbs2) : null;
        Context context = this.zzair;
        String str = zzcx.zzkgf.get(zzb);
        if (str == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_click_referrers", 0);
            str = "";
            if (sharedPreferences != null) {
                str = sharedPreferences.getString(zzb, str);
            }
            zzcx.zzkgf.put(zzb, str);
        }
        String zzax = zzcx.zzax(str, zzb2);
        return zzax != null ? zzgk.zzam(zzax) : zzgk.zzbgs();
    }
}
