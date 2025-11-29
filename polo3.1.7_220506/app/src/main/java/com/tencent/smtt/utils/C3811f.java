package com.tencent.smtt.utils;

import android.os.Build;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.qcloud.core.http.HttpConstants;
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
/* loaded from: classes2.dex */
public class C3811f {

    /* renamed from: com.tencent.smtt.utils.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3812a {
        /* renamed from: a */
        void mo11256a(int i);
    }

    /* renamed from: a */
    public static String m11261a(String str, Map<String, String> map, byte[] bArr, AbstractC3812a aVar, boolean z) {
        HttpURLConnection a;
        if (bArr == null || (a = m11262a(str, map)) == null) {
            return null;
        }
        if (z) {
            m11258a(a, bArr);
        } else {
            m11257b(a, bArr);
        }
        return m11259a(a, aVar, false);
    }

    /* renamed from: a */
    public static String m11260a(String str, byte[] bArr, AbstractC3812a aVar, boolean z) {
        try {
            String str2 = str + (z ? C3814h.m11245a().m11241c() : C3813g.m11255a().m11252b());
            try {
                bArr = z ? C3814h.m11245a().m11244a(bArr) : C3813g.m11255a().m11254a(bArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (bArr == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", HttpConstants.ContentType.X_WWW_FORM_URLENCODED);
            hashMap.put("Content-Length", String.valueOf(bArr.length));
            HttpURLConnection a = m11262a(str2, hashMap);
            if (a == null) {
                return null;
            }
            m11257b(a, bArr);
            return m11259a(a, aVar, z);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m11259a(HttpURLConnection httpURLConnection, AbstractC3812a aVar, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2;
        ByteArrayOutputStream byteArrayOutputStream2;
        String str = null;
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (aVar != null) {
                aVar.mo11256a(responseCode);
            }
            if (responseCode == 200) {
                InputStream inputStream3 = httpURLConnection.getInputStream();
                String contentEncoding = httpURLConnection.getContentEncoding();
                inputStream2 = (contentEncoding == null || !contentEncoding.equalsIgnoreCase("gzip")) ? (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? inputStream3 : new InflaterInputStream(inputStream3, new Inflater(true)) : new GZIPInputStream(inputStream3);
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
                        str = z ? new String(byteArrayOutputStream2.toByteArray(), EncryptUtil.CHARSET) : new String(C3813g.m11255a().m11248c(byteArrayOutputStream2.toByteArray()));
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStream2;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        try {
                            th.printStackTrace();
                            return str;
                        } finally {
                            m11263a(inputStream);
                            m11263a(byteArrayOutputStream);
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
    public static HttpURLConnection m11262a(String str, Map<String, String> map) {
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
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(20000);
            if (Build.VERSION.SDK_INT > 13) {
                str3 = "Connection";
                str2 = HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE;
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
    public static void m11263a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m11258a(HttpURLConnection httpURLConnection, byte[] bArr) {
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
                    m11263a(null);
                    m11263a(gZIPOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                m11263a(null);
                m11263a(gZIPOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
            m11263a(null);
            m11263a(gZIPOutputStream);
            throw th;
        }
        m11263a(null);
        m11263a(gZIPOutputStream);
    }

    /* renamed from: b */
    public static void m11257b(HttpURLConnection httpURLConnection, byte[] bArr) {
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
            m11263a(outputStream);
        }
    }
}
