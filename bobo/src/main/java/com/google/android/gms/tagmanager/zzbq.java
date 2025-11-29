package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbl;
import com.google.android.gms.internal.zzbm;
import com.google.android.gms.internal.zzbs;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzbq {
    private static void zza(DataLayer dataLayer, zzbm zzbm) {
        String str;
        zzbl[] zzblArr = zzbm.zzws;
        for (zzbl zzbl : zzblArr) {
            if (zzbl.key == null) {
                str = "GaExperimentRandom: No key";
            } else {
                Object obj = dataLayer.get(zzbl.key);
                Long valueOf = !(obj instanceof Number) ? null : Long.valueOf(((Number) obj).longValue());
                long j = zzbl.zzwm;
                long j2 = zzbl.zzwn;
                if (!zzbl.zzwo || valueOf == null || valueOf.longValue() < j || valueOf.longValue() > j2) {
                    if (j <= j2) {
                        double random = Math.random();
                        double d = (double) (j2 - j);
                        Double.isNaN(d);
                        double d2 = (double) j;
                        Double.isNaN(d2);
                        obj = Long.valueOf(Math.round((random * d) + d2));
                    } else {
                        str = "GaExperimentRandom: random range invalid";
                    }
                }
                dataLayer.zzlg(zzbl.key);
                Map<String, Object> zzn = DataLayer.zzn(zzbl.key, obj);
                if (zzbl.zzwp > 0) {
                    if (!zzn.containsKey("gtm")) {
                        zzn.put("gtm", DataLayer.mapOf("lifetime", Long.valueOf(zzbl.zzwp)));
                    } else {
                        Object obj2 = zzn.get("gtm");
                        if (obj2 instanceof Map) {
                            ((Map) obj2).put("lifetime", Long.valueOf(zzbl.zzwp));
                        } else {
                            zzdj.zzcu("GaExperimentRandom: gtm not a map");
                        }
                    }
                }
                dataLayer.push(zzn);
            }
            zzdj.zzcu(str);
        }
    }

    public static void zza(DataLayer dataLayer, com.google.android.gms.internal.zzbq zzbq) {
        Map<String, Object> map;
        if (zzbq.zzyg == null) {
            zzdj.zzcu("supplemental missing experimentSupplemental");
            return;
        }
        for (zzbs zzbs : zzbq.zzyg.zzwr) {
            dataLayer.zzlg(zzgk.zzb(zzbs));
        }
        for (zzbs zzbs2 : zzbq.zzyg.zzwq) {
            Object zzg = zzgk.zzg(zzbs2);
            if (!(zzg instanceof Map)) {
                String valueOf = String.valueOf(zzg);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
                sb.append("value: ");
                sb.append(valueOf);
                sb.append(" is not a map value, ignored.");
                zzdj.zzcu(sb.toString());
                map = null;
            } else {
                map = (Map) zzg;
            }
            if (map != null) {
                dataLayer.push(map);
            }
        }
        zza(dataLayer, zzbq.zzyg);
    }
}
