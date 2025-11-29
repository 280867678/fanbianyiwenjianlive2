package com.fanchen.imovie.util;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class StreamUtil {

    /* renamed from: com.fanchen.imovie.util.StreamUtil$1 */
    /* loaded from: classes.dex */
    public final class C29301 extends Thread {

        /* renamed from: a */
        public final /* synthetic */ Context f12868a;

        /* renamed from: b */
        public final /* synthetic */ String f12869b;

        /* renamed from: c */
        public final /* synthetic */ String f12870c;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            StreamUtil.m31508a(this.f12868a, this.f12869b, this.f12870c);
        }
    }

    /* loaded from: classes.dex */
    public static class TrustAllHostnameVerifier implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class TrustAllManager implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* renamed from: a */
    public static byte[] m31507a(InputStream inputStream) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr = new byte[1024];
        byte[] bArr2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = inputStream.read(bArr, 0, 100);
                        if (read <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            return bArr2;
                        } catch (Throwable th3) {
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            throw th3;
                        }
                    }
                }
                bArr2 = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
        return bArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x008c -> B:64:0x008f). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m31508a(android.content.Context r6, java.lang.String r7, java.lang.String r8) {
        /*
            r0 = 0
            android.content.res.AssetManager r1 = r6.getAssets()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L76
            java.io.InputStream r1 = r1.open(r7)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L76
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
            java.io.File r8 = r2.getParentFile()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
            boolean r8 = r8.exists()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
            if (r8 != 0) goto L1f
            java.io.File r8 = r2.getParentFile()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
            r8.mkdirs()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
        L1f:
            boolean r8 = r2.exists()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
            if (r8 != 0) goto L28
            r2.createNewFile()     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
        L28:
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6e
            r3 = 4096(0x1000, float:5.74E-42)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
        L31:
            int r4 = r1.read(r3)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            r5 = -1
            if (r4 == r5) goto L3d
            r5 = 0
            r8.write(r3, r5, r4)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            goto L31
        L3d:
            java.lang.String r3 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            android.content.ContentResolver r4 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            android.provider.MediaStore.Images.Media.insertImage(r4, r3, r7, r0)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            android.content.Intent r7 = new android.content.Intent     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            java.lang.String r0 = "android.intent.action.MEDIA_SCANNER_SCAN_FILE"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            android.net.Uri r0 = android.net.Uri.fromFile(r2)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            r7.setData(r0)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            r6.sendBroadcast(r7)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L69
            if (r1 == 0) goto L63
            r1.close()     // Catch: java.io.IOException -> L5f
            goto L63
        L5f:
            r6 = move-exception
            r6.printStackTrace()
        L63:
            r8.close()     // Catch: java.io.IOException -> L8b
            goto L8f
        L67:
            r6 = move-exception
            goto L92
        L69:
            r6 = move-exception
            goto L70
        L6b:
            r6 = move-exception
            r8 = r0
            goto L92
        L6e:
            r6 = move-exception
            r8 = r0
        L70:
            r0 = r1
            goto L78
        L72:
            r6 = move-exception
            r8 = r0
            r1 = r8
            goto L92
        L76:
            r6 = move-exception
            r8 = r0
        L78:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L85
            r0.close()     // Catch: java.io.IOException -> L81
            goto L85
        L81:
            r6 = move-exception
            r6.printStackTrace()
        L85:
            if (r8 == 0) goto L8f
            r8.close()     // Catch: java.io.IOException -> L8b
            goto L8f
        L8b:
            r6 = move-exception
            r6.printStackTrace()
        L8f:
            return
        L90:
            r6 = move-exception
            r1 = r0
        L92:
            if (r1 == 0) goto L9c
            r1.close()     // Catch: java.io.IOException -> L98
            goto L9c
        L98:
            r7 = move-exception
            r7.printStackTrace()
        L9c:
            if (r8 == 0) goto La6
            r8.close()     // Catch: java.io.IOException -> La2
            goto La6
        La2:
            r7 = move-exception
            r7.printStackTrace()
        La6:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fanchen.imovie.util.StreamUtil.m31508a(android.content.Context, java.lang.String, java.lang.String):void");
    }
}
