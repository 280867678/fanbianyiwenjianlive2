package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzcng implements zzbrt<zzclh> {
    public static final Integer zzb(Map<String, String> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = map.get(str);
            StringBuilder sb = new StringBuilder(str.length() + 39 + String.valueOf(str2).length());
            sb.append("Precache invalid numeric parameter '");
            sb.append(str);
            sb.append("': ");
            sb.append(str2);
            zzciz.zzj(sb.toString());
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final /* bridge */ /* synthetic */ void zza(zzclh zzclhVar, Map map) {
        zzcnf zzcnfVar;
        zzcmx zzcmxVar;
        zzclh zzclhVar2 = zzclhVar;
        if (zzciz.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            zzciz.zze("Precache GMSG: ".concat(jSONObject.toString()));
        }
        zzcmy zzy = zzt.zzy();
        if (!map.containsKey("abort")) {
            String str = (String) map.get("src");
            Integer zzb = zzb(map, "periodicReportIntervalMs");
            Integer zzb2 = zzb(map, "exoPlayerRenderingIntervalMs");
            Integer zzb3 = zzb(map, "exoPlayerIdleIntervalMs");
            zzclg zzclgVar = new zzclg((String) map.get("flags"));
            boolean z = zzclgVar.zzn;
            if (str != null) {
                String[] strArr = {str};
                String str2 = (String) map.get("demuxed");
                if (str2 != null) {
                    try {
                        JSONArray jSONArray = new JSONArray(str2);
                        String[] strArr2 = new String[jSONArray.length()];
                        for (int i = 0; i < jSONArray.length(); i++) {
                            strArr2[i] = jSONArray.getString(i);
                        }
                        strArr = strArr2;
                    } catch (JSONException unused) {
                        zzciz.zzj(str2.length() != 0 ? "Malformed demuxed URL list for precache: ".concat(str2) : new String("Malformed demuxed URL list for precache: "));
                        strArr = null;
                    }
                }
                if (strArr == null) {
                    strArr = new String[]{str};
                }
                if (z) {
                    Iterator<zzcmx> it = zzy.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zzcmxVar = null;
                            break;
                        }
                        zzcmx next = it.next();
                        if (next.zza == zzclhVar2 && str.equals(next.zze())) {
                            zzcmxVar = next;
                            break;
                        }
                    }
                } else {
                    zzcmxVar = zzy.zza(zzclhVar2);
                }
                if (zzcmxVar != null) {
                    zzciz.zzj("Precache task is already running.");
                    return;
                } else if (zzclhVar2.zzm() == null) {
                    zzciz.zzj("Precache requires a dependency provider.");
                    return;
                } else {
                    Integer zzb4 = zzb(map, "player");
                    if (zzb4 == null) {
                        zzb4 = 0;
                    }
                    if (zzb != null) {
                        zzclhVar2.zzC(zzb.intValue());
                    }
                    if (zzb2 != null) {
                        zzclhVar2.zzA(zzb2.intValue());
                    }
                    if (zzb3 != null) {
                        zzclhVar2.zzz(zzb3.intValue());
                    }
                    int intValue = zzb4.intValue();
                    zzcmr zzcmrVar = zzclhVar2.zzm().zzc;
                    if (intValue > 0) {
                        int zzs = zzcky.zzs();
                        if (zzs < zzclgVar.zzh) {
                            zzcnfVar = new zzcno(zzclhVar2, zzclgVar);
                        } else if (zzs < zzclgVar.zzb) {
                            zzcnfVar = new zzcnl(zzclhVar2, zzclgVar);
                        } else {
                            zzcnfVar = new zzcnj(zzclhVar2);
                        }
                    } else {
                        zzcnfVar = new zzcni(zzclhVar2);
                    }
                    new zzcmx(zzclhVar2, zzcnfVar, str, strArr).zzb();
                }
            } else {
                zzcmx zza = zzy.zza(zzclhVar2);
                if (zza != null) {
                    zzcnfVar = zza.zzb;
                } else {
                    zzciz.zzj("Precache must specify a source.");
                    return;
                }
            }
            Integer zzb5 = zzb(map, "minBufferMs");
            if (zzb5 != null) {
                zzcnfVar.zzp(zzb5.intValue());
            }
            Integer zzb6 = zzb(map, "maxBufferMs");
            if (zzb6 != null) {
                zzcnfVar.zzo(zzb6.intValue());
            }
            Integer zzb7 = zzb(map, "bufferForPlaybackMs");
            if (zzb7 != null) {
                zzcnfVar.zzh(zzb7.intValue());
            }
            Integer zzb8 = zzb(map, "bufferForPlaybackAfterRebufferMs");
            if (zzb8 != null) {
                zzcnfVar.zzn(zzb8.intValue());
            }
        } else if (!zzy.zzd(zzclhVar2)) {
            zzciz.zzj("Precache abort but no precache task running.");
        }
    }
}
