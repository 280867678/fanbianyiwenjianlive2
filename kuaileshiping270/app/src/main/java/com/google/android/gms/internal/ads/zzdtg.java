package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzdtg {
    public final Executor zza;
    public final zzdtb zzb;

    public zzdtg(Executor executor, zzdtb zzdtbVar) {
        this.zza = executor;
        this.zzb = zzdtbVar;
    }

    public final zzfxa<List<zzdtf>> zza(JSONObject jSONObject, String str) {
        zzfxa zzfxaVar;
        JSONArray optJSONArray = jSONObject.optJSONArray("custom_assets");
        if (optJSONArray == null) {
            return zzfwq.zzi(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                zzfxaVar = zzfwq.zzi(null);
            } else {
                final String optString = optJSONObject.optString("name");
                if (optString == null) {
                    zzfxaVar = zzfwq.zzi(null);
                } else {
                    String optString2 = optJSONObject.optString("type");
                    if ("string".equals(optString2)) {
                        zzfxaVar = zzfwq.zzi(new zzdtf(optString, optJSONObject.optString("string_value")));
                    } else if (TtmlNode.TAG_IMAGE.equals(optString2)) {
                        zzfxaVar = zzfwq.zzm(this.zzb.zze(optJSONObject, "image_value"), new zzfpv() { // from class: com.google.android.gms.internal.ads.zzdtd
                            @Override // com.google.android.gms.internal.ads.zzfpv
                            public final Object apply(Object obj) {
                                return new zzdtf(optString, (zzbnu) obj);
                            }
                        }, this.zza);
                    } else {
                        zzfxaVar = zzfwq.zzi(null);
                    }
                }
            }
            arrayList.add(zzfxaVar);
        }
        return zzfwq.zzm(zzfwq.zze(arrayList), zzdte.zza, this.zza);
    }
}
