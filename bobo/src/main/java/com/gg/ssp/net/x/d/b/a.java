package com.gg.ssp.net.x.d.b;

import com.gg.ssp.net.x.a.b.e;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.d.m;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* compiled from: DefaultParamsBuilder */
public class a implements e {
    private static SSLSocketFactory a;

    @Override // com.gg.ssp.net.x.d.b.e
    public void a(m mVar) {
    }

    @Override // com.gg.ssp.net.x.d.b.e
    public void b(m mVar, String[] strArr) {
    }

    @Override // com.gg.ssp.net.x.d.b.e
    public String a(m mVar, com.gg.ssp.net.x.d.a.a aVar) {
        return aVar.a() + "/" + aVar.b();
    }

    @Override // com.gg.ssp.net.x.d.b.e
    public String a(m mVar, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length > 0) {
            sb.append(mVar.h());
            sb.append("?");
            for (String str : strArr) {
                List<e> b = mVar.b(str);
                if (b != null && !b.isEmpty()) {
                    for (e eVar : b) {
                        String b2 = eVar.b();
                        if (b2 != null) {
                            sb.append(str);
                            sb.append("=");
                            sb.append(b2);
                            sb.append("&");
                        }
                    }
                }
            }
        }
        return sb.toString();
    }

    @Override // com.gg.ssp.net.x.d.b.e
    public SSLSocketFactory a() {
        return b();
    }

    public static SSLSocketFactory b() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    TrustManager[] trustManagerArr = {new b()};
                    try {
                        SSLContext instance = SSLContext.getInstance("TLS");
                        instance.init(null, trustManagerArr, null);
                        a = instance.getSocketFactory();
                    } catch (Throwable th) {
                        f.b(th.getMessage(), th);
                    }
                }
            }
        }
        return a;
    }
}
