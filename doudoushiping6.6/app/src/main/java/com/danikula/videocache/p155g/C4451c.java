package com.danikula.videocache.p155g;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateFactory;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.C20164z;
import org.eclipse.jetty.http.C20552k;
import org.fourthline.cling.model.types.BytesRange;

/* renamed from: com.danikula.videocache.g.c */
/* loaded from: classes2.dex */
public class C4451c {

    /* renamed from: a */
    private static final int f12983a = 30;

    /* renamed from: b */
    private C20164z.C20166a f12984b;

    /* renamed from: c */
    private C4456f f12985c;

    private C4451c() {
        this.f12985c = new C4456f(3);
        this.f12984b = new C20164z.C20166a().m7531b(30L, TimeUnit.SECONDS).m7521d(30L, TimeUnit.SECONDS).m7524c(30L, TimeUnit.SECONDS).m7534a(this.f12985c).m7534a(new C4455e()).m7522c(true);
    }

    /* renamed from: a */
    public static C4451c m55734a() {
        return C4453a.f12986a;
    }

    /* renamed from: com.danikula.videocache.g.c$a */
    /* loaded from: classes2.dex */
    private static class C4453a {

        /* renamed from: a */
        private static final C4451c f12986a = new C4451c();

        private C4453a() {
        }
    }

    /* renamed from: a */
    public AbstractC19999e m55731a(String str, long j, long j2, AbstractC20001f fVar) {
        C19971ab.C19972a a = new C19971ab.C19972a().m8558a(str);
        AbstractC19999e a2 = this.f12984b.m7525c().mo7596a(a.m8557a("Range", BytesRange.PREFIX + j + C16737c.f52603s + j2).m8544d());
        a2.mo8430a(fVar);
        return a2;
    }

    /* renamed from: a */
    public AbstractC19999e m55730a(String str, long j, AbstractC20001f fVar) {
        C19971ab.C19972a a = new C19971ab.C19972a().m8558a(str);
        AbstractC19999e a2 = this.f12984b.m7525c().mo7596a(a.m8557a("Range", BytesRange.PREFIX + j + C16737c.f52603s).m8544d());
        a2.mo8430a(fVar);
        return a2;
    }

    /* renamed from: a */
    public AbstractC19999e m55732a(String str, long j) throws IOException {
        C19971ab.C19972a a = new C19971ab.C19972a().m8558a(str);
        C19971ab d = a.m8557a("Range", BytesRange.PREFIX + j + C16737c.f52603s).m8544d();
        this.f12985c.m55715a(0);
        return this.f12984b.m7525c().mo7596a(d);
    }

    /* renamed from: a */
    public C19977ad m55733a(String str) throws IOException {
        return this.f12984b.m7525c().mo7596a(new C19971ab.C19972a().m8558a(str).m8557a("Range", "bytes=0-").m8544d()).mo8429b();
    }

    /* renamed from: b */
    public C19977ad m55726b(String str) throws IOException {
        C19971ab d = new C19971ab.C19972a().m8558a(str).m8544d();
        this.f12985c.m55715a(0);
        return this.f12984b.m7525c().mo7596a(d).mo8429b();
    }

    /* renamed from: a */
    public C19977ad m55729a(String str, String str2) throws IOException {
        return this.f12984b.m7525c().mo7596a(new C19971ab.C19972a().m8558a(str).m8557a("Range", "bytes=0-").m8557a(C20552k.f63459H, str2).m8544d()).mo8429b();
    }

    /* renamed from: a */
    public void m55727a(InputStream... inputStreamArr) {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null);
            int i = 0;
            for (InputStream inputStream : inputStreamArr) {
                i++;
                keyStore.setCertificateEntry(Integer.toString(i), certificateFactory.generateCertificate(inputStream));
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            sSLContext.init(null, trustManagerFactory.getTrustManagers(), new SecureRandom());
            this.f12984b.m7546a(sSLContext.getSocketFactory());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public AbstractC19999e m55728a(String str, AbstractC19973ac acVar, Map<String, String> map, AbstractC20001f fVar) {
        C19971ab.C19972a a = new C19971ab.C19972a().m8558a(str).m8554a(acVar);
        if (map != null && map.size() > 0) {
            C20154u.C20155a aVar = new C20154u.C20155a();
            for (String str2 : map.keySet()) {
                aVar.m7733a(str2, map.get(str2));
            }
            a.m8552a(aVar.m7735a());
        }
        AbstractC19999e a2 = this.f12984b.m7525c().mo7596a(a.m8544d());
        a2.mo8430a(fVar);
        return a2;
    }
}
