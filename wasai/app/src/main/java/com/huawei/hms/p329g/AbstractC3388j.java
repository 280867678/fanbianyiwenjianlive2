package com.huawei.hms.p329g;

import android.text.TextUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Map;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* renamed from: com.huawei.hms.g.j */
/* loaded from: classes.dex */
public abstract class AbstractC3388j {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.hms.g.j$a */
    /* loaded from: classes.dex */
    public static class C3389a extends Exception {
        C3389a(String str) {
            super(str);
        }
    }

    /* renamed from: a */
    public static C3390k m8400a(String str, byte[] bArr, Map<String, String> map) {
        return m8399a(str, bArr, map, "POST");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map<java.lang.String, java.lang.String>, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.io.OutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: a */
    public static C3390k m8399a(String str, byte[] bArr, Map<String, String> map, String str2) {
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        if (TextUtils.isEmpty(str)) {
            return new C3390k(-100, "");
        }
        int i = -102;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                str = m8401a((String) str, bArr.length, (Map<String, String>) map, str2);
                try {
                    if (str == 0) {
                        C3390k kVar = new C3390k(-101, "");
                        C3329ac.m8723a((Closeable) null);
                        C3329ac.m8723a((Closeable) null);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar;
                    }
                    map = str.getOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(map);
                    } catch (C3389a unused) {
                    } catch (SecurityException unused2) {
                    } catch (ConnectException unused3) {
                    } catch (UnknownHostException unused4) {
                    } catch (SSLHandshakeException unused5) {
                    } catch (SSLPeerUnverifiedException unused6) {
                    } catch (IOException unused7) {
                    }
                    try {
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.flush();
                        i = str.getResponseCode();
                        C3390k kVar2 = new C3390k(i, m8397b(str));
                        C3329ac.m8723a((Closeable) bufferedOutputStream);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar2;
                    } catch (C3389a unused8) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C3385g.m8413c("HttpClient", "PostRequest(byte[]): No ssl socket factory set!");
                        C3390k kVar3 = new C3390k(-101, "");
                        C3329ac.m8723a((Closeable) bufferedOutputStream2);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar3;
                    } catch (SecurityException unused9) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C3385g.m8413c("HttpClient", "SecurityException with HttpClient. Please check INTERNET permission.");
                        C3390k kVar4 = new C3390k(i, "");
                        C3329ac.m8723a((Closeable) bufferedOutputStream2);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar4;
                    } catch (ConnectException unused10) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C3385g.m8413c("HttpClient", "Network is unreachable or Connection refused");
                        C3390k kVar5 = new C3390k(i, "");
                        C3329ac.m8723a((Closeable) bufferedOutputStream2);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar5;
                    } catch (UnknownHostException unused11) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C3385g.m8413c("HttpClient", "No address associated with hostname or No network");
                        C3390k kVar6 = new C3390k(i, "");
                        C3329ac.m8723a((Closeable) bufferedOutputStream2);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar6;
                    } catch (SSLHandshakeException unused12) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C3385g.m8413c("HttpClient", "Chain validation failed,Certificate expired");
                        C3390k kVar7 = new C3390k(i, "");
                        C3329ac.m8723a((Closeable) bufferedOutputStream2);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar7;
                    } catch (SSLPeerUnverifiedException unused13) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C3385g.m8413c("HttpClient", "Certificate has not been verified,Request is restricted!");
                        C3390k kVar8 = new C3390k(i, "");
                        C3329ac.m8723a((Closeable) bufferedOutputStream2);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar8;
                    } catch (IOException unused14) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C3385g.m8413c("HttpClient", "events PostRequest(byte[]): IOException occurred.");
                        C3390k kVar9 = new C3390k(i, "");
                        C3329ac.m8723a((Closeable) bufferedOutputStream2);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        return kVar9;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream2 = bufferedOutputStream;
                        C3329ac.m8723a((Closeable) bufferedOutputStream2);
                        C3329ac.m8723a((Closeable) map);
                        if (str != 0) {
                            C3329ac.m8718a((HttpURLConnection) str);
                        }
                        throw th;
                    }
                } catch (C3389a unused15) {
                    map = 0;
                } catch (SecurityException unused16) {
                    map = 0;
                } catch (ConnectException unused17) {
                    map = 0;
                } catch (UnknownHostException unused18) {
                    map = 0;
                } catch (SSLHandshakeException unused19) {
                    map = 0;
                } catch (SSLPeerUnverifiedException unused20) {
                    map = 0;
                } catch (IOException unused21) {
                    map = 0;
                } catch (Throwable th3) {
                    th = th3;
                    map = 0;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (C3389a unused22) {
            str = 0;
            map = 0;
        } catch (SecurityException unused23) {
            str = 0;
            map = 0;
        } catch (ConnectException unused24) {
            str = 0;
            map = 0;
        } catch (UnknownHostException unused25) {
            str = 0;
            map = 0;
        } catch (SSLHandshakeException unused26) {
            str = 0;
            map = 0;
        } catch (SSLPeerUnverifiedException unused27) {
            str = 0;
            map = 0;
        } catch (IOException unused28) {
            str = 0;
            map = 0;
        } catch (Throwable th5) {
            th = th5;
            str = 0;
            map = 0;
        }
    }

    /* renamed from: a */
    private static HttpURLConnection m8401a(String str, int i, Map<String, String> map, String str2) {
        if (TextUtils.isEmpty(str)) {
            C3385g.m8411d("HttpClient", "CreateConnection: invalid urlPath.");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        m8398a(httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty(HttpConstants.Header.CONTENT_TYPE, "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty(HttpConstants.Header.CONTENT_LENGTH, String.valueOf(i));
        httpURLConnection.setRequestProperty(HttpConstants.Header.CONNECTION, "close");
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    httpURLConnection.setRequestProperty(key, entry.getValue());
                }
            }
        }
        return httpURLConnection;
    }

    /* renamed from: a */
    private static void m8398a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            SocketFactory a = C3387i.m8407a(AbstractC3328ab.m8724j());
            if (a == null || !(a instanceof SSLSocketFactory)) {
                throw new C3389a("No ssl socket factory set");
            }
            httpsURLConnection.setSSLSocketFactory((SSLSocketFactory) a);
            httpsURLConnection.setHostnameVerifier(new StrictHostnameVerifier());
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    private static String m8397b(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = httpURLConnection.getInputStream();
                String a = C3329ac.m8720a(inputStream);
                C3329ac.m8723a((Closeable) inputStream);
                return a;
            } catch (IOException unused) {
                int responseCode = httpURLConnection.getResponseCode();
                C3385g.m8413c("HttpClient", "When Response Content From Connection inputStream operation exception! " + responseCode);
                C3329ac.m8723a((Closeable) inputStream);
                return "";
            }
        } catch (Throwable th) {
            C3329ac.m8723a((Closeable) inputStream);
            throw th;
        }
    }
}
