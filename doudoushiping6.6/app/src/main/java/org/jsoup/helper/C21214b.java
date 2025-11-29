package org.jsoup.helper;

import com.alipay.sdk.util.C2794j;
import com.tencent.bugly.BuglyStrategy;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.text.C19749ac;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.util.C20975u;
import org.jsoup.Connection;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21199a;
import org.jsoup.p588a.C21200b;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.C21350e;
import org.jsoup.parser.C21352g;

/* renamed from: org.jsoup.helper.b */
/* loaded from: classes.dex */
public class C21214b implements Connection {

    /* renamed from: a */
    public static final String f65831a = "Content-Encoding";

    /* renamed from: b */
    public static final String f65832b = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/79.0.3945.130 Safari/537.36";

    /* renamed from: c */
    public static final String f65833c = "Content-Type";

    /* renamed from: d */
    public static final String f65834d = "multipart/form-data";

    /* renamed from: e */
    public static final String f65835e = "application/x-www-form-urlencoded";

    /* renamed from: f */
    private static final String f65836f = "User-Agent";

    /* renamed from: g */
    private static final int f65837g = 307;

    /* renamed from: h */
    private static final String f65838h = "application/octet-stream";

    /* renamed from: i */
    private Connection.AbstractC21196c f65839i = new C21218c();

    /* renamed from: j */
    private Connection.AbstractC21197d f65840j = new C21219d();

    /* renamed from: g */
    public static Connection m2429g(String str) {
        C21214b bVar = new C21214b();
        bVar.mo2465a(str);
        return bVar;
    }

    /* renamed from: b */
    public static Connection m2445b(URL url) {
        C21214b bVar = new C21214b();
        bVar.mo2459a(url);
        return bVar;
    }

    /* renamed from: i */
    private static String m2427i(String str) {
        try {
            return m2438c(new URL(str)).toExternalForm();
        } catch (Exception unused) {
            return str;
        }
    }

    /* renamed from: c */
    static URL m2438c(URL url) {
        try {
            return new URL(new URI(url.toExternalForm().replace(ConstantUtils.PLACEHOLDER_STR_ONE, "%20")).toASCIIString());
        } catch (MalformedURLException | URISyntaxException unused) {
            return url;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static String m2426j(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\"", "%22");
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2459a(URL url) {
        this.f65839i.mo2373a(url);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2465a(String str) {
        C21220c.m2334a(str, "Must supply a valid URL");
        try {
            this.f65839i.mo2373a(new URL(m2427i(str)));
            return this;
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Malformed URL: " + str, e);
        }
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2460a(Proxy proxy) {
        this.f65839i.mo2405a(proxy);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2464a(String str, int i) {
        this.f65839i.mo2406a(str, i);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: b */
    public Connection mo2447b(String str) {
        C21220c.m2336a((Object) str, "User agent must not be null");
        this.f65839i.mo2376a("User-Agent", str);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2466a(int i) {
        this.f65839i.mo2407a(i);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: b */
    public Connection mo2448b(int i) {
        this.f65839i.mo2399b(i);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2451a(boolean z) {
        this.f65839i.mo2400a(z);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: c */
    public Connection mo2440c(String str) {
        C21220c.m2336a((Object) str, "Referrer must not be null");
        this.f65839i.mo2376a("Referer", str);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2455a(Connection.Method method) {
        this.f65839i.mo2371a(method);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: b */
    public Connection mo2442b(boolean z) {
        this.f65839i.mo2394b(z);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: c */
    public Connection mo2435c(boolean z) {
        this.f65839i.mo2392c(z);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2463a(String str, String str2) {
        this.f65839i.mo2403a(C21217b.m2418a(str, str2));
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2456a(SSLSocketFactory sSLSocketFactory) {
        this.f65839i.mo2404a(sSLSocketFactory);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2462a(String str, String str2, InputStream inputStream) {
        this.f65839i.mo2403a(C21217b.m2417a(str, str2, inputStream));
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2461a(String str, String str2, InputStream inputStream, String str3) {
        this.f65839i.mo2403a(C21217b.m2417a(str, str2, inputStream).mo2412c(str3));
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2457a(Map<String, String> map) {
        C21220c.m2336a(map, "Data map must not be null");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f65839i.mo2403a(C21217b.m2418a(entry.getKey(), entry.getValue()));
        }
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2450a(String... strArr) {
        C21220c.m2336a((Object) strArr, "Data key value pairs must not be null");
        C21220c.m2332a(strArr.length % 2 == 0, "Must supply an even number of key value pairs");
        for (int i = 0; i < strArr.length; i += 2) {
            String str = strArr[i];
            String str2 = strArr[i + 1];
            C21220c.m2334a(str, "Data key must not be empty");
            C21220c.m2336a((Object) str2, "Data value must not be null");
            this.f65839i.mo2403a(C21217b.m2418a(str, str2));
        }
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2458a(Collection<Connection.AbstractC21195b> collection) {
        C21220c.m2336a(collection, "Data collection must not be null");
        for (Connection.AbstractC21195b bVar : collection) {
            this.f65839i.mo2403a(bVar);
        }
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: d */
    public Connection.AbstractC21195b mo2433d(String str) {
        C21220c.m2334a(str, "Data key must not be empty");
        for (Connection.AbstractC21195b bVar : mo2434d().mo2382m()) {
            if (bVar.mo2421a().equals(str)) {
                return bVar;
            }
        }
        return null;
    }

    @Override // org.jsoup.Connection
    /* renamed from: e */
    public Connection mo2431e(String str) {
        this.f65839i.mo2388h(str);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: b */
    public Connection mo2446b(String str, String str2) {
        this.f65839i.mo2376a(str, str2);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: b */
    public Connection mo2444b(Map<String, String> map) {
        C21220c.m2336a(map, "Header map must not be null");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f65839i.mo2376a(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: c */
    public Connection mo2439c(String str, String str2) {
        this.f65839i.mo2357d(str, str2);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: c */
    public Connection mo2437c(Map<String, String> map) {
        C21220c.m2336a(map, "Cookie map must not be null");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f65839i.mo2357d(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2452a(C21350e eVar) {
        this.f65839i.mo2401a(eVar);
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Document mo2467a() throws IOException {
        this.f65839i.mo2371a(Connection.Method.GET);
        mo2441c();
        return this.f65840j.mo2344j();
    }

    @Override // org.jsoup.Connection
    /* renamed from: b */
    public Document mo2449b() throws IOException {
        this.f65839i.mo2371a(Connection.Method.POST);
        mo2441c();
        return this.f65840j.mo2344j();
    }

    @Override // org.jsoup.Connection
    /* renamed from: c */
    public Connection.AbstractC21197d mo2441c() throws IOException {
        this.f65840j = C21219d.m2370a(this.f65839i);
        return this.f65840j;
    }

    @Override // org.jsoup.Connection
    /* renamed from: d */
    public Connection.AbstractC21196c mo2434d() {
        return this.f65839i;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2454a(Connection.AbstractC21196c cVar) {
        this.f65839i = cVar;
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: e */
    public Connection.AbstractC21197d mo2432e() {
        return this.f65840j;
    }

    @Override // org.jsoup.Connection
    /* renamed from: a */
    public Connection mo2453a(Connection.AbstractC21197d dVar) {
        this.f65840j = dVar;
        return this;
    }

    @Override // org.jsoup.Connection
    /* renamed from: f */
    public Connection mo2430f(String str) {
        this.f65839i.mo2386i(str);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.jsoup.helper.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21216a<T extends Connection.AbstractC21194a> implements Connection.AbstractC21194a<T> {

        /* renamed from: a */
        URL f65841a;

        /* renamed from: b */
        Connection.Method f65842b;

        /* renamed from: c */
        Map<String, List<String>> f65843c;

        /* renamed from: d */
        Map<String, String> f65844d;

        private AbstractC21216a() {
            this.f65843c = new LinkedHashMap();
            this.f65844d = new LinkedHashMap();
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public URL mo2378a() {
            return this.f65841a;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public T mo2373a(URL url) {
            C21220c.m2336a(url, "URL must not be null");
            this.f65841a = url;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public Connection.Method mo2367b() {
            return this.f65842b;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public T mo2371a(Connection.Method method) {
            C21220c.m2336a(method, "Method must not be null");
            this.f65842b = method;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public String mo2377a(String str) {
            C21220c.m2336a((Object) str, "Header name must not be null");
            List<String> i = m2423i(str);
            if (i.size() > 0) {
                return C21201c.m2520a(i, ", ");
            }
            return null;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public T mo2365b(String str, String str2) {
            C21220c.m2335a(str);
            if (str2 == null) {
                str2 = "";
            }
            List<String> b = mo2366b(str);
            if (b.isEmpty()) {
                b = new ArrayList<>();
                this.f65843c.put(str, b);
            }
            b.add(m2424h(str2));
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public List<String> mo2366b(String str) {
            C21220c.m2335a(str);
            return m2423i(str);
        }

        /* renamed from: h */
        private static String m2424h(String str) {
            try {
                byte[] bytes = str.getBytes(C20975u.f65395d);
                return !m2425a(bytes) ? str : new String(bytes, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return str;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
            if ((((r8[1] & 255) == 187) & ((r8[2] & 255) == 191)) != false) goto L17;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean m2425a(byte[] r8) {
            /*
                int r0 = r8.length
                r1 = 3
                r2 = 1
                r3 = 0
                if (r0 < r1) goto L29
                r0 = r8[r3]
                r0 = r0 & 255(0xff, float:3.57E-43)
                r4 = 239(0xef, float:3.35E-43)
                if (r0 != r4) goto L29
                r0 = r8[r2]
                r0 = r0 & 255(0xff, float:3.57E-43)
                r4 = 187(0xbb, float:2.62E-43)
                if (r0 != r4) goto L18
                r0 = 1
                goto L19
            L18:
                r0 = 0
            L19:
                r4 = 2
                r4 = r8[r4]
                r4 = r4 & 255(0xff, float:3.57E-43)
                r5 = 191(0xbf, float:2.68E-43)
                if (r4 != r5) goto L24
                r4 = 1
                goto L25
            L24:
                r4 = 0
            L25:
                r0 = r0 & r4
                if (r0 == 0) goto L29
                goto L2a
            L29:
                r1 = 0
            L2a:
                int r0 = r8.length
            L2b:
                if (r1 >= r0) goto L61
                r4 = r8[r1]
                r5 = r4 & 128(0x80, float:1.794E-43)
                if (r5 != 0) goto L34
                goto L5e
            L34:
                r5 = r4 & 224(0xe0, float:3.14E-43)
                r6 = 192(0xc0, float:2.69E-43)
                if (r5 != r6) goto L3d
                int r4 = r1 + 1
                goto L4e
            L3d:
                r5 = r4 & 240(0xf0, float:3.36E-43)
                r7 = 224(0xe0, float:3.14E-43)
                if (r5 != r7) goto L46
                int r4 = r1 + 2
                goto L4e
            L46:
                r4 = r4 & 248(0xf8, float:3.48E-43)
                r5 = 240(0xf0, float:3.36E-43)
                if (r4 != r5) goto L60
                int r4 = r1 + 3
            L4e:
                int r5 = r8.length
                if (r4 < r5) goto L52
                return r3
            L52:
                if (r1 >= r4) goto L5e
                int r1 = r1 + 1
                r5 = r8[r1]
                r5 = r5 & r6
                r7 = 128(0x80, float:1.794E-43)
                if (r5 == r7) goto L52
                return r3
            L5e:
                int r1 = r1 + r2
                goto L2b
            L60:
                return r3
            L61:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.C21214b.AbstractC21216a.m2425a(byte[]):boolean");
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public T mo2376a(String str, String str2) {
            C21220c.m2334a(str, "Header name must not be empty");
            mo2358d(str);
            mo2365b(str, str2);
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public boolean mo2362c(String str) {
            C21220c.m2334a(str, "Header name must not be empty");
            return !m2423i(str).isEmpty();
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public boolean mo2361c(String str, String str2) {
            C21220c.m2335a(str);
            C21220c.m2335a(str2);
            for (String str3 : mo2366b(str)) {
                if (str2.equalsIgnoreCase(str3)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public T mo2358d(String str) {
            C21220c.m2334a(str, "Header name must not be empty");
            Map.Entry<String, List<String>> j = m2422j(str);
            if (j != null) {
                this.f65843c.remove(j.getKey());
            }
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public Map<String, String> mo2363c() {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f65843c.size());
            for (Map.Entry<String, List<String>> entry : this.f65843c.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value.size() > 0) {
                    linkedHashMap.put(key, value.get(0));
                }
            }
            return linkedHashMap;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public Map<String, List<String>> mo2359d() {
            return this.f65843c;
        }

        /* renamed from: i */
        private List<String> m2423i(String str) {
            C21220c.m2337a((Object) str);
            for (Map.Entry<String, List<String>> entry : this.f65843c.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
            return Collections.emptyList();
        }

        /* renamed from: j */
        private Map.Entry<String, List<String>> m2422j(String str) {
            String a = C21200b.m2531a(str);
            for (Map.Entry<String, List<String>> entry : this.f65843c.entrySet()) {
                if (C21200b.m2531a(entry.getKey()).equals(a)) {
                    return entry;
                }
            }
            return null;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: e */
        public String mo2354e(String str) {
            C21220c.m2334a(str, "Cookie name must not be empty");
            return this.f65844d.get(str);
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public T mo2357d(String str, String str2) {
            C21220c.m2334a(str, "Cookie name must not be empty");
            C21220c.m2336a((Object) str2, "Cookie value must not be null");
            this.f65844d.put(str, str2);
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: f */
        public boolean mo2351f(String str) {
            C21220c.m2334a(str, "Cookie name must not be empty");
            return this.f65844d.containsKey(str);
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: g */
        public T mo2349g(String str) {
            C21220c.m2334a(str, "Cookie name must not be empty");
            this.f65844d.remove(str);
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21194a
        /* renamed from: e */
        public Map<String, String> mo2355e() {
            return this.f65844d;
        }
    }

    /* renamed from: org.jsoup.helper.b$c */
    /* loaded from: classes.dex */
    public static class C21218c extends AbstractC21216a<Connection.AbstractC21196c> implements Connection.AbstractC21196c {

        /* renamed from: e */
        private Proxy f65849e;

        /* renamed from: p */
        private SSLSocketFactory f65860p;

        /* renamed from: j */
        private String f65854j = null;

        /* renamed from: k */
        private boolean f65855k = false;

        /* renamed from: l */
        private boolean f65856l = false;

        /* renamed from: n */
        private boolean f65858n = false;

        /* renamed from: o */
        private String f65859o = "UTF-8";

        /* renamed from: f */
        private int f65850f = BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH;

        /* renamed from: g */
        private int f65851g = 2097152;

        /* renamed from: h */
        private boolean f65852h = true;

        /* renamed from: i */
        private Collection<Connection.AbstractC21195b> f65853i = new ArrayList();

        /* renamed from: m */
        private C21350e f65857m = C21350e.m1792e();

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ String mo2377a(String str) {
            return super.mo2377a(str);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ URL mo2378a() {
            return super.mo2378a();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$c] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Connection.AbstractC21196c mo2376a(String str, String str2) {
            return super.mo2376a(str, str2);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$c] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Connection.AbstractC21196c mo2373a(URL url) {
            return super.mo2373a(url);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$c] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Connection.AbstractC21196c mo2371a(Connection.Method method) {
            return super.mo2371a(method);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ List mo2366b(String str) {
            return super.mo2366b(str);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Connection.Method mo2367b() {
            return super.mo2367b();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$c] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Connection.AbstractC21196c mo2365b(String str, String str2) {
            return super.mo2365b(str, str2);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public /* bridge */ /* synthetic */ Map mo2363c() {
            return super.mo2363c();
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public /* bridge */ /* synthetic */ boolean mo2362c(String str) {
            return super.mo2362c(str);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public /* bridge */ /* synthetic */ boolean mo2361c(String str, String str2) {
            return super.mo2361c(str, str2);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public /* bridge */ /* synthetic */ Map mo2359d() {
            return super.mo2359d();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$c] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public /* bridge */ /* synthetic */ Connection.AbstractC21196c mo2358d(String str) {
            return super.mo2358d(str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$c] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public /* bridge */ /* synthetic */ Connection.AbstractC21196c mo2357d(String str, String str2) {
            return super.mo2357d(str, str2);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: e */
        public /* bridge */ /* synthetic */ String mo2354e(String str) {
            return super.mo2354e(str);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: e */
        public /* bridge */ /* synthetic */ Map mo2355e() {
            return super.mo2355e();
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: f */
        public /* bridge */ /* synthetic */ boolean mo2351f(String str) {
            return super.mo2351f(str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$c] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: g */
        public /* bridge */ /* synthetic */ Connection.AbstractC21196c mo2349g(String str) {
            return super.mo2349g(str);
        }

        C21218c() {
            super();
            this.f65842b = Connection.Method.GET;
            mo2365b("Accept-Encoding", "gzip");
            mo2365b("User-Agent", C21214b.f65832b);
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: f */
        public Proxy mo2391f() {
            return this.f65849e;
        }

        /* renamed from: b */
        public C21218c mo2405a(Proxy proxy) {
            this.f65849e = proxy;
            return this;
        }

        /* renamed from: b */
        public C21218c mo2406a(String str, int i) {
            this.f65849e = new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(str, i));
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: g */
        public int mo2390g() {
            return this.f65850f;
        }

        /* renamed from: c */
        public C21218c mo2407a(int i) {
            C21220c.m2332a(i >= 0, "Timeout milliseconds must be 0 (infinite) or greater");
            this.f65850f = i;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: h */
        public int mo2389h() {
            return this.f65851g;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: b */
        public Connection.AbstractC21196c mo2399b(int i) {
            C21220c.m2332a(i >= 0, "maxSize must be 0 (unlimited) or larger");
            this.f65851g = i;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: i */
        public boolean mo2387i() {
            return this.f65852h;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: a */
        public Connection.AbstractC21196c mo2400a(boolean z) {
            this.f65852h = z;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: j */
        public boolean mo2385j() {
            return this.f65855k;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: l */
        public SSLSocketFactory mo2383l() {
            return this.f65860p;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: a */
        public void mo2404a(SSLSocketFactory sSLSocketFactory) {
            this.f65860p = sSLSocketFactory;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: b */
        public Connection.AbstractC21196c mo2394b(boolean z) {
            this.f65855k = z;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: k */
        public boolean mo2384k() {
            return this.f65856l;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: c */
        public Connection.AbstractC21196c mo2392c(boolean z) {
            this.f65856l = z;
            return this;
        }

        /* renamed from: b */
        public C21218c mo2403a(Connection.AbstractC21195b bVar) {
            C21220c.m2336a(bVar, "Key val must not be null");
            this.f65853i.add(bVar);
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: m */
        public Collection<Connection.AbstractC21195b> mo2382m() {
            return this.f65853i;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: h */
        public Connection.AbstractC21196c mo2388h(String str) {
            this.f65854j = str;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: n */
        public String mo2381n() {
            return this.f65854j;
        }

        /* renamed from: b */
        public C21218c mo2401a(C21350e eVar) {
            this.f65857m = eVar;
            this.f65858n = true;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: o */
        public C21350e mo2380o() {
            return this.f65857m;
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: i */
        public Connection.AbstractC21196c mo2386i(String str) {
            C21220c.m2336a((Object) str, "Charset must not be null");
            if (Charset.isSupported(str)) {
                this.f65859o = str;
                return this;
            }
            throw new IllegalCharsetNameException(str);
        }

        @Override // org.jsoup.Connection.AbstractC21196c
        /* renamed from: p */
        public String mo2379p() {
            return this.f65859o;
        }
    }

    /* renamed from: org.jsoup.helper.b$d */
    /* loaded from: classes.dex */
    public static class C21219d extends AbstractC21216a<Connection.AbstractC21197d> implements Connection.AbstractC21197d {

        /* renamed from: e */
        private static final int f65861e = 20;

        /* renamed from: f */
        private static final String f65862f = "Location";

        /* renamed from: r */
        private static final Pattern f65863r = Pattern.compile("(application|text)/\\w*\\+?xml.*");

        /* renamed from: g */
        private int f65864g;

        /* renamed from: h */
        private String f65865h;

        /* renamed from: i */
        private ByteBuffer f65866i;

        /* renamed from: j */
        private InputStream f65867j;

        /* renamed from: k */
        private HttpURLConnection f65868k;

        /* renamed from: l */
        private String f65869l;

        /* renamed from: m */
        private String f65870m;

        /* renamed from: n */
        private boolean f65871n;

        /* renamed from: o */
        private boolean f65872o;

        /* renamed from: p */
        private int f65873p;

        /* renamed from: q */
        private Connection.AbstractC21196c f65874q;

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ String mo2377a(String str) {
            return super.mo2377a(str);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ URL mo2378a() {
            return super.mo2378a();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$d] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Connection.AbstractC21197d mo2376a(String str, String str2) {
            return super.mo2376a(str, str2);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$d] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Connection.AbstractC21197d mo2373a(URL url) {
            return super.mo2373a(url);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$d] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Connection.AbstractC21197d mo2371a(Connection.Method method) {
            return super.mo2371a(method);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ List mo2366b(String str) {
            return super.mo2366b(str);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Connection.Method mo2367b() {
            return super.mo2367b();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$d] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Connection.AbstractC21197d mo2365b(String str, String str2) {
            return super.mo2365b(str, str2);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public /* bridge */ /* synthetic */ Map mo2363c() {
            return super.mo2363c();
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public /* bridge */ /* synthetic */ boolean mo2362c(String str) {
            return super.mo2362c(str);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: c */
        public /* bridge */ /* synthetic */ boolean mo2361c(String str, String str2) {
            return super.mo2361c(str, str2);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public /* bridge */ /* synthetic */ Map mo2359d() {
            return super.mo2359d();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$d] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public /* bridge */ /* synthetic */ Connection.AbstractC21197d mo2358d(String str) {
            return super.mo2358d(str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$d] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: d */
        public /* bridge */ /* synthetic */ Connection.AbstractC21197d mo2357d(String str, String str2) {
            return super.mo2357d(str, str2);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: e */
        public /* bridge */ /* synthetic */ String mo2354e(String str) {
            return super.mo2354e(str);
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: e */
        public /* bridge */ /* synthetic */ Map mo2355e() {
            return super.mo2355e();
        }

        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: f */
        public /* bridge */ /* synthetic */ boolean mo2351f(String str) {
            return super.mo2351f(str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [org.jsoup.Connection$a, org.jsoup.Connection$d] */
        @Override // org.jsoup.helper.C21214b.AbstractC21216a, org.jsoup.Connection.AbstractC21194a
        /* renamed from: g */
        public /* bridge */ /* synthetic */ Connection.AbstractC21197d mo2349g(String str) {
            return super.mo2349g(str);
        }

        C21219d() {
            super();
            this.f65871n = false;
            this.f65872o = false;
            this.f65873p = 0;
        }

        private C21219d(C21219d dVar) throws IOException {
            super();
            this.f65871n = false;
            this.f65872o = false;
            this.f65873p = 0;
            if (dVar != null) {
                this.f65873p = dVar.f65873p + 1;
                if (this.f65873p >= 20) {
                    throw new IOException(String.format("Too many redirects occurred trying to load URL %s", dVar.mo2378a()));
                }
            }
        }

        /* renamed from: a */
        static C21219d m2370a(Connection.AbstractC21196c cVar) throws IOException {
            return m2368a(cVar, (C21219d) null);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(11:8|(1:10)(1:11)|(1:13)|14|(9:(1:(9:20|22|96|23|(1:25)|26|98|27|(2:45|(2:88|89)(6:51|(2:60|61)|70|(1:85)(5:74|(1:76)(1:77)|78|(1:80)(2:81|(1:83))|84)|86|87))(9:31|(1:33)|34|(1:38)|39|(2:42|40)|99|43|44)))(1:18)|98|27|(1:29)|45|(1:47)|49|88|89)|21|22|96|23|(0)|26) */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0162, code lost:
            if (org.jsoup.helper.C21214b.C21219d.f65863r.matcher(r10).matches() == false) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x0166, code lost:
            if ((r9 instanceof org.jsoup.helper.C21214b.C21218c) == false) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x016f, code lost:
            if (((org.jsoup.helper.C21214b.C21218c) r9).f65858n != false) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0171, code lost:
            r9.mo2401a(org.jsoup.parser.C21350e.m1791f());
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x01fd, code lost:
            r9 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x01fe, code lost:
            r5 = null;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x008b A[Catch: IOException -> 0x01fd, TryCatch #0 {IOException -> 0x01fd, blocks: (B:23:0x0082, B:25:0x008b, B:26:0x0092), top: B:96:0x0082 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        static org.jsoup.helper.C21214b.C21219d m2368a(org.jsoup.Connection.AbstractC21196c r9, org.jsoup.helper.C21214b.C21219d r10) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 519
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.C21214b.C21219d.m2368a(org.jsoup.Connection$c, org.jsoup.helper.b$d):org.jsoup.helper.b$d");
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: f */
        public int mo2352f() {
            return this.f65864g;
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: g */
        public String mo2350g() {
            return this.f65865h;
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: h */
        public String mo2348h() {
            return this.f65869l;
        }

        /* renamed from: i */
        public C21219d mo2347h(String str) {
            this.f65869l = str;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: i */
        public String mo2346i() {
            return this.f65870m;
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: j */
        public Document mo2344j() throws IOException {
            C21220c.m2332a(this.f65871n, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
            ByteBuffer byteBuffer = this.f65866i;
            if (byteBuffer != null) {
                this.f65867j = new ByteArrayInputStream(byteBuffer.array());
                this.f65872o = false;
            }
            C21220c.m2327b(this.f65872o, "Input stream already read and parsed, cannot re-read.");
            Document b = C21212a.m2471b(this.f65867j, this.f65869l, this.f65841a.toExternalForm(), this.f65874q.mo2380o());
            this.f65869l = b.m2293p().m2283b().name();
            this.f65872o = true;
            m2338p();
            return b;
        }

        /* renamed from: o */
        private void m2339o() {
            C21220c.m2332a(this.f65871n, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            if (this.f65866i == null) {
                C21220c.m2327b(this.f65872o, "Request has already been read (with .parse())");
                try {
                    try {
                        this.f65866i = C21212a.m2478a(this.f65867j, this.f65874q.mo2389h());
                    } catch (IOException e) {
                        throw new UncheckedIOException(e);
                    }
                } finally {
                    this.f65872o = true;
                    m2338p();
                }
            }
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: k */
        public String mo2343k() {
            String str;
            m2339o();
            String str2 = this.f65869l;
            if (str2 == null) {
                str = Charset.forName("UTF-8").decode(this.f65866i).toString();
            } else {
                str = Charset.forName(str2).decode(this.f65866i).toString();
            }
            this.f65866i.rewind();
            return str;
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: l */
        public byte[] mo2342l() {
            m2339o();
            return this.f65866i.array();
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: m */
        public Connection.AbstractC21197d mo2341m() {
            m2339o();
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21197d
        /* renamed from: n */
        public BufferedInputStream mo2340n() {
            C21220c.m2332a(this.f65871n, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            C21220c.m2327b(this.f65872o, "Request has already been read");
            this.f65872o = true;
            return C21199a.m2532a(this.f65867j, 32768, this.f65874q.mo2389h());
        }

        /* renamed from: b */
        private static HttpURLConnection m2364b(Connection.AbstractC21196c cVar) throws IOException {
            URLConnection uRLConnection;
            if (cVar.mo2391f() == null) {
                uRLConnection = cVar.mo2378a().openConnection();
            } else {
                uRLConnection = cVar.mo2378a().openConnection(cVar.mo2391f());
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setRequestMethod(cVar.mo2367b().name());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(cVar.mo2390g());
            httpURLConnection.setReadTimeout(cVar.mo2390g() / 2);
            if (cVar.mo2383l() != null && (httpURLConnection instanceof HttpsURLConnection)) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(cVar.mo2383l());
            }
            if (cVar.mo2367b().hasBody()) {
                httpURLConnection.setDoOutput(true);
            }
            if (cVar.mo2355e().size() > 0) {
                httpURLConnection.addRequestProperty("Cookie", m2356d(cVar));
            }
            for (Map.Entry<String, List<String>> entry : cVar.mo2359d().entrySet()) {
                for (String str : entry.getValue()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), str);
                }
            }
            return httpURLConnection;
        }

        /* renamed from: p */
        private void m2338p() {
            InputStream inputStream = this.f65867j;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.f65867j = null;
                    throw th;
                }
                this.f65867j = null;
            }
            HttpURLConnection httpURLConnection = this.f65868k;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                this.f65868k = null;
            }
        }

        /* renamed from: a */
        private void m2374a(HttpURLConnection httpURLConnection, C21219d dVar) throws IOException {
            this.f65868k = httpURLConnection;
            this.f65842b = Connection.Method.valueOf(httpURLConnection.getRequestMethod());
            this.f65841a = httpURLConnection.getURL();
            this.f65864g = httpURLConnection.getResponseCode();
            this.f65865h = httpURLConnection.getResponseMessage();
            this.f65870m = httpURLConnection.getContentType();
            m2372a(m2375a(httpURLConnection));
            if (dVar != null) {
                for (Map.Entry entry : dVar.mo2355e().entrySet()) {
                    if (!mo2351f((String) entry.getKey())) {
                        mo2357d((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                dVar.m2338p();
            }
        }

        /* renamed from: a */
        private static LinkedHashMap<String, List<String>> m2375a(HttpURLConnection httpURLConnection) {
            LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap<>();
            int i = 0;
            while (true) {
                String headerFieldKey = httpURLConnection.getHeaderFieldKey(i);
                String headerField = httpURLConnection.getHeaderField(i);
                if (headerFieldKey == null && headerField == null) {
                    return linkedHashMap;
                }
                i++;
                if (!(headerFieldKey == null || headerField == null)) {
                    if (linkedHashMap.containsKey(headerFieldKey)) {
                        linkedHashMap.get(headerFieldKey).add(headerField);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(headerField);
                        linkedHashMap.put(headerFieldKey, arrayList);
                    }
                }
            }
        }

        /* renamed from: a */
        void m2372a(Map<String, List<String>> map) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    List<String> value = entry.getValue();
                    if (key.equalsIgnoreCase(C20552k.f63511ag)) {
                        for (String str : value) {
                            if (str != null) {
                                C21352g gVar = new C21352g(str);
                                String trim = gVar.m1753h("=").trim();
                                String trim2 = gVar.m1757f(C2794j.f5764b).trim();
                                if (trim.length() > 0) {
                                    mo2357d(trim, trim2);
                                }
                            }
                        }
                    }
                    for (String str2 : value) {
                        mo2365b(key, str2);
                    }
                }
            }
        }

        /* renamed from: c */
        private static String m2360c(Connection.AbstractC21196c cVar) {
            if (cVar.mo2362c("Content-Type")) {
                if (cVar.mo2377a("Content-Type").contains(C21214b.f65834d) && !cVar.mo2377a("Content-Type").contains("boundary")) {
                    String b = C21212a.m2472b();
                    cVar.mo2376a("Content-Type", "multipart/form-data; boundary=" + b);
                    return b;
                }
            } else if (C21214b.m2436c(cVar)) {
                String b2 = C21212a.m2472b();
                cVar.mo2376a("Content-Type", "multipart/form-data; boundary=" + b2);
                return b2;
            } else {
                cVar.mo2376a("Content-Type", "application/x-www-form-urlencoded; charset=" + cVar.mo2379p());
            }
            return null;
        }

        /* renamed from: a */
        private static void m2369a(Connection.AbstractC21196c cVar, OutputStream outputStream, String str) throws IOException {
            Collection<Connection.AbstractC21195b> m = cVar.mo2382m();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, cVar.mo2379p()));
            if (str != null) {
                for (Connection.AbstractC21195b bVar : m) {
                    bufferedWriter.write("--");
                    bufferedWriter.write(str);
                    bufferedWriter.write("\r\n");
                    bufferedWriter.write("Content-Disposition: form-data; name=\"");
                    bufferedWriter.write(C21214b.m2426j(bVar.mo2421a()));
                    bufferedWriter.write("\"");
                    if (bVar.mo2411d()) {
                        bufferedWriter.write("; filename=\"");
                        bufferedWriter.write(C21214b.m2426j(bVar.mo2416b()));
                        bufferedWriter.write("\"\r\nContent-Type: ");
                        bufferedWriter.write(bVar.mo2409e() != null ? bVar.mo2409e() : "application/octet-stream");
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.flush();
                        C21212a.m2477a(bVar.mo2413c(), outputStream);
                        outputStream.flush();
                    } else {
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.write(bVar.mo2416b());
                    }
                    bufferedWriter.write("\r\n");
                }
                bufferedWriter.write("--");
                bufferedWriter.write(str);
                bufferedWriter.write("--");
            } else if (cVar.mo2381n() != null) {
                bufferedWriter.write(cVar.mo2381n());
            } else {
                boolean z = true;
                for (Connection.AbstractC21195b bVar2 : m) {
                    if (!z) {
                        bufferedWriter.append(C19749ac.f60353c);
                    } else {
                        z = false;
                    }
                    bufferedWriter.write(URLEncoder.encode(bVar2.mo2421a(), cVar.mo2379p()));
                    bufferedWriter.write(61);
                    bufferedWriter.write(URLEncoder.encode(bVar2.mo2416b(), cVar.mo2379p()));
                }
            }
            bufferedWriter.close();
        }

        /* renamed from: d */
        private static String m2356d(Connection.AbstractC21196c cVar) {
            StringBuilder a = C21201c.m2528a();
            boolean z = true;
            for (Map.Entry<String, String> entry : cVar.mo2355e().entrySet()) {
                if (!z) {
                    a.append("; ");
                } else {
                    z = false;
                }
                a.append(entry.getKey());
                a.append('=');
                a.append(entry.getValue());
            }
            return C21201c.m2523a(a);
        }

        /* renamed from: e */
        private static void m2353e(Connection.AbstractC21196c cVar) throws IOException {
            boolean z;
            URL a = cVar.mo2378a();
            StringBuilder a2 = C21201c.m2528a();
            a2.append(a.getProtocol());
            a2.append("://");
            a2.append(a.getAuthority());
            a2.append(a.getPath());
            a2.append("?");
            if (a.getQuery() != null) {
                a2.append(a.getQuery());
                z = false;
            } else {
                z = true;
            }
            for (Connection.AbstractC21195b bVar : cVar.mo2382m()) {
                C21220c.m2327b(bVar.mo2411d(), "InputStream data not supported in URL query string.");
                if (!z) {
                    a2.append(C19749ac.f60353c);
                } else {
                    z = false;
                }
                a2.append(URLEncoder.encode(bVar.mo2421a(), "UTF-8"));
                a2.append('=');
                a2.append(URLEncoder.encode(bVar.mo2416b(), "UTF-8"));
            }
            cVar.mo2373a(new URL(C21201c.m2523a(a2)));
            cVar.mo2382m().clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m2436c(Connection.AbstractC21196c cVar) {
        for (Connection.AbstractC21195b bVar : cVar.mo2382m()) {
            if (bVar.mo2411d()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: org.jsoup.helper.b$b */
    /* loaded from: classes.dex */
    public static class C21217b implements Connection.AbstractC21195b {

        /* renamed from: a */
        private String f65845a;

        /* renamed from: b */
        private String f65846b;

        /* renamed from: c */
        private InputStream f65847c;

        /* renamed from: d */
        private String f65848d;

        /* renamed from: a */
        public static C21217b m2418a(String str, String str2) {
            return new C21217b().mo2419a(str).mo2414b(str2);
        }

        /* renamed from: a */
        public static C21217b m2417a(String str, String str2, InputStream inputStream) {
            return new C21217b().mo2419a(str).mo2414b(str2).mo2420a(inputStream);
        }

        private C21217b() {
        }

        /* renamed from: d */
        public C21217b mo2419a(String str) {
            C21220c.m2334a(str, "Data key must not be empty");
            this.f65845a = str;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21195b
        /* renamed from: a */
        public String mo2421a() {
            return this.f65845a;
        }

        /* renamed from: e */
        public C21217b mo2414b(String str) {
            C21220c.m2336a((Object) str, "Data value must not be null");
            this.f65846b = str;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21195b
        /* renamed from: b */
        public String mo2416b() {
            return this.f65846b;
        }

        /* renamed from: b */
        public C21217b mo2420a(InputStream inputStream) {
            C21220c.m2336a((Object) this.f65846b, "Data input stream must not be null");
            this.f65847c = inputStream;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21195b
        /* renamed from: c */
        public InputStream mo2413c() {
            return this.f65847c;
        }

        @Override // org.jsoup.Connection.AbstractC21195b
        /* renamed from: d */
        public boolean mo2411d() {
            return this.f65847c != null;
        }

        @Override // org.jsoup.Connection.AbstractC21195b
        /* renamed from: c */
        public Connection.AbstractC21195b mo2412c(String str) {
            C21220c.m2335a(str);
            this.f65848d = str;
            return this;
        }

        @Override // org.jsoup.Connection.AbstractC21195b
        /* renamed from: e */
        public String mo2409e() {
            return this.f65848d;
        }

        public String toString() {
            return this.f65845a + "=" + this.f65846b;
        }
    }
}
