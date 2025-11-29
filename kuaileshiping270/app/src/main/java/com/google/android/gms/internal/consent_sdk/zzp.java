package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bumptech.glide.load.model.LazyHeaders;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzp {
    public final Application zza;
    public final zzab zzb;
    public final Handler zzc;
    public final Executor zzd;
    public final zzal zze;
    public final zzaz zzf;
    public final zzn zzg;
    public final zzz zzh;
    public final zze zzi;

    public zzp(Application application, zzab zzabVar, Handler handler, Executor executor, zzal zzalVar, zzaz zzazVar, zzn zznVar, zzz zzzVar, zze zzeVar) {
        this.zza = application;
        this.zzb = zzabVar;
        this.zzc = handler;
        this.zzd = executor;
        this.zze = zzalVar;
        this.zzf = zzazVar;
        this.zzg = zznVar;
        this.zzh = zzzVar;
        this.zzi = zzeVar;
    }

    @WorkerThread
    private final zzby zzb(zzbn zzbnVar) throws IOException {
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();
        Application application = this.zza;
        if (Build.VERSION.SDK_INT >= 17) {
            str = WebSettings.getDefaultUserAgent(application);
        } else {
            str = new WebView(application).getSettings().getUserAgentString();
        }
        httpURLConnection.setRequestProperty(LazyHeaders.Builder.USER_AGENT_HEADER, str);
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
        try {
            JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
            jsonWriter.beginObject();
            String str2 = zzbnVar.zza;
            if (str2 != null) {
                jsonWriter.name("admob_app_id");
                jsonWriter.value(str2);
            }
            String str3 = zzbnVar.zzb;
            if (str3 != null) {
                jsonWriter.name("adid");
                jsonWriter.value(str3);
            }
            zzbr zzbrVar = zzbnVar.zzc;
            if (zzbrVar != null) {
                jsonWriter.name("device_info");
                jsonWriter.beginObject();
                int i = zzbrVar.zza;
                if (i != zzbu.zza) {
                    jsonWriter.name("os_type");
                    zzbu.zza(i, jsonWriter);
                }
                String str4 = zzbrVar.zzb;
                if (str4 != null) {
                    jsonWriter.name("model");
                    jsonWriter.value(str4);
                }
                Integer num = zzbrVar.zzc;
                if (num != null) {
                    jsonWriter.name("android_api_level");
                    jsonWriter.value(num);
                }
                jsonWriter.endObject();
            }
            String str5 = zzbnVar.zzd;
            if (str5 != null) {
                jsonWriter.name("publisher_privacy_policy_url");
                jsonWriter.value(str5);
            }
            String str6 = zzbnVar.zze;
            if (str6 != null) {
                jsonWriter.name("language_code");
                jsonWriter.value(str6);
            }
            String str7 = zzbnVar.zzf;
            if (str7 != null) {
                jsonWriter.name("country_code_if_unknown_region");
                jsonWriter.value(str7);
            }
            Boolean bool = zzbnVar.zzg;
            if (bool != null) {
                jsonWriter.name("opt_out_if_unknown_region");
                jsonWriter.value(bool.booleanValue());
            }
            Boolean bool2 = zzbnVar.zzh;
            if (bool2 != null) {
                jsonWriter.name("tag_for_under_age_of_consent");
                jsonWriter.value(bool2.booleanValue());
            }
            Boolean bool3 = zzbnVar.zzi;
            if (bool3 != null) {
                jsonWriter.name("is_lat");
                jsonWriter.value(bool3.booleanValue());
            }
            Map<String, String> map = zzbnVar.zzj;
            if (!map.isEmpty()) {
                jsonWriter.name("stored_infos_map");
                jsonWriter.beginObject();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jsonWriter.name(entry.getKey());
                    jsonWriter.value(entry.getValue());
                }
                jsonWriter.endObject();
            }
            zzbt zzbtVar = zzbnVar.zzk;
            if (zzbtVar != null) {
                jsonWriter.name("screen_info");
                jsonWriter.beginObject();
                Integer num2 = zzbtVar.zza;
                if (num2 != null) {
                    jsonWriter.name("width");
                    jsonWriter.value(num2);
                }
                Integer num3 = zzbtVar.zzb;
                if (num3 != null) {
                    jsonWriter.name("height");
                    jsonWriter.value(num3);
                }
                Double d = zzbtVar.zzc;
                if (d != null) {
                    jsonWriter.name("density");
                    jsonWriter.value(d);
                }
                List<zzbw> list = zzbtVar.zzd;
                if (!list.isEmpty()) {
                    jsonWriter.name("screen_insets");
                    jsonWriter.beginArray();
                    for (zzbw zzbwVar : list) {
                        jsonWriter.beginObject();
                        Integer num4 = zzbwVar.zza;
                        if (num4 != null) {
                            jsonWriter.name("top");
                            jsonWriter.value(num4);
                        }
                        Integer num5 = zzbwVar.zzb;
                        if (num5 != null) {
                            jsonWriter.name(TtmlNode.LEFT);
                            jsonWriter.value(num5);
                        }
                        Integer num6 = zzbwVar.zzc;
                        if (num6 != null) {
                            jsonWriter.name(TtmlNode.RIGHT);
                            jsonWriter.value(num6);
                        }
                        Integer num7 = zzbwVar.zzd;
                        if (num7 != null) {
                            jsonWriter.name("bottom");
                            jsonWriter.value(num7);
                        }
                        jsonWriter.endObject();
                    }
                    jsonWriter.endArray();
                }
                jsonWriter.endObject();
            }
            zzbp zzbpVar = zzbnVar.zzl;
            if (zzbpVar != null) {
                jsonWriter.name("app_info");
                jsonWriter.beginObject();
                String str8 = zzbpVar.zza;
                if (str8 != null) {
                    jsonWriter.name("package_name");
                    jsonWriter.value(str8);
                }
                String str9 = zzbpVar.zzb;
                if (str9 != null) {
                    jsonWriter.name("publisher_display_name");
                    jsonWriter.value(str9);
                }
                String str10 = zzbpVar.zzc;
                if (str10 != null) {
                    jsonWriter.name(VersionTable.COLUMN_VERSION);
                    jsonWriter.value(str10);
                }
                jsonWriter.endObject();
            }
            zzbv zzbvVar = zzbnVar.zzm;
            if (zzbvVar != null) {
                jsonWriter.name("sdk_info");
                jsonWriter.beginObject();
                String str11 = zzbvVar.zza;
                if (str11 != null) {
                    jsonWriter.name(VersionTable.COLUMN_VERSION);
                    jsonWriter.value(str11);
                }
                jsonWriter.endObject();
            }
            List<zzbs> list2 = zzbnVar.zzn;
            if (!list2.isEmpty()) {
                jsonWriter.name("debug_params");
                jsonWriter.beginArray();
                for (zzbs zzbsVar : list2) {
                    zzbsVar.zza(jsonWriter);
                }
                jsonWriter.endArray();
            }
            jsonWriter.endObject();
            jsonWriter.close();
            outputStreamWriter.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                String headerField = httpURLConnection.getHeaderField("x-ump-using-header");
                if (headerField != null) {
                    zzby zza = zzby.zza(new JsonReader(new StringReader(headerField)));
                    zza.zzb = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
                    return zza;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                try {
                    bufferedReader.readLine();
                    JsonReader jsonReader = new JsonReader(bufferedReader);
                    zzby zza2 = zzby.zza(jsonReader);
                    jsonReader.close();
                    bufferedReader.close();
                    return zza2;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        zzcj.zza(th, th2);
                    }
                    throw th;
                }
            } else {
                String next = new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next();
                StringBuilder sb = new StringBuilder(String.valueOf(next).length() + 31);
                sb.append("Http error code - ");
                sb.append(responseCode);
                sb.append(".\n");
                sb.append(next);
                throw new IOException(sb.toString());
            }
        } catch (Throwable th3) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th4) {
                zzcj.zza(th3, th4);
            }
            throw th3;
        }
    }

    public final void zza(@Nullable final Activity activity, final ConsentRequestParameters consentRequestParameters, final ConsentInformation.OnConsentInfoUpdateSuccessListener onConsentInfoUpdateSuccessListener, final ConsentInformation.OnConsentInfoUpdateFailureListener onConsentInfoUpdateFailureListener) {
        this.zzd.execute(new Runnable(this, activity, consentRequestParameters, onConsentInfoUpdateSuccessListener, onConsentInfoUpdateFailureListener) { // from class: com.google.android.gms.internal.consent_sdk.zzs
            public final zzp zza;
            public final Activity zzb;
            public final ConsentRequestParameters zzc;
            public final ConsentInformation.OnConsentInfoUpdateSuccessListener zzd;
            public final ConsentInformation.OnConsentInfoUpdateFailureListener zze;

            {
                this.zza = this;
                this.zzb = activity;
                this.zzc = consentRequestParameters;
                this.zzd = onConsentInfoUpdateSuccessListener;
                this.zze = onConsentInfoUpdateFailureListener;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(this.zzb, this.zzc, this.zzd, this.zze);
            }
        });
    }

    @WorkerThread
    private final zzby zza(zzbn zzbnVar) throws zzk {
        try {
            return zzb(zzbnVar);
        } catch (SocketTimeoutException e) {
            throw new zzk(4, "The server timed out.", e);
        } catch (IOException e2) {
            throw new zzk(2, "Error making request.", e2);
        }
    }

    public final /* synthetic */ void zza(ConsentInformation.OnConsentInfoUpdateSuccessListener onConsentInfoUpdateSuccessListener) {
        Handler handler = this.zzc;
        onConsentInfoUpdateSuccessListener.getClass();
        handler.post(zzu.zza(onConsentInfoUpdateSuccessListener));
    }

    public final /* synthetic */ void zzb(Activity activity, ConsentRequestParameters consentRequestParameters, final ConsentInformation.OnConsentInfoUpdateSuccessListener onConsentInfoUpdateSuccessListener, final ConsentInformation.OnConsentInfoUpdateFailureListener onConsentInfoUpdateFailureListener) {
        try {
            ConsentDebugSettings consentDebugSettings = consentRequestParameters.getConsentDebugSettings();
            if (consentDebugSettings == null || !consentDebugSettings.isTestDevice()) {
                String zza = zzbz.zza(this.zza);
                StringBuilder sb = new StringBuilder(String.valueOf(zza).length() + 95);
                sb.append("Use new ConsentDebugSettings.Builder().addTestDeviceHashedId(\"");
                sb.append(zza);
                sb.append("\") to set this as a debug device.");
                sb.toString();
            }
            zzy zza2 = new zzaa(this.zzh, zza(this.zzg.zza(activity, consentRequestParameters))).zza();
            this.zze.zza(zza2.zza);
            this.zze.zzb(zza2.zzb);
            this.zzf.zza(zza2.zzc);
            this.zzi.zza().execute(new Runnable(this, onConsentInfoUpdateSuccessListener) { // from class: com.google.android.gms.internal.consent_sdk.zzr
                public final zzp zza;
                public final ConsentInformation.OnConsentInfoUpdateSuccessListener zzb;

                {
                    this.zza = this;
                    this.zzb = onConsentInfoUpdateSuccessListener;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza(this.zzb);
                }
            });
        } catch (zzk e) {
            this.zzc.post(new Runnable(onConsentInfoUpdateFailureListener, e) { // from class: com.google.android.gms.internal.consent_sdk.zzt
                public final ConsentInformation.OnConsentInfoUpdateFailureListener zza;
                public final zzk zzb;

                {
                    this.zza = onConsentInfoUpdateFailureListener;
                    this.zzb = e;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.onConsentInfoUpdateFailure(this.zzb.zza());
                }
            });
        } catch (RuntimeException e2) {
            String valueOf = String.valueOf(Log.getStackTraceString(e2));
            final zzk zzkVar = new zzk(1, valueOf.length() != 0 ? "Caught exception when trying to request consent info update: ".concat(valueOf) : new String("Caught exception when trying to request consent info update: "));
            this.zzc.post(new Runnable(onConsentInfoUpdateFailureListener, zzkVar) { // from class: com.google.android.gms.internal.consent_sdk.zzw
                public final ConsentInformation.OnConsentInfoUpdateFailureListener zza;
                public final zzk zzb;

                {
                    this.zza = onConsentInfoUpdateFailureListener;
                    this.zzb = zzkVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.onConsentInfoUpdateFailure(this.zzb.zza());
                }
            });
        }
    }
}
