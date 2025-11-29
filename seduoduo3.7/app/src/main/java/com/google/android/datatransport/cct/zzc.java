package com.google.android.datatransport.cct;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.annotation.Nullable;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.cct.p336a.zzo;
import com.google.android.datatransport.cct.p336a.zzp;
import com.google.android.datatransport.cct.p336a.zzq;
import com.google.android.datatransport.cct.p336a.zzr;
import com.google.android.datatransport.cct.p336a.zzs;
import com.google.android.datatransport.cct.p336a.zzt;
import com.google.android.datatransport.cct.p336a.zzu;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.retries.Retries;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.tencent.smtt.sdk.TbsListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public final class zzc implements TransportBackend {

    /* renamed from: b */
    public final ConnectivityManager f13431b;

    /* renamed from: d */
    public final Clock f13433d;

    /* renamed from: e */
    public final Clock f13434e;

    /* renamed from: a */
    public final DataEncoder f13430a = new JsonDataEncoderBuilder().m15649a(com.google.android.datatransport.cct.p336a.zzb.f13314a).m15642a(true).m15650a();

    /* renamed from: c */
    public final URL f13432c = m31095a(CCTDestination.f13306a);

    /* renamed from: f */
    public final int f13435f = 40000;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class zza {

        /* renamed from: a */
        public final URL f13436a;

        /* renamed from: b */
        public final zzo f13437b;
        @Nullable

        /* renamed from: c */
        public final String f13438c;

        public zza(URL url, zzo zzoVar, @Nullable String str) {
            this.f13436a = url;
            this.f13437b = zzoVar;
            this.f13438c = str;
        }

        /* renamed from: a */
        public zza m31094a(URL url) {
            return new zza(url, this.f13437b, this.f13438c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class zzb {

        /* renamed from: a */
        public final int f13439a;
        @Nullable

        /* renamed from: b */
        public final URL f13440b;

        /* renamed from: c */
        public final long f13441c;

        public zzb(int i, @Nullable URL url, long j) {
            this.f13439a = i;
            this.f13440b = url;
            this.f13441c = j;
        }
    }

    public zzc(Context context, Clock clock, Clock clock2) {
        this.f13431b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f13433d = clock2;
        this.f13434e = clock;
    }

    @Override // com.google.android.datatransport.runtime.backends.TransportBackend
    /* renamed from: a */
    public EventInternal mo31001a(EventInternal eventInternal) {
        int i;
        int i2;
        NetworkInfo activeNetworkInfo = this.f13431b.getActiveNetworkInfo();
        EventInternal.Builder a = eventInternal.m31076i().m31070a("sdk-version", Build.VERSION.SDK_INT).m31068a("model", Build.MODEL).m31068a("hardware", Build.HARDWARE).m31068a(ServiceManagerNative.DEVICE, Build.DEVICE).m31068a("product", Build.PRODUCT).m31068a("os-uild", Build.ID).m31068a("manufacturer", Build.MANUFACTURER).m31068a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        EventInternal.Builder a2 = a.m31069a("tz-offset", TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000);
        if (activeNetworkInfo == null) {
            i = zzt.zzc.f13418s.m31101b();
        } else {
            i = activeNetworkInfo.getType();
        }
        EventInternal.Builder a3 = a2.m31070a("net-type", i);
        if (activeNetworkInfo == null) {
            i2 = zzt.zzb.f13377a.m31103b();
        } else {
            i2 = activeNetworkInfo.getSubtype();
            if (i2 == -1) {
                i2 = zzt.zzb.f13397u.m31103b();
            } else if (zzt.zzb.m31104a(i2) == null) {
                i2 = 0;
            }
        }
        return a3.m31070a("mobile-subtype", i2).mo31075a();
    }

    @Override // com.google.android.datatransport.runtime.backends.TransportBackend
    /* renamed from: a */
    public BackendResponse mo31000a(BackendRequest backendRequest) {
        zzq.zza a;
        HashMap hashMap = new HashMap();
        for (EventInternal eventInternal : backendRequest.mo31024b()) {
            String g = eventInternal.mo31078g();
            if (!hashMap.containsKey(g)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(eventInternal);
                hashMap.put(g, arrayList);
            } else {
                ((List) hashMap.get(g)).add(eventInternal);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            EventInternal eventInternal2 = (EventInternal) ((List) entry.getValue()).get(0);
            zzr.zza a2 = zzr.m31130a().mo31118a(zzu.f13421a).mo31120a(this.f13434e.mo30823a()).mo31114b(this.f13433d.mo30823a()).mo31119a(zzp.m31151a().mo31146a(zzp.zzb.f13376b).mo31147a(com.google.android.datatransport.cct.p336a.zza.m31173a().mo31163a(Integer.valueOf(eventInternal2.m31084b("sdk-version"))).mo31158e(eventInternal2.m31086a("model")).mo31160c(eventInternal2.m31086a("hardware")).mo31162a(eventInternal2.m31086a(ServiceManagerNative.DEVICE)).mo31156g(eventInternal2.m31086a("product")).mo31157f(eventInternal2.m31086a("os-uild")).mo31159d(eventInternal2.m31086a("manufacturer")).mo31161b(eventInternal2.m31086a("fingerprint")).mo31164a()).mo31148a());
            try {
                a2.m31121a(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                a2.m31113b((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (EventInternal eventInternal3 : (List) entry.getValue()) {
                EncodedPayload d = eventInternal3.mo31081d();
                Encoding b = d.m31088b();
                if (b.equals(Encoding.m31182a("proto"))) {
                    a = zzq.m31143a(d.m31089a());
                } else if (b.equals(Encoding.m31182a("json"))) {
                    a = zzq.m31144a(new String(d.m31089a(), Charset.forName("UTF-8")));
                } else {
                    Logging.m30994b("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", b);
                }
                a.mo31135a(eventInternal3.mo31080e()).mo31132b(eventInternal3.mo31077h()).mo31131c(eventInternal3.m31082c("tz-offset")).mo31134a(zzt.m31110a().mo31105a(zzt.zzc.m31102a(eventInternal3.m31084b("net-type"))).mo31106a(zzt.zzb.m31104a(eventInternal3.m31084b("mobile-subtype"))).mo31107a());
                if (eventInternal3.mo31083c() != null) {
                    a.mo31133a(eventInternal3.mo31083c());
                }
                arrayList3.add(a.mo31136a());
            }
            a2.mo31115a(arrayList3);
            arrayList2.add(a2.mo31122a());
        }
        zzo a3 = zzo.m31152a(arrayList2);
        String str = null;
        URL url = this.f13432c;
        if (backendRequest.mo31023c() != null) {
            try {
                CCTDestination a4 = CCTDestination.m31177a(backendRequest.mo31023c());
                if (a4.m31175c() != null) {
                    str = a4.m31175c();
                }
                if (a4.m31174d() != null) {
                    url = m31095a(a4.m31174d());
                }
            } catch (IllegalArgumentException unused2) {
                return BackendResponse.m31019a();
            }
        }
        try {
            zzb zzbVar = (zzb) Retries.m30993a(5, new zza(url, a3, str), com.google.android.datatransport.cct.zza.m31100a(this), com.google.android.datatransport.cct.zzb.m31099a());
            if (zzbVar.f13439a == 200) {
                return BackendResponse.m31018a(zzbVar.f13441c);
            }
            int i = zzbVar.f13439a;
            if (i < 500 && i != 404) {
                return BackendResponse.m31019a();
            }
            return BackendResponse.m31015d();
        } catch (IOException e) {
            Logging.m30996a("CctTransportBackend", "Could not make request to the backend", (Throwable) e);
            return BackendResponse.m31015d();
        }
    }

    /* renamed from: a */
    public static URL m31095a(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    /* renamed from: a */
    public final zzb m31098a(zza zzaVar) throws IOException {
        Throwable e;
        Throwable e2;
        Logging.m30997a("CctTransportBackend", "Making request to: %s", zzaVar.f13436a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) zzaVar.f13436a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f13435f);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "2.3.1"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = zzaVar.f13438c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                this.f13430a.mo15634a(zzaVar.f13437b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Logging.m30998a("CctTransportBackend", "Status Code: " + responseCode);
                Logging.m30998a("CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                Logging.m30998a("CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                    return new zzb(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                }
                if (responseCode != 200) {
                    return new zzb(responseCode, null, 0L);
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                    zzb zzbVar = new zzb(responseCode, null, zzs.m31111a(new BufferedReader(new InputStreamReader(gZIPInputStream))).mo31112a());
                    if (gZIPInputStream != null) {
                        gZIPInputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return zzbVar;
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused2) {
                    }
                }
                throw th2;
            }
        } catch (EncodingException e3) {
            e2 = e3;
            Logging.m30996a("CctTransportBackend", "Couldn't encode request, returning with 400", e2);
            return new zzb(TbsListener.ErrorCode.INFO_CODE_BASE, null, 0L);
        } catch (ConnectException e4) {
            e = e4;
            Logging.m30996a("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new zzb(TbsListener.ErrorCode.INFO_CODE_MINIQB, null, 0L);
        } catch (UnknownHostException e5) {
            e = e5;
            Logging.m30996a("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new zzb(TbsListener.ErrorCode.INFO_CODE_MINIQB, null, 0L);
        } catch (IOException e6) {
            e2 = e6;
            Logging.m30996a("CctTransportBackend", "Couldn't encode request, returning with 400", e2);
            return new zzb(TbsListener.ErrorCode.INFO_CODE_BASE, null, 0L);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ zza m31097a(zza zzaVar, zzb zzbVar) {
        URL url = zzbVar.f13440b;
        if (url == null) {
            return null;
        }
        Logging.m30997a("CctTransportBackend", "Following redirect to: %s", url);
        return zzaVar.m31094a(zzbVar.f13440b);
    }
}
