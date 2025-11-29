package com.google.android.gms.ads;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.internal.ads.zzbfm;
import com.google.android.gms.internal.ads.zzbgq;
import com.google.android.gms.internal.ads.zzbiw;
import com.google.android.gms.internal.ads.zzblj;
import com.google.android.gms.internal.ads.zzciz;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ResponseInfo {
    @Nullable
    public final zzbiw zza;
    public final List<AdapterResponseInfo> zzb = new ArrayList();

    public ResponseInfo(@Nullable zzbiw zzbiwVar) {
        zzbiw zzbiwVar2;
        this.zza = zzbiwVar;
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzge)).booleanValue() && (zzbiwVar2 = this.zza) != null) {
            try {
                List<zzbfm> zzg = zzbiwVar2.zzg();
                if (zzg != null) {
                    for (zzbfm zzbfmVar : zzg) {
                        AdapterResponseInfo zza = AdapterResponseInfo.zza(zzbfmVar);
                        if (zza != null) {
                            this.zzb.add(zza);
                        }
                    }
                }
            } catch (RemoteException e) {
                zzciz.zzh("Could not forward getAdapterResponseInfo to ResponseInfo.", e);
            }
        }
    }

    @Nullable
    public static ResponseInfo zza(@Nullable zzbiw zzbiwVar) {
        if (zzbiwVar != null) {
            return new ResponseInfo(zzbiwVar);
        }
        return null;
    }

    @NonNull
    public static ResponseInfo zzb(@Nullable zzbiw zzbiwVar) {
        return new ResponseInfo(zzbiwVar);
    }

    @NonNull
    public List<AdapterResponseInfo> getAdapterResponses() {
        return this.zzb;
    }

    @RecentlyNullable
    public String getMediationAdapterClassName() {
        try {
            zzbiw zzbiwVar = this.zza;
            if (zzbiwVar != null) {
                return zzbiwVar.zze();
            }
            return null;
        } catch (RemoteException e) {
            zzciz.zzh("Could not forward getMediationAdapterClassName to ResponseInfo.", e);
            return null;
        }
    }

    @RecentlyNullable
    public String getResponseId() {
        try {
            zzbiw zzbiwVar = this.zza;
            if (zzbiwVar != null) {
                return zzbiwVar.zzf();
            }
            return null;
        } catch (RemoteException e) {
            zzciz.zzh("Could not forward getResponseId to ResponseInfo.", e);
            return null;
        }
    }

    @RecentlyNonNull
    public String toString() {
        try {
            return zzc().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }

    @RecentlyNonNull
    public final JSONObject zzc() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String responseId = getResponseId();
        if (responseId == null) {
            jSONObject.put("Response ID", "null");
        } else {
            jSONObject.put("Response ID", responseId);
        }
        String mediationAdapterClassName = getMediationAdapterClassName();
        if (mediationAdapterClassName == null) {
            jSONObject.put("Mediation Adapter Class Name", "null");
        } else {
            jSONObject.put("Mediation Adapter Class Name", mediationAdapterClassName);
        }
        JSONArray jSONArray = new JSONArray();
        for (AdapterResponseInfo adapterResponseInfo : this.zzb) {
            jSONArray.put(adapterResponseInfo.zzb());
        }
        jSONObject.put("Adapter Responses", jSONArray);
        return jSONObject;
    }
}
