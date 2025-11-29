package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzt;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzdso {
    public final zzfxb zza;
    public final zzdtb zzb;
    public final zzdtg zzc;

    public zzdso(zzfxb zzfxbVar, zzdtb zzdtbVar, zzdtg zzdtgVar) {
        this.zza = zzfxbVar;
        this.zzb = zzdtbVar;
        this.zzc = zzdtgVar;
    }

    public final zzfxa<zzdqc> zza(final zzfdz zzfdzVar, final zzfdn zzfdnVar, final JSONObject jSONObject) {
        zzfxa zzn;
        final zzfxa zzb = this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdsm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                zzfdz zzfdzVar2 = zzfdzVar;
                zzfdn zzfdnVar2 = zzfdnVar;
                JSONObject jSONObject2 = jSONObject;
                zzdqc zzdqcVar = new zzdqc();
                zzdqcVar.zzV(jSONObject2.optInt("template_id", -1));
                zzdqcVar.zzI(jSONObject2.optString("custom_template_id"));
                JSONObject optJSONObject = jSONObject2.optJSONObject("omid_settings");
                zzdqcVar.zzS(optJSONObject != null ? optJSONObject.optString("omid_partner_name") : null);
                zzfef zzfefVar = zzfdzVar2.zza.zza;
                if (zzfefVar.zzg.contains(Integer.toString(zzdqcVar.zzc()))) {
                    if (zzdqcVar.zzc() == 3) {
                        if (zzdqcVar.zzy() == null) {
                            throw new zzelj(1, "No custom template id for custom template ad response.");
                        } else if (!zzfefVar.zzh.contains(zzdqcVar.zzy())) {
                            throw new zzelj(1, "Unexpected custom template id in the response.");
                        }
                    }
                    zzdqcVar.zzT(jSONObject2.optDouble("rating", -1.0d));
                    String optString = jSONObject2.optString("headline", null);
                    if (zzfdnVar2.zzJ) {
                        zzt.zzp();
                        String zzD = com.google.android.gms.ads.internal.util.zzt.zzD();
                        StringBuilder sb = new StringBuilder(String.valueOf(zzD).length() + 3 + String.valueOf(optString).length());
                        sb.append(zzD);
                        sb.append(" : ");
                        sb.append(optString);
                        optString = sb.toString();
                    }
                    zzdqcVar.zzU("headline", optString);
                    zzdqcVar.zzU("body", jSONObject2.optString("body", null));
                    zzdqcVar.zzU("call_to_action", jSONObject2.optString("call_to_action", null));
                    zzdqcVar.zzU("store", jSONObject2.optString("store", null));
                    zzdqcVar.zzU("price", jSONObject2.optString("price", null));
                    zzdqcVar.zzU("advertiser", jSONObject2.optString("advertiser", null));
                    return zzdqcVar;
                }
                int zzc = zzdqcVar.zzc();
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Invalid template ID: ");
                sb2.append(zzc);
                throw new zzelj(1, sb2.toString());
            }
        });
        final zzfxa<List<zzbnu>> zzf = this.zzb.zzf(jSONObject, "images");
        final zzfxa<zzcop> zzg = this.zzb.zzg(jSONObject, "images", zzfdnVar, zzfdzVar.zzb.zzb);
        final zzfxa<zzbnu> zze = this.zzb.zze(jSONObject, "secondary_image");
        final zzfxa<zzbnu> zze2 = this.zzb.zze(jSONObject, "app_icon");
        final zzfxa<zzbnr> zzd = this.zzb.zzd(jSONObject, "attribution");
        final zzfxa<zzcop> zzh = this.zzb.zzh(jSONObject, zzfdnVar, zzfdzVar.zzb.zzb);
        final zzdtb zzdtbVar = this.zzb;
        if (!jSONObject.optBoolean("enable_omid")) {
            zzn = zzfwq.zzi(null);
        } else {
            JSONObject optJSONObject = jSONObject.optJSONObject("omid_settings");
            if (optJSONObject == null) {
                zzn = zzfwq.zzi(null);
            } else {
                final String optString = optJSONObject.optString("omid_html");
                if (TextUtils.isEmpty(optString)) {
                    zzn = zzfwq.zzi(null);
                } else {
                    zzn = zzfwq.zzn(zzfwq.zzi(null), new zzfvx() { // from class: com.google.android.gms.internal.ads.zzdsx
                        @Override // com.google.android.gms.internal.ads.zzfvx
                        public final zzfxa zza(Object obj) {
                            return zzdtb.this.zzc(optString, obj);
                        }
                    }, zzcjm.zze);
                }
            }
        }
        final zzfxa zzfxaVar = zzn;
        final zzfxa<List<zzdtf>> zza = this.zzc.zza(jSONObject, "custom_assets");
        return zzfwq.zzb(zzb, zzf, zzg, zze, zze2, zzd, zzh, zzfxaVar, zza).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdsn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                zzfxa zzfxaVar2 = zzb;
                zzfxa zzfxaVar3 = zzf;
                zzfxa zzfxaVar4 = zze2;
                zzfxa zzfxaVar5 = zze;
                zzfxa zzfxaVar6 = zzd;
                JSONObject jSONObject2 = jSONObject;
                zzfxa zzfxaVar7 = zzh;
                zzfxa zzfxaVar8 = zzg;
                zzfxa zzfxaVar9 = zzfxaVar;
                zzfxa zzfxaVar10 = zza;
                zzdqc zzdqcVar = (zzdqc) zzfxaVar2.get();
                zzdqcVar.zzN((List) zzfxaVar3.get());
                zzdqcVar.zzK((zzboi) zzfxaVar4.get());
                zzdqcVar.zzO((zzboi) zzfxaVar5.get());
                zzdqcVar.zzH((zzboa) zzfxaVar6.get());
                zzdqcVar.zzQ(zzdtb.zzj(jSONObject2));
                zzdqcVar.zzJ(zzdtb.zzi(jSONObject2));
                zzcop zzcopVar = (zzcop) zzfxaVar7.get();
                if (zzcopVar != null) {
                    zzdqcVar.zzY(zzcopVar);
                    zzdqcVar.zzX(zzcopVar.zzH());
                    zzdqcVar.zzW(zzcopVar.zzs());
                }
                zzcop zzcopVar2 = (zzcop) zzfxaVar8.get();
                if (zzcopVar2 != null) {
                    zzdqcVar.zzM(zzcopVar2);
                    zzdqcVar.zzZ(zzcopVar2.zzH());
                }
                zzcop zzcopVar3 = (zzcop) zzfxaVar9.get();
                if (zzcopVar3 != null) {
                    zzdqcVar.zzR(zzcopVar3);
                }
                for (zzdtf zzdtfVar : (List) zzfxaVar10.get()) {
                    if (zzdtfVar.zza != 1) {
                        zzdqcVar.zzL(zzdtfVar.zzb, zzdtfVar.zzd);
                    } else {
                        zzdqcVar.zzU(zzdtfVar.zzb, zzdtfVar.zzc);
                    }
                }
                return zzdqcVar;
            }
        }, this.zza);
    }
}
