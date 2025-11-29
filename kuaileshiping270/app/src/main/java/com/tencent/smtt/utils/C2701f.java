package com.tencent.smtt.utils;

import android.os.Build;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.tencent.smtt.utils.f */
/* loaded from: classes4.dex */
public class C2701f {

    /* renamed from: com.tencent.smtt.utils.f$a */
    /* loaded from: classes4.dex */
    public interface AbstractC2702a {
        /* renamed from: a */
        void mo130a(int i);
    }

    /* renamed from: a */
    public static String m135a(String str, Map<String, String> map, byte[] bArr, AbstractC2702a aVar, boolean z) {
        HttpURLConnection a;
        if (bArr == null || (a = m136a(str, map)) == null) {
            return null;
        }
        if (z) {
            m132a(a, bArr);
        } else {
            m131b(a, bArr);
        }
        return m133a(a, aVar, false);
    }

    /* renamed from: a */
    public static String m134a(String str, byte[] bArr, AbstractC2702a aVar, boolean z) {
        try {
            String str2 = str + (z ? C2704h.m119a().m115c() : C2703g.m129a().m126b());
            try {
                bArr = z ? C2704h.m119a().m118a(bArr) : C2703g.m129a().m128a(bArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (bArr == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap.put("Content-Length", String.valueOf(bArr.length));
            HttpURLConnection a = m136a(str2, hashMap);
            if (a == null) {
                return null;
            }
            m131b(a, bArr);
            return m133a(a, aVar, z);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d A[Catch: all -> 0x0073, LOOP:0: B:21:0x0046->B:23:0x004d, LOOP_END, TryCatch #0 {all -> 0x0073, blocks: (B:20:0x0044, B:21:0x0046, B:23:0x004d, B:25:0x0054, B:27:0x0061), top: B:42:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:20:0x0044, B:21:0x0046, B:23:0x004d, B:25:0x0054, B:27:0x0061), top: B:42:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:20:0x0044, B:21:0x0046, B:23:0x004d, B:25:0x0054, B:27:0x0061), top: B:42:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0052 A[EDGE_INSN: B:48:0x0052->B:24:0x0052 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m133a(java.net.HttpURLConnection r5, com.tencent.smtt.utils.C2701f.AbstractC2702a r6, boolean r7) {
        /*
            r0 = 0
            int r1 = r5.getResponseCode()     // Catch: java.lang.Throwable -> L87
            if (r6 == 0) goto La
            r6.mo130a(r1)     // Catch: java.lang.Throwable -> L87
        La:
            r6 = 200(0xc8, float:2.8E-43)
            if (r1 != r6) goto L7d
            java.io.InputStream r6 = r5.getInputStream()     // Catch: java.lang.Throwable -> L87
            java.lang.String r5 = r5.getContentEncoding()     // Catch: java.lang.Throwable -> L87
            if (r5 == 0) goto L27
            java.lang.String r1 = "gzip"
            boolean r1 = r5.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L27
            java.util.zip.GZIPInputStream r5 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L87
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L87
        L25:
            r6 = r5
            goto L3d
        L27:
            if (r5 == 0) goto L3d
            java.lang.String r1 = "deflate"
            boolean r5 = r5.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L87
            if (r5 == 0) goto L3d
            java.util.zip.InflaterInputStream r5 = new java.util.zip.InflaterInputStream     // Catch: java.lang.Throwable -> L87
            java.util.zip.Inflater r1 = new java.util.zip.Inflater     // Catch: java.lang.Throwable -> L87
            r2 = 1
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L87
            r5.<init>(r6, r1)     // Catch: java.lang.Throwable -> L87
            goto L25
        L3d:
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L79
            r5.<init>()     // Catch: java.lang.Throwable -> L79
            r1 = 128(0x80, float:1.794E-43)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L73
        L46:
            int r2 = r6.read(r1)     // Catch: java.lang.Throwable -> L73
            r3 = -1
            if (r2 == r3) goto L52
            r3 = 0
            r5.write(r1, r3, r2)     // Catch: java.lang.Throwable -> L73
            goto L46
        L52:
            if (r7 == 0) goto L61
            java.lang.String r7 = new java.lang.String     // Catch: java.lang.Throwable -> L73
            byte[] r1 = r5.toByteArray()     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = "utf-8"
            r7.<init>(r1, r2)     // Catch: java.lang.Throwable -> L73
        L5f:
            r0 = r6
            goto L7f
        L61:
            java.lang.String r7 = new java.lang.String     // Catch: java.lang.Throwable -> L73
            com.tencent.smtt.utils.g r1 = com.tencent.smtt.utils.C2703g.m129a()     // Catch: java.lang.Throwable -> L73
            byte[] r2 = r5.toByteArray()     // Catch: java.lang.Throwable -> L73
            byte[] r1 = r1.m122c(r2)     // Catch: java.lang.Throwable -> L73
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L73
            goto L5f
        L73:
            r7 = move-exception
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L8a
        L79:
            r5 = move-exception
            r7 = r6
            r6 = r0
            goto L8a
        L7d:
            r5 = r0
            r7 = r5
        L7f:
            m137a(r0)
            m137a(r5)
            r0 = r7
            goto L93
        L87:
            r5 = move-exception
            r6 = r0
            r7 = r6
        L8a:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L94
            m137a(r7)
            m137a(r6)
        L93:
            return r0
        L94:
            r5 = move-exception
            m137a(r7)
            m137a(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C2701f.m133a(java.net.HttpURLConnection, com.tencent.smtt.utils.f$a, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static HttpURLConnection m136a(String str, Map<String, String> map) {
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
    public static void m137a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m132a(HttpURLConnection httpURLConnection, byte[] bArr) {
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
                    m137a(null);
                    m137a(gZIPOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                m137a(null);
                m137a(gZIPOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
            m137a(null);
            m137a(gZIPOutputStream);
            throw th;
        }
        m137a(null);
        m137a(gZIPOutputStream);
    }

    /* renamed from: b */
    public static void m131b(HttpURLConnection httpURLConnection, byte[] bArr) {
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
            m137a(outputStream);
        }
    }
}
