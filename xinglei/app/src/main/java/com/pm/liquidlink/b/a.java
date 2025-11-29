package com.pm.liquidlink.b;

import com.pm.liquidlink.c.c;
import com.pm.liquidlink.c.d;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.eclipse.jetty.http.HttpMethods;

/* loaded from: classes7.dex */
public class a {
    private d a = d.a(a.class);
    private SSLSocketFactory b;
    private boolean c;

    private a(boolean z) {
        this.c = z;
    }

    public static a a(boolean z) {
        return new a(z);
    }

    private void a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection instanceof HttpsURLConnection) {
            a((HttpsURLConnection) httpURLConnection);
        }
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod(HttpMethods.POST);
        httpURLConnection.setConnectTimeout(5000);
    }

    private void a(HttpsURLConnection httpsURLConnection) {
        if (this.b == null) {
            e eVar = new e();
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(null, new TrustManager[]{eVar}, null);
            this.b = instance.getSocketFactory();
        }
        httpsURLConnection.setSSLSocketFactory(this.b);
    }

    public b a(String str, Map map, String str2) {
        c.a("LLink", str);
        return a(str, map, str2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0199 A[ADDED_TO_REGION, EDGE_INSN: B:111:0x0199->B:90:0x0199 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013d A[Catch: IOException -> 0x0139, TryCatch #0 {IOException -> 0x0139, blocks: (B:49:0x0135, B:52:0x013d, B:54:0x0142), top: B:91:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0142 A[Catch: IOException -> 0x0139, TRY_LEAVE, TryCatch #0 {IOException -> 0x0139, blocks: (B:49:0x0135, B:52:0x013d, B:54:0x0142), top: B:91:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0165 A[Catch: IOException -> 0x0161, TryCatch #13 {IOException -> 0x0161, blocks: (B:64:0x015d, B:67:0x0165, B:69:0x016a), top: B:99:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016a A[Catch: IOException -> 0x0161, TRY_LEAVE, TryCatch #13 {IOException -> 0x0161, blocks: (B:64:0x015d, B:67:0x0165, B:69:0x016a), top: B:99:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017e A[Catch: IOException -> 0x017a, TryCatch #1 {IOException -> 0x017a, blocks: (B:75:0x0176, B:78:0x017e, B:80:0x0183), top: B:93:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0183 A[Catch: IOException -> 0x017a, TRY_LEAVE, TryCatch #1 {IOException -> 0x017a, blocks: (B:75:0x0176, B:78:0x017e, B:80:0x0183), top: B:93:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.pm.liquidlink.b.b a(java.lang.String r17, java.util.Map r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pm.liquidlink.b.a.a(java.lang.String, java.util.Map, java.lang.String, boolean):com.pm.liquidlink.b.b");
    }

    public b a(String str, Map map, Map map2) {
        c.a("LLink", str);
        b bVar = new b();
        try {
            return a(str, map, d.a(map2), false);
        } catch (UnsupportedEncodingException e) {
            bVar.a(c.FAIL);
            bVar.a(-1);
            bVar.b(e.toString());
            return bVar;
        }
    }
}
