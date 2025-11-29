package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.text.TextUtils;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public final class zzebh implements zzdeu, zzdhm, zzdgj {
    public final zzebt zza;
    public final String zzb;
    public int zzc = 0;
    public zzebg zzd = zzebg.AD_REQUESTED;
    public zzdek zze;
    public zzbew zzf;

    public zzebh(zzebt zzebtVar, zzfef zzfefVar) {
        this.zza = zzebtVar;
        this.zzb = zzfefVar.zzf;
    }

    public static JSONObject zzf(zzbew zzbewVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorDomain", zzbewVar.zzc);
        jSONObject.put("errorCode", zzbewVar.zza);
        jSONObject.put("errorDescription", zzbewVar.zzb);
        zzbew zzbewVar2 = zzbewVar.zzd;
        jSONObject.put("underlyingError", zzbewVar2 == null ? null : zzf(zzbewVar2));
        return jSONObject;
    }

    public static JSONObject zzg(zzdek zzdekVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("winningAdapterClassName", zzdekVar.zze());
        jSONObject.put("responseSecsSinceEpoch", zzdekVar.zzc());
        jSONObject.put("responseId", zzdekVar.zzf());
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgR)).booleanValue()) {
            String zzd = zzdekVar.zzd();
            if (!TextUtils.isEmpty(zzd)) {
                String valueOf = String.valueOf(zzd);
                zzciz.zze(valueOf.length() != 0 ? "Bidding data: ".concat(valueOf) : new String("Bidding data: "));
                jSONObject.put("biddingData", new JSONObject(zzd));
            }
        }
        JSONArray jSONArray = new JSONArray();
        List<zzbfm> zzg = zzdekVar.zzg();
        if (zzg != null) {
            for (zzbfm zzbfmVar : zzg) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("adapterClassName", zzbfmVar.zza);
                jSONObject2.put("latencyMillis", zzbfmVar.zzb);
                zzbew zzbewVar = zzbfmVar.zzc;
                jSONObject2.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, zzbewVar == null ? null : zzf(zzbewVar));
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("adNetworks", jSONArray);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzdeu
    public final void zza(zzbew zzbewVar) {
        this.zzd = zzebg.AD_LOAD_FAILED;
        this.zzf = zzbewVar;
    }

    public final JSONObject zzb() throws JSONException {
        IBinder iBinder;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(DefaultDownloadIndex.COLUMN_STATE, this.zzd);
        jSONObject.put(IjkMediaMeta.IJKM_KEY_FORMAT, zzfdn.zza(this.zzc));
        zzdek zzdekVar = this.zze;
        JSONObject jSONObject2 = null;
        if (zzdekVar != null) {
            jSONObject2 = zzg(zzdekVar);
        } else {
            zzbew zzbewVar = this.zzf;
            if (!(zzbewVar == null || (iBinder = zzbewVar.zze) == null)) {
                zzdek zzdekVar2 = (zzdek) iBinder;
                jSONObject2 = zzg(zzdekVar2);
                List<zzbfm> zzg = zzdekVar2.zzg();
                if (zzg != null && zzg.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(zzf(this.zzf));
                    jSONObject2.put("errors", jSONArray);
                }
            }
        }
        jSONObject.put("responseInfo", jSONObject2);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zzbP(zzdav zzdavVar) {
        this.zze = zzdavVar.zzl();
        this.zzd = zzebg.AD_LOADED;
    }

    public final boolean zzc() {
        return this.zzd != zzebg.AD_REQUESTED;
    }

    @Override // com.google.android.gms.internal.ads.zzdhm
    public final void zzd(zzcdq zzcdqVar) {
        this.zza.zze(this.zzb, this);
    }

    @Override // com.google.android.gms.internal.ads.zzdhm
    public final void zze(zzfdz zzfdzVar) {
        if (!zzfdzVar.zzb.zza.isEmpty()) {
            this.zzc = zzfdzVar.zzb.zza.get(0).zzb;
        }
    }
}
