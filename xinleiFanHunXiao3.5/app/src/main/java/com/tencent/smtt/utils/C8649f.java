package com.tencent.smtt.utils;

import android.os.Build;
import cn.droidlover.xrichtext.BaseImageLoader;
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
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpMethods;

/* renamed from: com.tencent.smtt.utils.f */
/* loaded from: classes9.dex */
public class C8649f {

    /* renamed from: com.tencent.smtt.utils.f$a */
    /* loaded from: classes9.dex */
    public interface AbstractC8650a {
        /* renamed from: a */
        void mo316a(int i);
    }

    /* renamed from: a */
    public static String m321a(String str, Map<String, String> map, byte[] bArr, AbstractC8650a aVar, boolean z) {
        HttpURLConnection a;
        if (bArr == null || (a = m322a(str, map)) == null) {
            return null;
        }
        if (z) {
            m318a(a, bArr);
        } else {
            m317b(a, bArr);
        }
        return m319a(a, aVar, false);
    }

    /* renamed from: a */
    public static String m320a(String str, byte[] bArr, AbstractC8650a aVar, boolean z) {
        try {
            String str2 = str + (z ? C8652h.m305a().m301c() : C8651g.m315a().m312b());
            try {
                bArr = z ? C8652h.m305a().m304a(bArr) : C8651g.m315a().m314a(bArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (bArr == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap.put("Content-Length", String.valueOf(bArr.length));
            HttpURLConnection a = m322a(str2, hashMap);
            if (a == null) {
                return null;
            }
            m317b(a, bArr);
            return m319a(a, aVar, z);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m319a(HttpURLConnection httpURLConnection, AbstractC8650a aVar, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2;
        ByteArrayOutputStream byteArrayOutputStream2;
        String str = null;
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (aVar != null) {
                aVar.mo316a(responseCode);
            }
            if (responseCode == 200) {
                InputStream inputStream3 = httpURLConnection.getInputStream();
                String contentEncoding = httpURLConnection.getContentEncoding();
                inputStream2 = (contentEncoding == null || !contentEncoding.equalsIgnoreCase(HttpHeaderValues.GZIP)) ? (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? inputStream3 : new InflaterInputStream(inputStream3, new Inflater(true)) : new GZIPInputStream(inputStream3);
                try {
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[128];
                        while (true) {
                            int read = inputStream2.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr, 0, read);
                        }
                        str = z ? new String(byteArrayOutputStream2.toByteArray(), EncryptUtil.CHARSET) : new String(C8651g.m315a().m308c(byteArrayOutputStream2.toByteArray()));
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStream2;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        try {
                            th.printStackTrace();
                            return str;
                        } finally {
                            m323a(inputStream);
                            m323a(byteArrayOutputStream);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                    inputStream = inputStream2;
                }
            } else {
                inputStream2 = null;
                byteArrayOutputStream2 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            byteArrayOutputStream = null;
        }
        return str;
    }

    /* renamed from: a */
    private static HttpURLConnection m322a(String str, Map<String, String> map) {
        Exception e;
        HttpURLConnection httpURLConnection;
        String str2;
        String str3;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception e2) {
            e = e2;
        }
        try {
            httpURLConnection.setRequestMethod(HttpMethods.POST);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT);
            if (Build.VERSION.SDK_INT > 13) {
                str3 = "Connection";
                str2 = "close";
            } else {
                str3 = "http.keepAlive";
                str2 = "false";
            }
            httpURLConnection.setRequestProperty(str3, str2);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            return httpURLConnection;
        } catch (Exception e3) {
            e = e3;
            httpURLConnection2 = httpURLConnection;
            e.printStackTrace();
            return httpURLConnection2;
        }
    }

    /* renamed from: a */
    private static void m323a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m318a(HttpURLConnection httpURLConnection, byte[] bArr) {
        Throwable th;
        GZIPOutputStream gZIPOutputStream;
        Exception e;
        try {
            gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream(), 204800));
            try {
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.flush();
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    m323a(null);
                    m323a(gZIPOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                m323a(null);
                m323a(gZIPOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
            m323a(null);
            m323a(gZIPOutputStream);
            throw th;
        }
        m323a(null);
        m323a(gZIPOutputStream);
    }

    /* renamed from: b */
    private static void m317b(HttpURLConnection httpURLConnection, byte[] bArr) {
        OutputStream outputStream = null;
        try {
            try {
                outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.flush();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            m323a(outputStream);
        }
    }
}
