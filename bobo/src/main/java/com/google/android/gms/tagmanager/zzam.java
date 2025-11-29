package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.HashMap;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzam extends zzbr {
    private static final String ID = zzbg.FUNCTION_CALL.toString();
    private static final String zzkcx = zzbh.ADDITIONAL_PARAMS.toString();
    private static final String zzkei = zzbh.FUNCTION_CALL_NAME.toString();
    private final zzan zzkej;

    public zzam(zzan zzan) {
        super(ID, zzkei);
        this.zzkej = zzan;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final boolean zzbdp() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final zzbs zzv(Map<String, zzbs> map) {
        String sb;
        String zzb = zzgk.zzb(map.get(zzkei));
        HashMap hashMap = new HashMap();
        zzbs zzbs = map.get(zzkcx);
        if (zzbs != null) {
            Object zzg = zzgk.zzg(zzbs);
            if (!(zzg instanceof Map)) {
                sb = "FunctionCallMacro: expected ADDITIONAL_PARAMS to be a map.";
                zzdj.zzcu(sb);
                return zzgk.zzbgs();
            }
            for (Map.Entry entry : ((Map) zzg).entrySet()) {
                hashMap.put(entry.getKey().toString(), entry.getValue());
            }
        }
        try {
            return zzgk.zzam(this.zzkej.zzd(zzb, hashMap));
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(zzb).length() + 34 + String.valueOf(message).length());
            sb2.append("Custom macro/tag ");
            sb2.append(zzb);
            sb2.append(" threw exception ");
            sb2.append(message);
            sb = sb2.toString();
        }
    }
}
