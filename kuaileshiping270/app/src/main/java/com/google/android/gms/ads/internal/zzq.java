package com.google.android.gms.ads.internal;

import android.os.AsyncTask;
import com.google.android.gms.internal.ads.zzalt;
import com.google.android.gms.internal.ads.zzciz;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes6.dex */
public final class zzq extends AsyncTask<Void, Void, String> {
    public final /* synthetic */ zzs zza;

    public /* synthetic */ zzq(zzs zzsVar, zzp zzpVar) {
        this.zza = zzsVar;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(String str) {
        String str2 = str;
        if (zzs.zze(this.zza) != null && str2 != null) {
            zzs.zze(this.zza).loadUrl(str2);
        }
    }

    /* renamed from: zza */
    public final String doInBackground(Void... voidArr) {
        Throwable e;
        try {
            zzs zzsVar = this.zza;
            zzs.zzv(zzsVar, (zzalt) zzs.zzu(zzsVar).get(1000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e2) {
            e = e2;
            zzciz.zzk("", e);
        } catch (ExecutionException e3) {
            e = e3;
            zzciz.zzk("", e);
        } catch (TimeoutException e4) {
            zzciz.zzk("", e4);
        }
        return this.zza.zzp();
    }
}
