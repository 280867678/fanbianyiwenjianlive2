package com.p054pm.liquidlink.p056b;

import com.p054pm.liquidlink.p057c.C3590c;
import com.p054pm.liquidlink.p057c.C3591d;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.eclipse.jetty.http.HttpMethods;

/* renamed from: com.pm.liquidlink.b.a */
/* loaded from: classes7.dex */
public class C3583a {

    /* renamed from: a */
    private C3591d f1478a = C3591d.m1387a(C3583a.class);

    /* renamed from: b */
    private SSLSocketFactory f1479b;

    /* renamed from: c */
    private boolean f1480c;

    private C3583a(boolean z) {
        this.f1480c = z;
    }

    /* renamed from: a */
    public static C3583a m1405a(boolean z) {
        return new C3583a(z);
    }

    /* renamed from: a */
    private void m1407a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection instanceof HttpsURLConnection) {
            m1406a((HttpsURLConnection) httpURLConnection);
        }
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod(HttpMethods.POST);
        httpURLConnection.setConnectTimeout(5000);
    }

    /* renamed from: a */
    private void m1406a(HttpsURLConnection httpsURLConnection) {
        if (this.f1479b == null) {
            C3587e eVar = new C3587e();
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{eVar}, null);
            this.f1479b = sSLContext.getSocketFactory();
        }
        httpsURLConnection.setSSLSocketFactory(this.f1479b);
    }

    /* renamed from: a */
    public C3584b m1410a(String str, Map map, String str2) {
        C3590c.m1391a("LLink", str);
        return m1409a(str, map, str2, true);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.p054pm.liquidlink.p056b.C3584b m1409a(java.lang.String r17, java.util.Map r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p054pm.liquidlink.p056b.C3583a.m1409a(java.lang.String, java.util.Map, java.lang.String, boolean):com.pm.liquidlink.b.b");
    }

    /* renamed from: a */
    public C3584b m1408a(String str, Map map, Map map2) {
        C3590c.m1391a("LLink", str);
        C3584b bVar = new C3584b();
        try {
            return m1409a(str, map, C3586d.m1392a(map2), false);
        } catch (UnsupportedEncodingException e) {
            bVar.m1402a(EnumC3585c.FAIL);
            bVar.m1403a(-1);
            bVar.m1399b(e.toString());
            return bVar;
        }
    }
}
