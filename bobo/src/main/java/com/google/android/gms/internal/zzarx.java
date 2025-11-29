package com.google.android.gms.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.amazonaws.services.s3.Headers;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.zzbq;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlin.text.Typography;
import org.objectweb.asm.signature.SignatureVisitor;

/* access modifiers changed from: package-private */
public final class zzarx extends zzaqa {
    private static final byte[] zzdyj = ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE.getBytes();
    private final String zzczb = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleAnalytics", zzaqb.VERSION, Build.VERSION.RELEASE, zzasl.zza(Locale.getDefault()), Build.MODEL, Build.ID);
    private final zzash zzdyi;

    zzarx(zzaqc zzaqc) {
        super(zzaqc);
        this.zzdyi = new zzash(zzaqc.zzws());
    }

    private final int zza(URL url) {
        zzbq.checkNotNull(url);
        zzb("GET request", url);
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection zzb = zzb(url);
            zzb.connect();
            zzb(zzb);
            int responseCode = zzb.getResponseCode();
            if (responseCode == 200) {
                zzwx().zzwq();
            }
            zzb("GET status", Integer.valueOf(responseCode));
            if (zzb != null) {
                zzb.disconnect();
            }
            return responseCode;
        } catch (IOException e) {
            zzd("Network GET connection error", e);
            if (0 == 0) {
                return 0;
            }
            httpURLConnection.disconnect();
            return 0;
        } catch (Throwable th) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0079 A[SYNTHETIC, Splitter:B:29:0x0079] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008b A[SYNTHETIC, Splitter:B:37:0x008b] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    private final int zza(URL url, byte[] bArr) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        IOException e;
        zzbq.checkNotNull(url);
        zzbq.checkNotNull(bArr);
        zzb("POST bytes, url", Integer.valueOf(bArr.length), url);
        if (zzpz()) {
            zza("Post payload\n", new String(bArr));
        }
        OutputStream outputStream = null;
        try {
            getContext().getPackageName();
            httpURLConnection = zzb(url);
            try {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream2 = httpURLConnection.getOutputStream();
                outputStream2.write(bArr);
                zzb(httpURLConnection);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    zzwx().zzwq();
                }
                zzb("POST status", Integer.valueOf(responseCode));
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException e2) {
                        zze("Error closing http post connection output stream", e2);
                    }
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return responseCode;
            } catch (IOException e3) {
                e = e3;
                try {
                    zzd("Network POST connection error", e);
                    if (0 != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e4) {
                            zze("Error closing http post connection output stream", e4);
                        }
                    }
                    if (httpURLConnection != null) {
                        return 0;
                    }
                    httpURLConnection.disconnect();
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            outputStream.close();
                        } catch (IOException e5) {
                            zze("Error closing http post connection output stream", e5);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            }
        } catch (IOException e6) {
            e = e6;
            httpURLConnection = null;
            zzd("Network POST connection error", e);
            if (0 != 0) {
            }
            if (httpURLConnection != null) {
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            if (0 != 0) {
            }
            if (httpURLConnection != null) {
            }
            throw th;
        }
    }

    private static void zza(StringBuilder sb, String str, String str2) throws UnsupportedEncodingException {
        if (sb.length() != 0) {
            sb.append(Typography.amp);
        }
        sb.append(URLEncoder.encode(str, "UTF-8"));
        sb.append(SignatureVisitor.INSTANCEOF);
        sb.append(URLEncoder.encode(str2, "UTF-8"));
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d6 A[SYNTHETIC, Splitter:B:41:0x00d6] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00e8 A[SYNTHETIC, Splitter:B:49:0x00e8] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    private final int zzb(URL url, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        IOException e;
        zzbq.checkNotNull(url);
        zzbq.checkNotNull(bArr);
        OutputStream outputStream = null;
        try {
            getContext().getPackageName();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            zza("POST compressed size, ratio %, url", Integer.valueOf(byteArray.length), Long.valueOf((((long) byteArray.length) * 100) / ((long) bArr.length)), url);
            if (byteArray.length > bArr.length) {
                zzc("Compressed payload is larger then uncompressed. compressed, uncompressed", Integer.valueOf(byteArray.length), Integer.valueOf(bArr.length));
            }
            if (zzpz()) {
                String str = new String(bArr);
                zza("Post payload", str.length() != 0 ? ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE.concat(str) : new String(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE));
            }
            HttpURLConnection zzb = zzb(url);
            try {
                zzb.setDoOutput(true);
                zzb.addRequestProperty(Headers.CONTENT_ENCODING, "gzip");
                zzb.setFixedLengthStreamingMode(byteArray.length);
                zzb.connect();
                OutputStream outputStream2 = zzb.getOutputStream();
                try {
                    outputStream2.write(byteArray);
                    outputStream2.close();
                    zzb(zzb);
                    int responseCode = zzb.getResponseCode();
                    if (responseCode == 200) {
                        zzwx().zzwq();
                    }
                    zzb("POST status", Integer.valueOf(responseCode));
                    if (zzb != null) {
                        zzb.disconnect();
                    }
                    return responseCode;
                } catch (IOException e2) {
                    httpURLConnection = zzb;
                    e = e2;
                    outputStream = outputStream2;
                    try {
                        zzd("Network compressed POST connection error", e);
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e3) {
                                zze("Error closing http compressed post connection output stream", e3);
                            }
                        }
                        if (httpURLConnection == null) {
                            return 0;
                        }
                        httpURLConnection.disconnect();
                        return 0;
                    } catch (Throwable th2) {
                        th = th2;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e4) {
                                zze("Error closing http compressed post connection output stream", e4);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    httpURLConnection = zzb;
                    th = th3;
                    outputStream = outputStream2;
                    if (outputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            } catch (IOException e5) {
                httpURLConnection = zzb;
                e = e5;
                zzd("Network compressed POST connection error", e);
                if (outputStream != null) {
                }
                if (httpURLConnection == null) {
                }
            } catch (Throwable th4) {
                httpURLConnection = zzb;
                th = th4;
                if (outputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            httpURLConnection = null;
            zzd("Network compressed POST connection error", e);
            if (outputStream != null) {
            }
            if (httpURLConnection == null) {
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
            if (outputStream != null) {
            }
            if (httpURLConnection != null) {
            }
            throw th;
        }
    }

    private final HttpURLConnection zzb(URL url) throws IOException {
        URLConnection openConnection = url.openConnection();
        if (openConnection instanceof HttpURLConnection) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setConnectTimeout(zzarl.zzdxa.get().intValue());
            httpURLConnection.setReadTimeout(zzarl.zzdxb.get().intValue());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("User-Agent", this.zzczb);
            httpURLConnection.setDoInput(true);
            return httpURLConnection;
        }
        throw new IOException("Failed to obtain http connection");
    }

    private final URL zzb(zzarq zzarq, String str) {
        String str2;
        StringBuilder sb;
        String str3;
        if (zzarq.zzzk()) {
            str2 = zzard.zzyw();
            str3 = zzard.zzyy();
            sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str3).length() + String.valueOf(str).length());
        } else {
            str2 = zzard.zzyx();
            str3 = zzard.zzyy();
            sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str3).length() + String.valueOf(str).length());
        }
        sb.append(str2);
        sb.append(str3);
        sb.append("?");
        sb.append(str);
        try {
            return new URL(sb.toString());
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0021 A[SYNTHETIC, Splitter:B:18:0x0021] */
    private final void zzb(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream;
        Throwable th;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                do {
                } while (inputStream.read(new byte[1024]) > 0);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                        zze("Error closing http connection input stream", e);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        zze("Error closing http connection input stream", e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            if (inputStream != null) {
            }
            throw th;
        }
    }

    private final URL zzd(zzarq zzarq) {
        String str;
        String valueOf;
        String valueOf2;
        String str2;
        if (zzarq.zzzk()) {
            valueOf = String.valueOf(zzard.zzyw());
            valueOf2 = String.valueOf(zzard.zzyy());
            if (valueOf2.length() == 0) {
                str2 = new String(valueOf);
                str = str2;
                return new URL(str);
            }
        } else {
            valueOf = String.valueOf(zzard.zzyx());
            valueOf2 = String.valueOf(zzard.zzyy());
            if (valueOf2.length() == 0) {
                str2 = new String(valueOf);
                str = str2;
                return new URL(str);
            }
        }
        str = valueOf.concat(valueOf2);
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0057, code lost:
        if (zza(r2) == 200) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0090, code lost:
        if (zza(r5, r2) == 200) goto L_0x0092;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a9 A[EDGE_INSN: B:32:0x00a9->B:30:0x00a9 ?: BREAK  , SYNTHETIC] */
    private final List<Long> zzv(List<zzarq> list) {
        String str;
        zzarv zzwt;
        String str2;
        ArrayList arrayList = new ArrayList(list.size());
        for (zzarq zzarq : list) {
            zzbq.checkNotNull(zzarq);
            boolean z = true;
            String zza = zza(zzarq, !zzarq.zzzk());
            if (zza != null) {
                if (zza.length() <= zzarl.zzdwq.get().intValue()) {
                    URL zzb = zzb(zzarq, zza);
                    if (zzb == null) {
                        str = "Failed to build collect GET endpoint url";
                    }
                } else {
                    String zza2 = zza(zzarq, false);
                    if (zza2 == null) {
                        zzwt = zzwt();
                        str2 = "Error formatting hit for POST upload";
                    } else {
                        byte[] bytes = zza2.getBytes();
                        if (bytes.length > zzarl.zzdwv.get().intValue()) {
                            zzwt = zzwt();
                            str2 = "Hit payload exceeds size limit";
                        } else {
                            URL zzd = zzd(zzarq);
                            if (zzd == null) {
                                str = "Failed to build collect POST endpoint url";
                            }
                        }
                    }
                }
                zzdy(str);
                z = false;
                if (z) {
                    break;
                }
                arrayList.add(Long.valueOf(zzarq.zzzh()));
                if (arrayList.size() >= zzard.zzyu()) {
                    break;
                }
            } else {
                zzwt = zzwt();
                str2 = "Error formatting hit for upload";
            }
            zzwt.zza(zzarq, str2);
            if (z) {
            }
        }
        return arrayList;
    }

    private final URL zzzt() {
        String valueOf = String.valueOf(zzard.zzyw());
        String valueOf2 = String.valueOf(zzarl.zzdwp.get());
        try {
            return new URL(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public final String zza(zzarq zzarq, boolean z) {
        zzbq.checkNotNull(zzarq);
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : zzarq.zzjh().entrySet()) {
                String key = entry.getKey();
                if (!"ht".equals(key) && !"qt".equals(key) && !"AppUID".equals(key) && !"z".equals(key) && !"_gmsv".equals(key)) {
                    zza(sb, key, entry.getValue());
                }
            }
            zza(sb, "ht", String.valueOf(zzarq.zzzi()));
            zza(sb, "qt", String.valueOf(zzws().currentTimeMillis() - zzarq.zzzi()));
            if (z) {
                long zzzl = zzarq.zzzl();
                zza(sb, "z", zzzl != 0 ? String.valueOf(zzzl) : String.valueOf(zzarq.zzzh()));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            zze("Failed to encode name or value", e);
            return null;
        }
    }

    public final List<Long> zzu(List<zzarq> list) {
        boolean z;
        zzj.zzve();
        zzxf();
        zzbq.checkNotNull(list);
        boolean z2 = false;
        if (zzwu().zzyz().isEmpty() || !this.zzdyi.zzu(((long) zzarl.zzdwy.get().intValue()) * 1000)) {
            z = false;
        } else {
            z = zzaqt.zzed(zzarl.zzdwr.get()) != zzaqt.NONE;
            if (zzaqz.zzee(zzarl.zzdws.get()) == zzaqz.GZIP) {
                z2 = true;
            }
        }
        if (!z) {
            return zzv(list);
        }
        zzbq.checkArgument(!list.isEmpty());
        zza("Uploading batched hits. compression, count", Boolean.valueOf(z2), Integer.valueOf(list.size()));
        zzary zzary = new zzary(this);
        ArrayList arrayList = new ArrayList();
        for (zzarq zzarq : list) {
            if (!zzary.zze(zzarq)) {
                break;
            }
            arrayList.add(Long.valueOf(zzarq.zzzh()));
        }
        if (zzary.zzzv() == 0) {
            return arrayList;
        }
        URL zzzt = zzzt();
        if (zzzt == null) {
            zzdy("Failed to build batching endpoint url");
        } else {
            int zzb = z2 ? zzb(zzzt, zzary.getPayload()) : zza(zzzt, zzary.getPayload());
            if (200 == zzb) {
                zza("Batched upload completed. Hits batched", Integer.valueOf(zzary.zzzv()));
                return arrayList;
            }
            zza("Network error uploading hits. status code", Integer.valueOf(zzb));
            if (zzwu().zzyz().contains(Integer.valueOf(zzb))) {
                zzdx("Server instructed the client to stop batching");
                this.zzdyi.start();
            }
        }
        return Collections.emptyList();
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        zza("Network initialized. User agent", this.zzczb);
    }

    public final boolean zzzs() {
        NetworkInfo networkInfo;
        zzj.zzve();
        zzxf();
        try {
            networkInfo = ((ConnectivityManager) getContext().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        zzdu("No network connectivity");
        return false;
    }
}
