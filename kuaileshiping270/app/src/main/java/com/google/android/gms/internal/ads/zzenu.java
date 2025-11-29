package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class zzenu {
    @GuardedBy("this")
    public final Map<String, zzenw> zza = new HashMap();
    @GuardedBy("this")
    public final Map<String, zzeny> zzb = new HashMap();
    @GuardedBy("this")
    public final Map<String, Map<String, List<zzenw>>> zzc = new HashMap();
    public final Executor zzd;
    public JSONObject zze;

    public zzenu(Executor executor) {
        this.zzd = executor;
    }

    private final synchronized List<zzenw> zzg(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        Bundle zzl = zzl(jSONObject.optJSONObject("data"));
        JSONArray optJSONArray = jSONObject.optJSONArray("rtb_adapters");
        if (optJSONArray == null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            String optString = optJSONArray.optString(i, "");
            if (!TextUtils.isEmpty(optString)) {
                arrayList2.add(optString);
            }
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str2 = (String) arrayList2.get(i2);
            zzf(str2);
            if (this.zza.get(str2) != null) {
                arrayList.add(new zzenw(str2, str, zzl));
            }
        }
        return arrayList;
    }

    public final synchronized void zzh() {
        this.zzb.clear();
        this.zza.clear();
        zzj();
        zzk();
    }

    private final synchronized void zzi(String str, String str2, List<zzenw> list) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Map<String, List<zzenw>> map = this.zzc.get(str);
            if (map == null) {
                map = new HashMap<>();
            }
            this.zzc.put(str, map);
            List<zzenw> list2 = map.get(str2);
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list);
            map.put(str2, list2);
        }
    }

    private final synchronized void zzj() {
        String str;
        JSONArray optJSONArray;
        JSONObject zzf = zzt.zzo().zzh().zzg().zzf();
        if (zzf != null) {
            try {
                JSONArray optJSONArray2 = zzf.optJSONArray("ad_unit_id_settings");
                this.zze = zzf.optJSONObject("ad_unit_patterns");
                if (optJSONArray2 != null) {
                    for (int i = 0; i < optJSONArray2.length(); i++) {
                        JSONObject jSONObject = optJSONArray2.getJSONObject(i);
                        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzhp)).booleanValue()) {
                            str = jSONObject.optString("ad_unit_id", "").toLowerCase(Locale.ROOT);
                        } else {
                            str = jSONObject.optString("ad_unit_id", "");
                        }
                        String optString = jSONObject.optString(IjkMediaMeta.IJKM_KEY_FORMAT, "");
                        ArrayList arrayList = new ArrayList();
                        JSONObject optJSONObject = jSONObject.optJSONObject("mediation_config");
                        if (!(optJSONObject == null || (optJSONArray = optJSONObject.optJSONArray("ad_networks")) == null)) {
                            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                arrayList.addAll(zzg(optJSONArray.getJSONObject(i2), optString));
                            }
                        }
                        zzi(optString, str, arrayList);
                    }
                }
            } catch (JSONException e) {
                zze.zzb("Malformed config loading JSON.", e);
            }
        }
    }

    private final synchronized void zzk() {
        if (!zzbnb.zze.zze().booleanValue()) {
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbn)).booleanValue()) {
                JSONObject zzf = zzt.zzo().zzh().zzg().zzf();
                if (zzf != null) {
                    try {
                        JSONArray jSONArray = zzf.getJSONArray("signal_adapters");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            Bundle zzl = zzl(jSONObject.optJSONObject("data"));
                            String optString = jSONObject.optString("adapter_class_name");
                            boolean optBoolean = jSONObject.optBoolean("render", false);
                            boolean optBoolean2 = jSONObject.optBoolean("collect_signals", false);
                            if (!TextUtils.isEmpty(optString)) {
                                this.zzb.put(optString, new zzeny(optString, optBoolean2, optBoolean, zzl));
                            }
                        }
                    } catch (JSONException e) {
                        zze.zzb("Malformed config loading JSON.", e);
                    }
                }
            }
        }
    }

    public static final Bundle zzl(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                bundle.putString(next, jSONObject.optString(next, ""));
            }
        }
        return bundle;
    }

    public final synchronized Map<String, List<Bundle>> zza(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Map<String, List<zzenw>> map = this.zzc.get(str);
            if (map == null) {
                return zzfsw.zzd();
            }
            List<zzenw> list = map.get(str2);
            if (list == null) {
                String zza = zzdxd.zza(this.zze, str2, str);
                if (((Boolean) zzbgq.zzc().zzb(zzblj.zzhp)).booleanValue()) {
                    zza = zza.toLowerCase(Locale.ROOT);
                }
                list = map.get(zza);
            }
            if (list == null) {
                return zzfsw.zzd();
            }
            HashMap hashMap = new HashMap();
            for (zzenw zzenwVar : list) {
                String str3 = zzenwVar.zza;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, new ArrayList());
                }
                ((List) hashMap.get(str3)).add(zzenwVar.zzc);
            }
            return zzfsw.zzc(hashMap);
        }
        return zzfsw.zzd();
    }

    public final synchronized Map<String, zzeny> zzb() {
        return zzfsw.zzc(this.zzb);
    }

    public final void zzd() {
        zzt.zzo().zzh().zzo(new Runnable() { // from class: com.google.android.gms.internal.ads.zzens
            @Override // java.lang.Runnable
            public final void run() {
                zzenu.this.zze();
            }
        });
        this.zzd.execute(new zzent(this));
    }

    public final /* synthetic */ void zze() {
        this.zzd.execute(new zzent(this));
    }

    public final synchronized void zzf(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!this.zza.containsKey(str)) {
                this.zza.put(str, new zzenw(str, "", new Bundle()));
            }
        }
    }
}
