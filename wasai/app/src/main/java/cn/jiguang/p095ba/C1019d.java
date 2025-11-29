package cn.jiguang.p095ba;

import cn.jiguang.p093az.C1001b;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: cn.jiguang.ba.d */
/* loaded from: classes.dex */
public class C1019d {

    /* renamed from: a */
    private static final SimpleDateFormat f5538a = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss z", Locale.ENGLISH);

    /* renamed from: a */
    private static File m20453a(String str, InputStream inputStream) {
        Throwable th;
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.mkdirs();
        }
        if (file.exists()) {
            file.delete();
        }
        file.createNewFile();
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream.flush();
            if (inputStream != null) {
                inputStream.close();
            }
            fileOutputStream.close();
            return file;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream != null) {
                inputStream.close();
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static String m20454a(String str, int i, String str2) {
        byte[] a;
        try {
            HttpURLConnection a2 = m20455a(str);
            a2.setRequestProperty(HttpConstants.Header.CONTENT_TYPE, HttpConstants.ContentType.JSON);
            a2.setConnectTimeout(i);
            a2.setReadTimeout(i);
            a2.setRequestMethod("POST");
            a2.setDoOutput(true);
            a2.setDoInput(true);
            a2.getOutputStream().write(str2.getBytes());
            int responseCode = a2.getResponseCode();
            C1001b.m20544e("HttpUtils", "httpPost:" + str + " responseCode:" + responseCode);
            if (200 == responseCode && (a = m20456a(a2.getInputStream())) != null) {
                return new String(a, "UTF-8");
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            C1001b.m20548a("HttpUtils", "httpPost:" + str + " fail.", th);
            return null;
        }
    }

    /* renamed from: a */
    public static HttpURLConnection m20455a(String str) {
        return (HttpURLConnection) new URL(str).openConnection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        if (r1 != null) goto L_0x0022;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m20456a(java.io.InputStream r7) {
        /*
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: Throwable -> 0x002d
            r1.<init>()     // Catch: Throwable -> 0x002d
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: Throwable -> 0x0026
        L_0x000a:
            int r3 = r7.read(r2)     // Catch: Throwable -> 0x0026
            r4 = -1
            if (r3 == r4) goto L_0x0016
            r4 = 0
            r1.write(r2, r4, r3)     // Catch: Throwable -> 0x0026
            goto L_0x000a
        L_0x0016:
            r1.flush()     // Catch: Throwable -> 0x0026
            byte[] r0 = r1.toByteArray()     // Catch: Throwable -> 0x0026
            if (r7 == 0) goto L_0x0022
            r7.close()
        L_0x0022:
            r1.close()
            goto L_0x0051
        L_0x0026:
            r2 = move-exception
            goto L_0x002f
        L_0x0028:
            r1 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L_0x0053
        L_0x002d:
            r2 = move-exception
            r1 = r0
        L_0x002f:
            java.lang.String r3 = "HttpUtils"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0052
            r4.<init>()     // Catch: all -> 0x0052
            java.lang.String r5 = " readInputStream failed , error is : "
            r4.append(r5)     // Catch: all -> 0x0052
            java.lang.String r2 = r2.getMessage()     // Catch: all -> 0x0052
            r4.append(r2)     // Catch: all -> 0x0052
            java.lang.String r2 = r4.toString()     // Catch: all -> 0x0052
            cn.jiguang.p093az.C1001b.m20549a(r3, r2)     // Catch: all -> 0x0052
            if (r7 == 0) goto L_0x004e
            r7.close()
        L_0x004e:
            if (r1 == 0) goto L_0x0051
            goto L_0x0022
        L_0x0051:
            return r0
        L_0x0052:
            r0 = move-exception
        L_0x0053:
            if (r7 == 0) goto L_0x0058
            r7.close()
        L_0x0058:
            if (r1 == 0) goto L_0x005d
            r1.close()
        L_0x005d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p095ba.C1019d.m20456a(java.io.InputStream):byte[]");
    }

    /* renamed from: b */
    public static File m20452b(String str, int i, String str2) {
        try {
            HttpURLConnection a = m20455a(str);
            a.setConnectTimeout(i);
            a.setReadTimeout(i);
            int responseCode = a.getResponseCode();
            C1001b.m20544e("HttpUtils", "download:" + str + " responseCode:" + responseCode);
            if (200 != responseCode) {
                return null;
            }
            return m20453a(str2, a.getInputStream());
        } catch (Throwable th) {
            C1001b.m20548a("HttpUtils", "download:" + str + " fail.", th);
            return null;
        }
    }
}
