package org.jsoup;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.URL;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.nodes.Document;
import org.jsoup.parser.C21350e;

/* loaded from: classes.dex */
public interface Connection {

    /* renamed from: org.jsoup.Connection$a */
    /* loaded from: classes.dex */
    public interface AbstractC21194a<T extends AbstractC21194a> {
        /* renamed from: a */
        String mo2377a(String str);

        /* renamed from: a */
        URL mo2378a();

        /* renamed from: a */
        T mo2376a(String str, String str2);

        /* renamed from: a */
        T mo2373a(URL url);

        /* renamed from: a */
        T mo2371a(Method method);

        /* renamed from: b */
        List<String> mo2366b(String str);

        /* renamed from: b */
        Method mo2367b();

        /* renamed from: b */
        T mo2365b(String str, String str2);

        /* renamed from: c */
        Map<String, String> mo2363c();

        /* renamed from: c */
        boolean mo2362c(String str);

        /* renamed from: c */
        boolean mo2361c(String str, String str2);

        /* renamed from: d */
        Map<String, List<String>> mo2359d();

        /* renamed from: d */
        T mo2358d(String str);

        /* renamed from: d */
        T mo2357d(String str, String str2);

        /* renamed from: e */
        String mo2354e(String str);

        /* renamed from: e */
        Map<String, String> mo2355e();

        /* renamed from: f */
        boolean mo2351f(String str);

        /* renamed from: g */
        T mo2349g(String str);
    }

    /* renamed from: org.jsoup.Connection$b */
    /* loaded from: classes.dex */
    public interface AbstractC21195b {
        /* renamed from: a */
        String mo2421a();

        /* renamed from: a */
        AbstractC21195b mo2420a(InputStream inputStream);

        /* renamed from: a */
        AbstractC21195b mo2419a(String str);

        /* renamed from: b */
        String mo2416b();

        /* renamed from: b */
        AbstractC21195b mo2414b(String str);

        /* renamed from: c */
        InputStream mo2413c();

        /* renamed from: c */
        AbstractC21195b mo2412c(String str);

        /* renamed from: d */
        boolean mo2411d();

        /* renamed from: e */
        String mo2409e();
    }

    /* renamed from: org.jsoup.Connection$c */
    /* loaded from: classes.dex */
    public interface AbstractC21196c extends AbstractC21194a<AbstractC21196c> {
        /* renamed from: a */
        AbstractC21196c mo2407a(int i);

        /* renamed from: a */
        AbstractC21196c mo2406a(String str, int i);

        /* renamed from: a */
        AbstractC21196c mo2405a(Proxy proxy);

        /* renamed from: a */
        AbstractC21196c mo2403a(AbstractC21195b bVar);

        /* renamed from: a */
        AbstractC21196c mo2401a(C21350e eVar);

        /* renamed from: a */
        AbstractC21196c mo2400a(boolean z);

        /* renamed from: a */
        void mo2404a(SSLSocketFactory sSLSocketFactory);

        /* renamed from: b */
        AbstractC21196c mo2399b(int i);

        /* renamed from: b */
        AbstractC21196c mo2394b(boolean z);

        /* renamed from: c */
        AbstractC21196c mo2392c(boolean z);

        /* renamed from: f */
        Proxy mo2391f();

        /* renamed from: g */
        int mo2390g();

        /* renamed from: h */
        int mo2389h();

        /* renamed from: h */
        AbstractC21196c mo2388h(String str);

        /* renamed from: i */
        AbstractC21196c mo2386i(String str);

        /* renamed from: i */
        boolean mo2387i();

        /* renamed from: j */
        boolean mo2385j();

        /* renamed from: k */
        boolean mo2384k();

        /* renamed from: l */
        SSLSocketFactory mo2383l();

        /* renamed from: m */
        Collection<AbstractC21195b> mo2382m();

        /* renamed from: n */
        String mo2381n();

        /* renamed from: o */
        C21350e mo2380o();

        /* renamed from: p */
        String mo2379p();
    }

    /* renamed from: org.jsoup.Connection$d */
    /* loaded from: classes.dex */
    public interface AbstractC21197d extends AbstractC21194a<AbstractC21197d> {
        /* renamed from: f */
        int mo2352f();

        /* renamed from: g */
        String mo2350g();

        /* renamed from: h */
        String mo2348h();

        /* renamed from: h */
        AbstractC21197d mo2347h(String str);

        /* renamed from: i */
        String mo2346i();

        /* renamed from: j */
        Document mo2344j() throws IOException;

        /* renamed from: k */
        String mo2343k();

        /* renamed from: l */
        byte[] mo2342l();

        /* renamed from: m */
        AbstractC21197d mo2341m();

        /* renamed from: n */
        BufferedInputStream mo2340n();
    }

    /* renamed from: a */
    Connection mo2466a(int i);

    /* renamed from: a */
    Connection mo2465a(String str);

    /* renamed from: a */
    Connection mo2464a(String str, int i);

    /* renamed from: a */
    Connection mo2463a(String str, String str2);

    /* renamed from: a */
    Connection mo2462a(String str, String str2, InputStream inputStream);

    /* renamed from: a */
    Connection mo2461a(String str, String str2, InputStream inputStream, String str3);

    /* renamed from: a */
    Connection mo2460a(Proxy proxy);

    /* renamed from: a */
    Connection mo2459a(URL url);

    /* renamed from: a */
    Connection mo2458a(Collection<AbstractC21195b> collection);

    /* renamed from: a */
    Connection mo2457a(Map<String, String> map);

    /* renamed from: a */
    Connection mo2456a(SSLSocketFactory sSLSocketFactory);

    /* renamed from: a */
    Connection mo2455a(Method method);

    /* renamed from: a */
    Connection mo2454a(AbstractC21196c cVar);

    /* renamed from: a */
    Connection mo2453a(AbstractC21197d dVar);

    /* renamed from: a */
    Connection mo2452a(C21350e eVar);

    /* renamed from: a */
    Connection mo2451a(boolean z);

    /* renamed from: a */
    Connection mo2450a(String... strArr);

    /* renamed from: a */
    Document mo2467a() throws IOException;

    /* renamed from: b */
    Connection mo2448b(int i);

    /* renamed from: b */
    Connection mo2447b(String str);

    /* renamed from: b */
    Connection mo2446b(String str, String str2);

    /* renamed from: b */
    Connection mo2444b(Map<String, String> map);

    /* renamed from: b */
    Connection mo2442b(boolean z);

    /* renamed from: b */
    Document mo2449b() throws IOException;

    /* renamed from: c */
    AbstractC21197d mo2441c() throws IOException;

    /* renamed from: c */
    Connection mo2440c(String str);

    /* renamed from: c */
    Connection mo2439c(String str, String str2);

    /* renamed from: c */
    Connection mo2437c(Map<String, String> map);

    /* renamed from: c */
    Connection mo2435c(boolean z);

    /* renamed from: d */
    AbstractC21195b mo2433d(String str);

    /* renamed from: d */
    AbstractC21196c mo2434d();

    /* renamed from: e */
    AbstractC21197d mo2432e();

    /* renamed from: e */
    Connection mo2431e(String str);

    /* renamed from: f */
    Connection mo2430f(String str);

    /* loaded from: classes.dex */
    public enum Method {
        GET(false),
        POST(true),
        PUT(true),
        DELETE(false),
        PATCH(true),
        HEAD(false),
        OPTIONS(false),
        TRACE(false);
        
        private final boolean hasBody;

        Method(boolean z) {
            this.hasBody = z;
        }

        public final boolean hasBody() {
            return this.hasBody;
        }
    }
}
