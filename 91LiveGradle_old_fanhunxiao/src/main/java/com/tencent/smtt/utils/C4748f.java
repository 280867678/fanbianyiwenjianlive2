package com.tencent.smtt.utils;

import android.os.Build;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* renamed from: com.tencent.smtt.utils.f */
public class C4748f {

    /* renamed from: com.tencent.smtt.utils.f$a */
    public interface AbstractC4749a {
        /* renamed from: a */
        void mo51786a(int i);
    }

    /* renamed from: a */
    public static String m3057a(String str, Map<String, String> map, byte[] bArr, AbstractC4749a aVar, boolean z) {
        HttpURLConnection a;
        if (bArr == null || (a = m3060a(str, map)) == null) {
            return null;
        }
        if (z) {
            m3062a(a, bArr);
        } else {
            m3063b(a, bArr);
        }
        return m3059a(a, aVar, false);
    }

    /* renamed from: a */
    public static String m3058a(String str, byte[] bArr, AbstractC4749a aVar, boolean z) {
        String str2;
        if (z) {
            try {
                str2 = C4751h.m3075a().mo52629c();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } else {
            str2 = C4750g.m3065a().mo52625b();
        }
        String str3 = str + str2;
        if (z) {
            try {
                bArr = C4751h.m3075a().mo52627a(bArr);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            bArr = C4750g.m3065a().mo52624a(bArr);
        }
        if (bArr == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/x-www-form-urlencoded");
        hashMap.put("Content-Length", String.valueOf(bArr.length));
        HttpURLConnection a = m3060a(str3, hashMap);
        if (a == null) {
            return null;
        }
        m3063b(a, bArr);
        return m3059a(a, aVar, z);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v9, resolved type: java.io.ByteArrayOutputStream */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static String m3059a(HttpURLConnection httpURLConnection, AbstractC4749a aVar, boolean z) {
        InputStream inputStream;
        InputStream inputStream2;
        Throwable th;
        Closeable closeable;
        InputStream inputStream3;
        ByteArrayOutputStream byteArrayOutputStream;
        String str = null;
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (aVar != null) {
                aVar.mo51786a(responseCode);
            }
            if (responseCode == 200) {
                InputStream inputStream4 = httpURLConnection.getInputStream();
                String contentEncoding = httpURLConnection.getContentEncoding();
                inputStream3 = (contentEncoding == null || !contentEncoding.equalsIgnoreCase("gzip")) ? (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? inputStream4 : new InflaterInputStream(inputStream4, new Inflater(true)) : new GZIPInputStream(inputStream4);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Throwable th2) {
                    inputStream = null;
                    inputStream2 = inputStream3;
                    th = th2;
                    try {
                        th.printStackTrace();
                        return str;
                    } finally {
                        m3061a(inputStream2);
                        m3061a(inputStream);
                    }
                }
                try {
                    byte[] bArr = new byte[128];
                    while (true) {
                        int read = inputStream3.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    str = z ? new String(byteArrayOutputStream.toByteArray(), EncryptUtil.CHARSET) : new String(C4750g.m3065a().mo52626c(byteArrayOutputStream.toByteArray()));
                    closeable = byteArrayOutputStream;
                } catch (Throwable th3) {
                    inputStream2 = inputStream3;
                    th = th3;
                    inputStream = byteArrayOutputStream;
                    th.printStackTrace();
                    return str;
                }
            } else {
                inputStream3 = null;
                closeable = null;
            }
            m3061a(inputStream3);
            m3061a(closeable);
        } catch (Throwable th4) {
            th = th4;
            inputStream2 = null;
            inputStream = inputStream2;
            th.printStackTrace();
            return str;
        }
        return str;
    }

    /* renamed from: a */
    private static HttpURLConnection m3060a(String str, Map<String, String> map) {
        Exception e;
        String str2;
        String str3;
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setDoInput(true);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setConnectTimeout(20000);
                if (Build.VERSION.SDK_INT > 13) {
                    str3 = "Connection";
                    str2 = MainFragment.CLOSE_EVENT;
                } else {
                    str3 = "http.keepAlive";
                    str2 = "false";
                }
                httpURLConnection2.setRequestProperty(str3, str2);
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                }
                return httpURLConnection2;
            } catch (Exception e2) {
                e = e2;
                httpURLConnection = httpURLConnection2;
                e.printStackTrace();
                return httpURLConnection;
            }
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return httpURLConnection;
        }
    }

    /* renamed from: a */
    private static void m3061a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m3062a(HttpURLConnection httpURLConnection, byte[] bArr) {
        Throwable th;
        GZIPOutputStream gZIPOutputStream;
        Exception e;
        try {
            gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream(), 204800));
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.flush();
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream = null;
            try {
                e.printStackTrace();
                m3061a(null);
                m3061a(gZIPOutputStream);
            } catch (Throwable th2) {
                th = th2;
                m3061a(null);
                m3061a(gZIPOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
            m3061a(null);
            m3061a(gZIPOutputStream);
            throw th;
        }
        m3061a(null);
        m3061a(gZIPOutputStream);
    }

    /* renamed from: b */
    private static void m3063b(HttpURLConnection httpURLConnection, byte[] bArr) {
        OutputStream outputStream = null;
        try {
            outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            m3061a(outputStream);
            throw th;
        }
        m3061a(outputStream);
    }
}
