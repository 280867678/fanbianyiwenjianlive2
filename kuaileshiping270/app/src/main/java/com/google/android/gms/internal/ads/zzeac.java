package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzeac {
    @Nullable
    public Long zza;
    public final String zzb;
    @Nullable
    public String zzc;
    @Nullable
    public Integer zzd;
    @Nullable
    public String zze;
    @Nullable
    public Integer zzf;

    public static /* bridge */ /* synthetic */ String zza(zzeac zzeacVar) {
        String str = (String) zzbgq.zzc().zzb(zzblj.zzgX);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", zzeacVar.zza);
            jSONObject.put("eventCategory", zzeacVar.zzb);
            jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, zzeacVar.zzc);
            jSONObject.putOpt("errorCode", zzeacVar.zzd);
            jSONObject.putOpt("rewardType", zzeacVar.zze);
            jSONObject.putOpt("rewardAmount", zzeacVar.zzf);
        } catch (JSONException unused) {
            zzciz.zzj("Could not convert parameters to JSON.");
        }
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(jSONObject2).length());
        sb.append(str);
        sb.append("(\"h5adsEvent\",");
        sb.append(jSONObject2);
        sb.append(");");
        return sb.toString();
    }
}
