package com.tencent.imsdk.looper;

import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class HttpClient {
    private static final int CORE_POOL_SIZE;
    public static final int HTTP_ACTION_REQUEST = 0;
    public static final int HTTP_ACTION_RESPONSE = 1;
    private static final long KEEP_ALIVE = 5;
    private static final int MAX_POOL_SIZE;
    private static final String TAG = "HttpClient";
    private static final Executor mThreadPoolExecutor;
    private static final int CPU_COUNT = Runtime.getRuntime().availableProcessors();
    private static TrustManager[] mTrustManagers = {new X509TrustManager() { // from class: com.tencent.imsdk.looper.HttpClient.1
        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            try {
                x509CertificateArr[0].checkValidity();
            } catch (CertificateExpiredException e) {
                e.printStackTrace();
            } catch (CertificateNotYetValidException e2) {
                e2.printStackTrace();
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            try {
                x509CertificateArr[0].checkValidity();
            } catch (CertificateExpiredException e) {
                e.printStackTrace();
            } catch (CertificateNotYetValidException e2) {
                e2.printStackTrace();
            }
        }
    }};
    private static HostnameVerifier mHostnameVerifier = new HostnameVerifier() { // from class: com.tencent.imsdk.looper.HttpClient.2
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return str.contains("cloud") || str.contains("tim");
        }
    };

    /* loaded from: classes.dex */
    public interface HttpRequestListener {
        void onCompleted(int i, Map<String, String> map, byte[] bArr);

        void onProgress(int i, int i2, int i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeProgressCallback(int i, int i2, int i3, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeResponseCallback(int i, String[] strArr, String[] strArr2, byte[] bArr, long j, long j2);

    static {
        int i = CPU_COUNT;
        CORE_POOL_SIZE = i + 1;
        MAX_POOL_SIZE = (i * 2) + 1;
        mThreadPoolExecutor = new ThreadPoolExecutor(CORE_POOL_SIZE, MAX_POOL_SIZE, KEEP_ALIVE, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    private static void httpRequest(final String str, final String str2, final Map<String, String> map, final byte[] bArr, final String str3, final String str4, final HttpRequestListener httpRequestListener, final String str5, final int i, final int i2, final int i3) {
        mThreadPoolExecutor.execute(new Runnable() { // from class: com.tencent.imsdk.looper.HttpClient.3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:127:0x0222  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x025e  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0276  */
            /* JADX WARN: Removed duplicated region for block: B:156:0x027d  */
            /* JADX WARN: Removed duplicated region for block: B:158:0x0254 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:163:0x026c A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:165:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:167:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:179:0x00fd A[EDGE_INSN: B:179:0x00fd->B:45:0x00fd ?: BREAK  , SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00de A[Catch: all -> 0x01d5, Exception -> 0x01d9, UnknownHostException -> 0x01df, TryCatch #13 {UnknownHostException -> 0x01df, Exception -> 0x01d9, all -> 0x01d5, blocks: (B:9:0x003f, B:11:0x0049, B:12:0x0067, B:14:0x0082, B:15:0x008c, B:17:0x0092, B:18:0x00a8, B:20:0x00ac, B:24:0x00b4, B:26:0x00b8, B:35:0x00cb, B:38:0x00d9, B:40:0x00de, B:41:0x00e6, B:42:0x00ed, B:43:0x00f7, B:45:0x00fd, B:46:0x0101, B:48:0x010d, B:49:0x0113), top: B:173:0x003f }] */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00e6 A[Catch: all -> 0x01d5, Exception -> 0x01d9, UnknownHostException -> 0x01df, TryCatch #13 {UnknownHostException -> 0x01df, Exception -> 0x01d9, all -> 0x01d5, blocks: (B:9:0x003f, B:11:0x0049, B:12:0x0067, B:14:0x0082, B:15:0x008c, B:17:0x0092, B:18:0x00a8, B:20:0x00ac, B:24:0x00b4, B:26:0x00b8, B:35:0x00cb, B:38:0x00d9, B:40:0x00de, B:41:0x00e6, B:42:0x00ed, B:43:0x00f7, B:45:0x00fd, B:46:0x0101, B:48:0x010d, B:49:0x0113), top: B:173:0x003f }] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x0101 A[Catch: all -> 0x01d5, Exception -> 0x01d9, UnknownHostException -> 0x01df, TryCatch #13 {UnknownHostException -> 0x01df, Exception -> 0x01d9, all -> 0x01d5, blocks: (B:9:0x003f, B:11:0x0049, B:12:0x0067, B:14:0x0082, B:15:0x008c, B:17:0x0092, B:18:0x00a8, B:20:0x00ac, B:24:0x00b4, B:26:0x00b8, B:35:0x00cb, B:38:0x00d9, B:40:0x00de, B:41:0x00e6, B:42:0x00ed, B:43:0x00f7, B:45:0x00fd, B:46:0x0101, B:48:0x010d, B:49:0x0113), top: B:173:0x003f }] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0121 A[Catch: all -> 0x01c6, Exception -> 0x01cb, UnknownHostException -> 0x01d0, TRY_LEAVE, TryCatch #17 {UnknownHostException -> 0x01d0, Exception -> 0x01cb, all -> 0x01c6, blocks: (B:50:0x0117, B:52:0x0121), top: B:169:0x0117 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x013e  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0150 A[Catch: all -> 0x01ba, Exception -> 0x01be, UnknownHostException -> 0x01c2, TRY_LEAVE, TryCatch #12 {UnknownHostException -> 0x01c2, Exception -> 0x01be, all -> 0x01ba, blocks: (B:55:0x0129, B:57:0x0138, B:60:0x013f, B:62:0x0143, B:67:0x0150), top: B:175:0x0129 }] */
            /* JADX WARN: Removed duplicated region for block: B:87:0x01a1  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x01ae  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x01b5  */
            /* JADX WARN: Type inference failed for: r1v0 */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v13 */
            /* JADX WARN: Type inference failed for: r1v14 */
            /* JADX WARN: Type inference failed for: r1v17 */
            /* JADX WARN: Type inference failed for: r1v18 */
            /* JADX WARN: Type inference failed for: r1v21 */
            /* JADX WARN: Type inference failed for: r1v22 */
            /* JADX WARN: Type inference failed for: r1v26 */
            /* JADX WARN: Type inference failed for: r1v27 */
            /* JADX WARN: Type inference failed for: r1v28 */
            /* JADX WARN: Type inference failed for: r1v29 */
            /* JADX WARN: Type inference failed for: r1v6 */
            /* JADX WARN: Type inference failed for: r1v9 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v32 */
            /* JADX WARN: Type inference failed for: r2v33 */
            /* JADX WARN: Type inference failed for: r2v34 */
            /* JADX WARN: Type inference failed for: r2v35 */
            /* JADX WARN: Type inference failed for: r2v36 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 641
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.imsdk.looper.HttpClient.RunnableC41353.run():void");
            }
        });
    }

    private static void httpRequest(String str, String str2, String[] strArr, String[] strArr2, byte[] bArr, String str3, String str4, final long j, final long j2, String str5, int i, int i2, int i3) {
        HashMap hashMap;
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            hashMap = null;
        } else {
            HashMap hashMap2 = new HashMap();
            for (int i4 = 0; i4 < strArr.length; i4++) {
                hashMap2.put(strArr[i4], strArr2[i4]);
            }
            hashMap = hashMap2;
        }
        httpRequest(str, str2, hashMap, bArr, str3, str4, new HttpRequestListener() { // from class: com.tencent.imsdk.looper.HttpClient.4
            @Override // com.tencent.imsdk.looper.HttpClient.HttpRequestListener
            public void onProgress(int i5, int i6, int i7) {
                long j3 = j;
                if (j3 != 0) {
                    HttpClient.nativeProgressCallback(i5, i6, i7, j3);
                }
            }

            @Override // com.tencent.imsdk.looper.HttpClient.HttpRequestListener
            public void onCompleted(int i5, Map<String, String> map, byte[] bArr2) {
                String[] strArr3;
                if (j2 != 0) {
                    String[] strArr4 = null;
                    if (map != null) {
                        String[] strArr5 = new String[map.size()];
                        String[] strArr6 = new String[map.size()];
                        int i6 = 0;
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            strArr5[i6] = entry.getKey();
                            strArr6[i6] = entry.getValue();
                            i6++;
                        }
                        strArr4 = strArr5;
                        strArr3 = strArr6;
                    } else {
                        strArr3 = null;
                    }
                    HttpClient.nativeResponseCallback(i5, strArr4, strArr3, bArr2, j, j2);
                }
            }
        }, str5, i, i2, i3);
    }
}
