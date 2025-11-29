package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import org.json.JSONObject;

@UiThread
/* loaded from: classes6.dex */
public final class zzbe extends WebView {
    public final Handler zza;
    public final zzbj zzb;
    public boolean zzc = false;

    public zzbe(zzbh zzbhVar, Handler handler, zzbj zzbjVar) {
        super(zzbhVar);
        this.zza = handler;
        this.zzb = zzbjVar;
    }

    public final void zza(String str, JSONObject jSONObject) {
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(jSONObject2).length());
        sb.append(str);
        sb.append("(");
        sb.append(jSONObject2);
        sb.append(");");
        final String sb2 = sb.toString();
        this.zza.post(new Runnable(this, sb2) { // from class: com.google.android.gms.internal.consent_sdk.zzbd
            public final zzbe zza;
            public final String zzb;

            {
                this.zza = this;
                this.zzb = sb2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzch.zza(this.zza, this.zzb);
            }
        });
    }

    public static boolean zza(@Nullable String str) {
        return str != null && str.startsWith("consent://");
    }
}
