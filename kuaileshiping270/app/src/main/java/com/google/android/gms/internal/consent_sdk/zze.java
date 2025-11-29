package com.google.android.gms.internal.consent_sdk;

import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zze {
    public final Executor zza;

    public zze(Executor executor) {
        this.zza = executor;
    }

    @AnyThread
    public final void zza(@Nullable final String str, @Nullable final String str2, final zzi... zziVarArr) {
        this.zza.execute(new Runnable(str, str2, zziVarArr) { // from class: com.google.android.gms.internal.consent_sdk.zzg
            public final String zza;
            public final String zzb;
            public final zzi[] zzc;

            {
                this.zza = str;
                this.zzb = str2;
                this.zzc = zziVarArr;
            }

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObject;
                String str3 = this.zza;
                String str4 = this.zzb;
                zzi[] zziVarArr2 = this.zzc;
                if (!TextUtils.isEmpty(str3)) {
                    String lowerCase = str3.toLowerCase();
                    if (TextUtils.isEmpty(str4)) {
                        jSONObject = new JSONObject();
                    } else {
                        try {
                            jSONObject = new JSONObject(str4);
                        } catch (JSONException unused) {
                            StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 32 + String.valueOf(str4).length());
                            sb.append("Action[");
                            sb.append(lowerCase);
                            sb.append("]: failed to parse args: ");
                            sb.append(str4);
                            sb.toString();
                            return;
                        }
                    }
                    String valueOf = String.valueOf(jSONObject);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase).length() + 10 + String.valueOf(valueOf).length());
                    sb2.append("Action[");
                    sb2.append(lowerCase);
                    sb2.append("]: ");
                    sb2.append(valueOf);
                    sb2.toString();
                    for (zzi zziVar : zziVarArr2) {
                        FutureTask futureTask = new FutureTask(new Callable(zziVar, lowerCase, jSONObject) { // from class: com.google.android.gms.internal.consent_sdk.zzf
                            public final zzi zza;
                            public final String zzb;
                            public final JSONObject zzc;

                            {
                                this.zza = zziVar;
                                this.zzb = lowerCase;
                                this.zzc = jSONObject;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return Boolean.valueOf(this.zza.zza(this.zzb, this.zzc));
                            }
                        });
                        zziVar.zza().execute(futureTask);
                        try {
                        } catch (InterruptedException e) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(lowerCase).length() + 33);
                            sb3.append("Thread interrupted for Action[");
                            sb3.append(lowerCase);
                            sb3.append("]: ");
                            zzca.zza(sb3.toString(), e);
                        } catch (ExecutionException e2) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(lowerCase).length() + 24);
                            sb4.append("Failed to run Action[");
                            sb4.append(lowerCase);
                            sb4.append("]: ");
                            zzca.zza(sb4.toString(), e2.getCause());
                        }
                        if (((Boolean) futureTask.get()).booleanValue()) {
                            return;
                        }
                    }
                }
            }
        });
    }

    @AnyThread
    public final Executor zza() {
        return this.zza;
    }
}
