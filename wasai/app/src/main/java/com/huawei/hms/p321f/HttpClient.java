package com.huawei.hms.p321f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.p290a.p291a.p292a.p297b.C3172c;
import com.huawei.p290a.p291a.p292a.p299c.C3175a;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.huawei.hms.f.e */
/* loaded from: classes.dex */
public abstract class HttpClient {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.io.OutputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.Map<java.lang.String, java.lang.String>, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* renamed from: a */
    public static String m9000a(Context context, String str, String str2, Map<String, String> map) {
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream3;
        HttpURLConnection httpURLConnection2;
        InputStream inputStream4;
        HttpURLConnection httpURLConnection3;
        InputStream inputStream5;
        HttpURLConnection httpURLConnection4;
        Object obj;
        Object obj2;
        if (str2 == 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        int i = -1;
        try {
            try {
                context = m8999a((Context) context, (String) str, (Map<String, String>) map, EnumC3272a.POST.m8997a());
                if (context == 0) {
                    C3175a.m9485a((OutputStream) null);
                    C3175a.m9486a((InputStream) null);
                    C3175a.m9486a((InputStream) null);
                    StreamUtil.m8962a((HttpURLConnection) context);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    return null;
                }
                try {
                    str = new BufferedOutputStream(context.getOutputStream());
                } catch (IOException unused) {
                    inputStream3 = null;
                    httpURLConnection2 = context;
                    str2 = inputStream3;
                    context = httpURLConnection2;
                    str = inputStream3;
                    inputStream = str2;
                    HMSLog.m7976c("PushHttpClient", "http execute encounter IOException - http code:" + i);
                    httpURLConnection = context;
                    outputStream = str;
                    inputStream2 = str2;
                    C3175a.m9485a(outputStream);
                    C3175a.m9486a(inputStream2);
                    C3175a.m9486a(inputStream);
                    StreamUtil.m8962a(httpURLConnection);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    return null;
                } catch (RuntimeException unused2) {
                    inputStream4 = null;
                    httpURLConnection3 = context;
                    str2 = inputStream4;
                    context = httpURLConnection3;
                    str = inputStream4;
                    inputStream = str2;
                    HMSLog.m7976c("PushHttpClient", "http execute encounter RuntimeException - http code:" + i);
                    httpURLConnection = context;
                    outputStream = str;
                    inputStream2 = str2;
                    C3175a.m9485a(outputStream);
                    C3175a.m9486a(inputStream2);
                    C3175a.m9486a(inputStream);
                    StreamUtil.m8962a(httpURLConnection);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    return null;
                } catch (Exception unused3) {
                    inputStream5 = null;
                    httpURLConnection4 = context;
                    str2 = inputStream5;
                    context = httpURLConnection4;
                    str = inputStream5;
                    inputStream = str2;
                    HMSLog.m7976c("PushHttpClient", "http execute encounter unknown exception - http code:" + i);
                    httpURLConnection = context;
                    outputStream = str;
                    inputStream2 = str2;
                    C3175a.m9485a(outputStream);
                    C3175a.m9486a(inputStream2);
                    C3175a.m9486a(inputStream);
                    StreamUtil.m8962a(httpURLConnection);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    obj = null;
                    obj2 = context;
                    map = obj;
                    context = obj2;
                    str = obj;
                    str2 = map;
                    C3175a.m9485a((OutputStream) str);
                    C3175a.m9486a((InputStream) str2);
                    C3175a.m9486a((InputStream) map);
                    StreamUtil.m8962a((HttpURLConnection) context);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    throw th;
                }
                try {
                    str.write(str2.getBytes("UTF-8"));
                    str.flush();
                    i = context.getResponseCode();
                    HMSLog.m7979a("PushHttpClient", "http post response code: " + i);
                    if (i >= 400) {
                        str2 = context.getErrorStream();
                    } else {
                        str2 = context.getInputStream();
                    }
                    try {
                        inputStream = new BufferedInputStream(str2);
                        try {
                            String a = StreamUtil.m8963a(inputStream);
                            C3175a.m9485a((OutputStream) str);
                            C3175a.m9486a((InputStream) str2);
                            C3175a.m9486a(inputStream);
                            StreamUtil.m8962a((HttpURLConnection) context);
                            HMSLog.m7977b("PushHttpClient", "close connection");
                            return a;
                        } catch (IOException unused4) {
                            HMSLog.m7976c("PushHttpClient", "http execute encounter IOException - http code:" + i);
                            httpURLConnection = context;
                            outputStream = str;
                            inputStream2 = str2;
                            C3175a.m9485a(outputStream);
                            C3175a.m9486a(inputStream2);
                            C3175a.m9486a(inputStream);
                            StreamUtil.m8962a(httpURLConnection);
                            HMSLog.m7977b("PushHttpClient", "close connection");
                            return null;
                        } catch (RuntimeException unused5) {
                            HMSLog.m7976c("PushHttpClient", "http execute encounter RuntimeException - http code:" + i);
                            httpURLConnection = context;
                            outputStream = str;
                            inputStream2 = str2;
                            C3175a.m9485a(outputStream);
                            C3175a.m9486a(inputStream2);
                            C3175a.m9486a(inputStream);
                            StreamUtil.m8962a(httpURLConnection);
                            HMSLog.m7977b("PushHttpClient", "close connection");
                            return null;
                        } catch (Exception unused6) {
                            HMSLog.m7976c("PushHttpClient", "http execute encounter unknown exception - http code:" + i);
                            httpURLConnection = context;
                            outputStream = str;
                            inputStream2 = str2;
                            C3175a.m9485a(outputStream);
                            C3175a.m9486a(inputStream2);
                            C3175a.m9486a(inputStream);
                            StreamUtil.m8962a(httpURLConnection);
                            HMSLog.m7977b("PushHttpClient", "close connection");
                            return null;
                        }
                    } catch (IOException unused7) {
                        inputStream = null;
                    } catch (RuntimeException unused8) {
                        inputStream = null;
                    } catch (Exception unused9) {
                        inputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        map = 0;
                        C3175a.m9485a((OutputStream) str);
                        C3175a.m9486a((InputStream) str2);
                        C3175a.m9486a((InputStream) map);
                        StreamUtil.m8962a((HttpURLConnection) context);
                        HMSLog.m7977b("PushHttpClient", "close connection");
                        throw th;
                    }
                } catch (IOException unused10) {
                    str2 = null;
                    context = context;
                    str = str;
                    inputStream = str2;
                    HMSLog.m7976c("PushHttpClient", "http execute encounter IOException - http code:" + i);
                    httpURLConnection = context;
                    outputStream = str;
                    inputStream2 = str2;
                    C3175a.m9485a(outputStream);
                    C3175a.m9486a(inputStream2);
                    C3175a.m9486a(inputStream);
                    StreamUtil.m8962a(httpURLConnection);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    return null;
                } catch (RuntimeException unused11) {
                    str2 = null;
                    context = context;
                    str = str;
                    inputStream = str2;
                    HMSLog.m7976c("PushHttpClient", "http execute encounter RuntimeException - http code:" + i);
                    httpURLConnection = context;
                    outputStream = str;
                    inputStream2 = str2;
                    C3175a.m9485a(outputStream);
                    C3175a.m9486a(inputStream2);
                    C3175a.m9486a(inputStream);
                    StreamUtil.m8962a(httpURLConnection);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    return null;
                } catch (Exception unused12) {
                    str2 = null;
                    context = context;
                    str = str;
                    inputStream = str2;
                    HMSLog.m7976c("PushHttpClient", "http execute encounter unknown exception - http code:" + i);
                    httpURLConnection = context;
                    outputStream = str;
                    inputStream2 = str2;
                    C3175a.m9485a(outputStream);
                    C3175a.m9486a(inputStream2);
                    C3175a.m9486a(inputStream);
                    StreamUtil.m8962a(httpURLConnection);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    map = 0;
                    context = context;
                    str = str;
                    str2 = map;
                    C3175a.m9485a((OutputStream) str);
                    C3175a.m9486a((InputStream) str2);
                    C3175a.m9486a((InputStream) map);
                    StreamUtil.m8962a((HttpURLConnection) context);
                    HMSLog.m7977b("PushHttpClient", "close connection");
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (IOException unused13) {
            httpURLConnection2 = null;
            inputStream3 = null;
        } catch (RuntimeException unused14) {
            httpURLConnection3 = null;
            inputStream4 = null;
        } catch (Exception unused15) {
            httpURLConnection4 = null;
            inputStream5 = null;
        } catch (Throwable th6) {
            th = th6;
            obj2 = null;
            obj = null;
        }
    }

    /* renamed from: a */
    private static HttpURLConnection m8999a(Context context, String str, Map<String, String> map, String str2) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        m8998a(context, httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Content-type", "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty(HttpConstants.Header.CONNECTION, "close");
        if (map == null || map.size() < 1) {
            return httpURLConnection;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null && !TextUtils.isEmpty(key)) {
                httpURLConnection.setRequestProperty(key, URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), "UTF-8"));
            }
        }
        return httpURLConnection;
    }

    /* renamed from: a */
    private static void m8998a(Context context, HttpURLConnection httpURLConnection) throws Exception {
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            C3172c cVar = null;
            try {
                cVar = C3172c.m9497a(context);
            } catch (IOException unused) {
                HMSLog.m7976c("PushHttpClient", "Get SocketFactory IO Exception.");
            } catch (IllegalAccessException unused2) {
                HMSLog.m7976c("PushHttpClient", "Get SocketFactory Illegal Access Exception.");
            } catch (IllegalArgumentException unused3) {
                HMSLog.m7976c("PushHttpClient", "Get SocketFactory Illegal Argument Exception.");
            } catch (KeyStoreException unused4) {
                HMSLog.m7976c("PushHttpClient", "Get SocketFactory Key Store exception.");
            } catch (NoSuchAlgorithmException unused5) {
                HMSLog.m7976c("PushHttpClient", "Get SocketFactory Algorithm Exception.");
            } catch (GeneralSecurityException unused6) {
                HMSLog.m7976c("PushHttpClient", "Get SocketFactory General Security Exception.");
            }
            if (cVar != null) {
                httpsURLConnection.setSSLSocketFactory(cVar);
                httpsURLConnection.setHostnameVerifier(C3172c.f15226b);
                return;
            }
            throw new Exception("No ssl socket factory set.");
        }
    }

    /* compiled from: HttpClient.java */
    /* renamed from: com.huawei.hms.f.e$a */
    /* loaded from: classes.dex */
    public enum EnumC3272a {
        GET("GET"),
        POST("POST");
        

        /* renamed from: c */
        private String f15637c;

        EnumC3272a(String str) {
            this.f15637c = str;
        }

        /* renamed from: a */
        public String m8997a() {
            return this.f15637c;
        }
    }
}
