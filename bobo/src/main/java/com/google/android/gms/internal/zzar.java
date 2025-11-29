package com.google.android.gms.internal;

import com.liulishuo.okdownload.core.Util;
import com.microsoft.appcenter.http.DefaultHttpClient;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

public final class zzar extends zzah {
    private final zzas zzch;
    private final SSLSocketFactory zzci;

    public zzar() {
        this(null);
    }

    private zzar(zzas zzas) {
        this(null, null);
    }

    private zzar(zzas zzas, SSLSocketFactory sSLSocketFactory) {
        this.zzch = null;
        this.zzci = null;
    }

    private static InputStream zza(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    private static void zza(HttpURLConnection httpURLConnection, zzr<?> zzr) throws IOException, zza {
        byte[] zzf = zzr.zzf();
        if (zzf != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.addRequestProperty("Content-Type", "UTF-8".length() != 0 ? "application/x-www-form-urlencoded; charset=".concat("UTF-8") : new String("application/x-www-form-urlencoded; charset="));
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.write(zzf);
            dataOutputStream.close();
        }
    }

    private static List<zzl> zzc(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String str : entry.getValue()) {
                    arrayList.add(new zzl(entry.getKey(), str));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00fa  */
    @Override // com.google.android.gms.internal.zzah
    public final zzap zza(zzr<?> zzr, Map<String, String> map) throws IOException, zza {
        String str;
        int responseCode;
        String str2;
        String str3;
        String url = zzr.getUrl();
        HashMap hashMap = new HashMap();
        hashMap.putAll(zzr.getHeaders());
        hashMap.putAll(map);
        zzas zzas = this.zzch;
        if (zzas != null) {
            str = zzas.zzg(url);
            if (str == null) {
                String valueOf = String.valueOf(url);
                throw new IOException(valueOf.length() != 0 ? "URL blocked by rewriter: ".concat(valueOf) : new String("URL blocked by rewriter: "));
            }
        } else {
            str = url;
        }
        URL url2 = new URL(str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int zzh = zzr.zzh();
        httpURLConnection.setConnectTimeout(zzh);
        httpURLConnection.setReadTimeout(zzh);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        "https".equals(url2.getProtocol());
        for (String str4 : hashMap.keySet()) {
            httpURLConnection.addRequestProperty(str4, (String) hashMap.get(str4));
        }
        switch (zzr.getMethod()) {
            case -1:
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                    if (!(zzr.getMethod() == 4 || ((100 <= responseCode && responseCode < 200) || responseCode == 204 || responseCode == 304))) {
                        z = true;
                    }
                    return !z ? new zzap(responseCode, zzc(httpURLConnection.getHeaderFields())) : new zzap(responseCode, zzc(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), zza(httpURLConnection));
                }
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            case 0:
                str2 = DefaultHttpClient.METHOD_GET;
                httpURLConnection.setRequestMethod(str2);
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                }
                break;
            case 1:
                str3 = DefaultHttpClient.METHOD_POST;
                httpURLConnection.setRequestMethod(str3);
                zza(httpURLConnection, zzr);
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                }
                break;
            case 2:
                str3 = "PUT";
                httpURLConnection.setRequestMethod(str3);
                zza(httpURLConnection, zzr);
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                }
                break;
            case 3:
                str2 = "DELETE";
                httpURLConnection.setRequestMethod(str2);
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                }
                break;
            case 4:
                str2 = Util.METHOD_HEAD;
                httpURLConnection.setRequestMethod(str2);
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                }
                break;
            case 5:
                str2 = "OPTIONS";
                httpURLConnection.setRequestMethod(str2);
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                }
                break;
            case 6:
                str2 = "TRACE";
                httpURLConnection.setRequestMethod(str2);
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                }
                break;
            case 7:
                str3 = "PATCH";
                httpURLConnection.setRequestMethod(str3);
                zza(httpURLConnection, zzr);
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != -1) {
                }
                break;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }
}
