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
/* loaded from: classes2.dex */
public class C4898f {

    /* renamed from: com.tencent.smtt.utils.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4899a {
        /* renamed from: a */
        void mo7537a(int i);
    }

    /* renamed from: a */
    public static String m7542a(String str, Map<String, String> map, byte[] bArr, AbstractC4899a aVar, boolean z) {
        HttpURLConnection a;
        if (bArr == null || (a = m7543a(str, map)) == null) {
            return null;
        }
        if (z) {
            m7539a(a, bArr);
        } else {
            m7538b(a, bArr);
        }
        return m7540a(a, aVar, false);
    }

    /* renamed from: a */
    public static String m7541a(String str, byte[] bArr, AbstractC4899a aVar, boolean z) {
        try {
            String str2 = str + (z ? C4901h.m7526a().m7522c() : C4900g.m7536a().m7533b());
            try {
                bArr = z ? C4901h.m7526a().m7525a(bArr) : C4900g.m7536a().m7535a(bArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (bArr == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/x-www-form-urlencoded");
            hashMap.put("Content-Length", String.valueOf(bArr.length));
            HttpURLConnection a = m7543a(str2, hashMap);
            if (a == null) {
                return null;
            }
            m7538b(a, bArr);
            return m7540a(a, aVar, z);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:28:0x0073
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static java.lang.String m7540a(java.net.HttpURLConnection r5, com.tencent.smtt.utils.C4898f.AbstractC4899a r6, boolean r7) {
        /*
            r0 = 0
            int r1 = r5.getResponseCode()     // Catch: java.lang.Throwable -> L95
            if (r6 == 0) goto La
            r6.mo7537a(r1)     // Catch: java.lang.Throwable -> L95
        La:
            r6 = 200(0xc8, float:2.8E-43)
            if (r1 != r6) goto L89
            java.io.InputStream r6 = r5.getInputStream()     // Catch: java.lang.Throwable -> L95
            java.lang.String r5 = r5.getContentEncoding()     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L26
            java.lang.String r1 = "gzip"
            boolean r1 = r5.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L26
            java.util.zip.GZIPInputStream r5 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L95
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L95
            goto L3d
        L26:
            if (r5 == 0) goto L3c
            java.lang.String r1 = "deflate"
            boolean r5 = r5.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L3c
            java.util.zip.InflaterInputStream r5 = new java.util.zip.InflaterInputStream     // Catch: java.lang.Throwable -> L95
            java.util.zip.Inflater r1 = new java.util.zip.Inflater     // Catch: java.lang.Throwable -> L95
            r2 = 1
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L95
            r5.<init>(r6, r1)     // Catch: java.lang.Throwable -> L95
            goto L3d
        L3c:
            r5 = r6
        L3d:
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L83
            r6.<init>()     // Catch: java.lang.Throwable -> L83
            r1 = 128(0x80, float:1.794E-43)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L77
        L46:
            int r2 = r5.read(r1)     // Catch: java.lang.Throwable -> L77
            r3 = -1
            if (r2 == r3) goto L52
            r3 = 0
            r6.write(r1, r3, r2)     // Catch: java.lang.Throwable -> L77
            goto L46
        L52:
            if (r7 == 0) goto L61
            java.lang.String r7 = new java.lang.String     // Catch: java.lang.Throwable -> L77
            byte[] r1 = r6.toByteArray()     // Catch: java.lang.Throwable -> L77
            java.lang.String r2 = "utf-8"
            r7.<init>(r1, r2)     // Catch: java.lang.Throwable -> L77
        L5f:
            r0 = r7
            goto L8b
        L61:
            java.lang.String r7 = new java.lang.String     // Catch: java.lang.Throwable -> L77
            com.tencent.smtt.utils.g r1 = com.tencent.smtt.utils.C4900g.m7536a()     // Catch: java.lang.Throwable -> L77
            byte[] r2 = r6.toByteArray()     // Catch: java.lang.Throwable -> L77
            byte[] r1 = r1.m7529c(r2)     // Catch: java.lang.Throwable -> L77
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L77
            goto L5f
        L73:
            r7 = move-exception
            r0 = r5
            r5 = r7
            goto La5
        L77:
            r7 = move-exception
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L98
        L7d:
            r6 = move-exception
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
            goto La5
        L83:
            r6 = move-exception
            r7 = r0
            r4 = r6
            r6 = r5
            r5 = r4
            goto L98
        L89:
            r5 = r0
            r6 = r5
        L8b:
            m7544a(r5)
            m7544a(r6)
            goto La1
        L92:
            r5 = move-exception
            r6 = r0
            goto La5
        L95:
            r5 = move-exception
            r6 = r0
            r7 = r6
        L98:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> La2
            m7544a(r6)
            m7544a(r7)
        La1:
            return r0
        La2:
            r5 = move-exception
            r0 = r6
            r6 = r7
        La5:
            m7544a(r0)
            m7544a(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C4898f.m7540a(java.net.HttpURLConnection, com.tencent.smtt.utils.f$a, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static HttpURLConnection m7543a(String str, Map<String, String> map) {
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
    public static void m7544a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m7539a(HttpURLConnection httpURLConnection, byte[] bArr) {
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
                    m7544a(null);
                    m7544a(gZIPOutputStream);
                }
            } catch (Throwable th2) {
                th = th2;
                m7544a(null);
                m7544a(gZIPOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
            m7544a(null);
            m7544a(gZIPOutputStream);
            throw th;
        }
        m7544a(null);
        m7544a(gZIPOutputStream);
    }

    /* renamed from: b */
    public static void m7538b(HttpURLConnection httpURLConnection, byte[] bArr) {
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
            m7544a(outputStream);
        }
    }
}
