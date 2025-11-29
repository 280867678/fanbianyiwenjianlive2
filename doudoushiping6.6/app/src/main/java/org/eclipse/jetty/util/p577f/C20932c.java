package org.eclipse.jetty.util.p577f;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.security.InvalidParameterException;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.Security;
import java.security.cert.CRL;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.net.ssl.CertPathTrustManagerParameters;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;
import org.eclipse.jetty.util.security.C20969b;
import org.eclipse.jetty.util.security.C20970c;
import org.eclipse.jetty.util.security.Password;

/* renamed from: org.eclipse.jetty.util.f.c */
/* loaded from: classes.dex */
public class C20932c extends AbstractC20884a {

    /* renamed from: b */
    public static final String f65177b;

    /* renamed from: c */
    public static final String f65178c;

    /* renamed from: d */
    public static final String f65179d;

    /* renamed from: e */
    public static final String f65180e = "org.eclipse.jetty.ssl.keypassword";

    /* renamed from: f */
    public static final String f65181f = "org.eclipse.jetty.ssl.password";

    /* renamed from: A */
    private String f65183A;

    /* renamed from: B */
    private String f65184B;

    /* renamed from: C */
    private String f65185C;

    /* renamed from: D */
    private String f65186D;

    /* renamed from: E */
    private String f65187E;

    /* renamed from: F */
    private boolean f65188F;

    /* renamed from: G */
    private boolean f65189G;

    /* renamed from: H */
    private int f65190H;

    /* renamed from: I */
    private String f65191I;

    /* renamed from: J */
    private boolean f65192J;

    /* renamed from: K */
    private boolean f65193K;

    /* renamed from: L */
    private String f65194L;

    /* renamed from: M */
    private KeyStore f65195M;

    /* renamed from: N */
    private KeyStore f65196N;

    /* renamed from: O */
    private boolean f65197O;

    /* renamed from: P */
    private int f65198P;

    /* renamed from: Q */
    private int f65199Q;

    /* renamed from: R */
    private SSLContext f65200R;

    /* renamed from: S */
    private boolean f65201S;

    /* renamed from: h */
    private final Set<String> f65202h;

    /* renamed from: i */
    private Set<String> f65203i;

    /* renamed from: j */
    private final Set<String> f65204j;

    /* renamed from: k */
    private Set<String> f65205k;

    /* renamed from: l */
    private String f65206l;

    /* renamed from: m */
    private String f65207m;

    /* renamed from: n */
    private String f65208n;

    /* renamed from: o */
    private InputStream f65209o;

    /* renamed from: p */
    private String f65210p;

    /* renamed from: q */
    private String f65211q;

    /* renamed from: r */
    private String f65212r;

    /* renamed from: s */
    private String f65213s;

    /* renamed from: t */
    private InputStream f65214t;

    /* renamed from: u */
    private boolean f65215u;

    /* renamed from: v */
    private boolean f65216v;

    /* renamed from: w */
    private boolean f65217w;

    /* renamed from: x */
    private transient Password f65218x;

    /* renamed from: y */
    private transient Password f65219y;

    /* renamed from: z */
    private transient Password f65220z;

    /* renamed from: a */
    public static final TrustManager[] f65176a = {new X509TrustManager() { // from class: org.eclipse.jetty.util.f.c.1
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }};

    /* renamed from: g */
    private static final AbstractC20904e f65182g = C20902d.m3444a(C20932c.class);

    static {
        String str = "SunX509";
        f65177b = Security.getProperty("ssl.KeyManagerFactory.algorithm") == null ? str : Security.getProperty("ssl.KeyManagerFactory.algorithm");
        if (Security.getProperty("ssl.TrustManagerFactory.algorithm") != null) {
            str = Security.getProperty("ssl.TrustManagerFactory.algorithm");
        }
        f65178c = str;
        f65179d = System.getProperty("user.home") + File.separator + ".keystore";
    }

    public C20932c() {
        this.f65202h = new LinkedHashSet();
        this.f65203i = null;
        this.f65204j = new LinkedHashSet();
        this.f65205k = null;
        this.f65208n = "JKS";
        this.f65213s = "JKS";
        this.f65215u = false;
        this.f65216v = false;
        this.f65217w = true;
        this.f65184B = "TLS";
        this.f65186D = f65177b;
        this.f65187E = f65178c;
        this.f65190H = -1;
        this.f65192J = false;
        this.f65193K = false;
        this.f65197O = true;
        this.f65201S = true;
    }

    public C20932c(boolean z) {
        this.f65202h = new LinkedHashSet();
        this.f65203i = null;
        this.f65204j = new LinkedHashSet();
        this.f65205k = null;
        this.f65208n = "JKS";
        this.f65213s = "JKS";
        this.f65215u = false;
        this.f65216v = false;
        this.f65217w = true;
        this.f65184B = "TLS";
        this.f65186D = f65177b;
        this.f65187E = f65178c;
        this.f65190H = -1;
        this.f65192J = false;
        this.f65193K = false;
        this.f65197O = true;
        this.f65201S = z;
    }

    public C20932c(String str) {
        this.f65202h = new LinkedHashSet();
        this.f65203i = null;
        this.f65204j = new LinkedHashSet();
        this.f65205k = null;
        this.f65208n = "JKS";
        this.f65213s = "JKS";
        this.f65215u = false;
        this.f65216v = false;
        this.f65217w = true;
        this.f65184B = "TLS";
        this.f65186D = f65177b;
        this.f65187E = f65178c;
        this.f65190H = -1;
        this.f65192J = false;
        this.f65193K = false;
        this.f65197O = true;
        this.f65206l = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        String str;
        TrustManager[] trustManagerArr;
        if (this.f65200R == null) {
            SecureRandom secureRandom = null;
            if (this.f65195M == null && this.f65209o == null && this.f65206l == null && this.f65196N == null && this.f65214t == null && this.f65211q == null) {
                if (this.f65201S) {
                    f65182g.mo3394c("No keystore or trust store configured.  ACCEPTING UNTRUSTED CERTIFICATES!!!!!", new Object[0]);
                    trustManagerArr = f65176a;
                } else {
                    trustManagerArr = null;
                }
                String str2 = this.f65185C;
                SecureRandom secureRandom2 = str2 == null ? null : SecureRandom.getInstance(str2);
                this.f65200R = SSLContext.getInstance(this.f65184B);
                this.f65200R.init(null, trustManagerArr, secureRandom2);
                return;
            }
            m3305F();
            KeyStore D = m3307D();
            KeyStore E = m3306E();
            Collection<? extends CRL> r = m3227r(this.f65191I);
            if (this.f65188F && D != null) {
                if (this.f65210p == null) {
                    ArrayList list = Collections.list(D.aliases());
                    this.f65210p = list.size() == 1 ? (String) list.get(0) : null;
                }
                String str3 = this.f65210p;
                Certificate certificate = str3 == null ? null : D.getCertificate(str3);
                if (certificate == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("No certificate found in the keystore");
                    if (this.f65210p == null) {
                        str = "";
                    } else {
                        str = " for alias " + this.f65210p;
                    }
                    sb.append(str);
                    throw new Exception(sb.toString());
                }
                C20970c cVar = new C20970c(E, r);
                cVar.m3002a(this.f65190H);
                cVar.m2997a(this.f65192J);
                cVar.m2994b(this.f65193K);
                cVar.m3001a(this.f65194L);
                cVar.m2998a(D, certificate);
            }
            KeyManager[] a = m3288a(D);
            TrustManager[] a2 = m3287a(E, r);
            String str4 = this.f65185C;
            if (str4 != null) {
                secureRandom = SecureRandom.getInstance(str4);
            }
            String str5 = this.f65183A;
            this.f65200R = str5 == null ? SSLContext.getInstance(this.f65184B) : SSLContext.getInstance(this.f65184B, str5);
            this.f65200R.init(a, a2, secureRandom);
            SSLEngine O = m3296O();
            f65182g.mo3400b("Enabled Protocols {} of {}", Arrays.asList(O.getEnabledProtocols()), Arrays.asList(O.getSupportedProtocols()));
            if (f65182g.mo3403b()) {
                f65182g.mo3394c("Enabled Ciphers   {} of {}", Arrays.asList(O.getEnabledCipherSuites()), Arrays.asList(O.getSupportedCipherSuites()));
            }
        }
    }

    /* renamed from: a */
    public String[] m3295a() {
        Set<String> set = this.f65202h;
        return (String[]) set.toArray(new String[set.size()]);
    }

    /* renamed from: a */
    public void m3282a(String... strArr) {
        m3304G();
        this.f65202h.clear();
        this.f65202h.addAll(Arrays.asList(strArr));
    }

    /* renamed from: b */
    public void m3273b(String... strArr) {
        m3304G();
        this.f65202h.addAll(Arrays.asList(strArr));
    }

    /* renamed from: b */
    public String[] m3280b() {
        Set<String> set = this.f65203i;
        return (String[]) set.toArray(new String[set.size()]);
    }

    /* renamed from: c */
    public void m3266c(String... strArr) {
        m3304G();
        this.f65203i = new LinkedHashSet(Arrays.asList(strArr));
    }

    /* renamed from: c */
    public String[] m3271c() {
        Set<String> set = this.f65204j;
        return (String[]) set.toArray(new String[set.size()]);
    }

    /* renamed from: d */
    public void m3262d(String... strArr) {
        m3304G();
        this.f65204j.clear();
        this.f65204j.addAll(Arrays.asList(strArr));
    }

    /* renamed from: e */
    public void m3258e(String... strArr) {
        m3304G();
        this.f65204j.addAll(Arrays.asList(strArr));
    }

    /* renamed from: d */
    public String[] m3265d() {
        Set<String> set = this.f65205k;
        return (String[]) set.toArray(new String[set.size()]);
    }

    /* renamed from: f */
    public void m3254f(String... strArr) {
        m3304G();
        this.f65205k = new LinkedHashSet(Arrays.asList(strArr));
    }

    /* renamed from: e */
    public String m3261e() {
        return this.f65206l;
    }

    @Deprecated
    /* renamed from: f */
    public String m3257f() {
        return this.f65206l;
    }

    /* renamed from: a */
    public void m3291a(String str) {
        m3304G();
        this.f65206l = str;
    }

    @Deprecated
    /* renamed from: b */
    public void m3277b(String str) {
        m3304G();
        this.f65206l = str;
    }

    /* renamed from: g */
    public String m3253g() {
        return this.f65207m;
    }

    /* renamed from: c */
    public void m3269c(String str) {
        m3304G();
        this.f65207m = str;
    }

    /* renamed from: h */
    public String m3250h() {
        return this.f65208n;
    }

    /* renamed from: d */
    public void m3264d(String str) {
        m3304G();
        this.f65208n = str;
    }

    @Deprecated
    /* renamed from: i */
    public InputStream m3247i() {
        m3305F();
        return this.f65209o;
    }

    @Deprecated
    /* renamed from: a */
    public void m3293a(InputStream inputStream) {
        m3304G();
        this.f65209o = inputStream;
    }

    /* renamed from: j */
    public String m3244j() {
        return this.f65210p;
    }

    /* renamed from: e */
    public void m3260e(String str) {
        m3304G();
        this.f65210p = str;
    }

    /* renamed from: k */
    public String m3242k() {
        return this.f65211q;
    }

    /* renamed from: f */
    public void m3256f(String str) {
        m3304G();
        this.f65211q = str;
    }

    /* renamed from: l */
    public String m3240l() {
        return this.f65212r;
    }

    /* renamed from: g */
    public void m3252g(String str) {
        m3304G();
        this.f65212r = str;
    }

    /* renamed from: m */
    public String m3238m() {
        return this.f65213s;
    }

    /* renamed from: h */
    public void m3249h(String str) {
        m3304G();
        this.f65213s = str;
    }

    @Deprecated
    /* renamed from: n */
    public InputStream m3236n() {
        m3305F();
        return this.f65214t;
    }

    @Deprecated
    /* renamed from: b */
    public void m3278b(InputStream inputStream) {
        m3304G();
        this.f65214t = inputStream;
    }

    /* renamed from: o */
    public boolean m3234o() {
        return this.f65215u;
    }

    /* renamed from: a */
    public void m3283a(boolean z) {
        m3304G();
        this.f65215u = z;
    }

    /* renamed from: p */
    public boolean m3232p() {
        return this.f65216v;
    }

    /* renamed from: b */
    public void m3274b(boolean z) {
        m3304G();
        this.f65216v = z;
    }

    @Deprecated
    /* renamed from: q */
    public boolean m3230q() {
        return this.f65188F;
    }

    /* renamed from: r */
    public boolean m3228r() {
        return this.f65188F;
    }

    /* renamed from: c */
    public void m3267c(boolean z) {
        m3304G();
        this.f65188F = z;
    }

    /* renamed from: s */
    public boolean m3226s() {
        return this.f65189G;
    }

    /* renamed from: d */
    public void m3263d(boolean z) {
        m3304G();
        this.f65189G = z;
    }

    /* renamed from: t */
    public boolean m3224t() {
        return this.f65217w;
    }

    /* renamed from: e */
    public void m3259e(boolean z) {
        m3304G();
        this.f65217w = z;
    }

    /* renamed from: i */
    public void m3246i(String str) {
        m3304G();
        this.f65218x = Password.getPassword("org.eclipse.jetty.ssl.password", str, null);
    }

    /* renamed from: j */
    public void m3243j(String str) {
        m3304G();
        this.f65219y = Password.getPassword("org.eclipse.jetty.ssl.keypassword", str, null);
    }

    /* renamed from: k */
    public void m3241k(String str) {
        m3304G();
        this.f65220z = Password.getPassword("org.eclipse.jetty.ssl.password", str, null);
    }

    /* renamed from: u */
    public String m3223u() {
        return this.f65183A;
    }

    /* renamed from: l */
    public void m3239l(String str) {
        m3304G();
        this.f65183A = str;
    }

    /* renamed from: v */
    public String m3222v() {
        return this.f65184B;
    }

    /* renamed from: m */
    public void m3237m(String str) {
        m3304G();
        this.f65184B = str;
    }

    /* renamed from: w */
    public String m3221w() {
        return this.f65185C;
    }

    /* renamed from: n */
    public void m3235n(String str) {
        m3304G();
        this.f65185C = str;
    }

    /* renamed from: x */
    public String m3220x() {
        return this.f65186D;
    }

    /* renamed from: o */
    public void m3233o(String str) {
        m3304G();
        this.f65186D = str;
    }

    /* renamed from: y */
    public String m3219y() {
        return this.f65187E;
    }

    /* renamed from: z */
    public boolean m3218z() {
        return this.f65201S;
    }

    /* renamed from: f */
    public void m3255f(boolean z) {
        this.f65201S = z;
    }

    /* renamed from: p */
    public void m3231p(String str) {
        m3304G();
        this.f65187E = str;
    }

    /* renamed from: A */
    public String m3310A() {
        return this.f65191I;
    }

    /* renamed from: q */
    public void m3229q(String str) {
        m3304G();
        this.f65191I = str;
    }

    /* renamed from: B */
    public int m3309B() {
        return this.f65190H;
    }

    /* renamed from: a */
    public void m3294a(int i) {
        m3304G();
        this.f65190H = i;
    }

    /* renamed from: C */
    public SSLContext m3308C() {
        if (isStarted()) {
            return this.f65200R;
        }
        throw new IllegalStateException(getState());
    }

    /* renamed from: a */
    public void m3286a(SSLContext sSLContext) {
        m3304G();
        this.f65200R = sSLContext;
    }

    /* renamed from: D */
    protected KeyStore m3307D() throws Exception {
        KeyStore keyStore = this.f65195M;
        if (keyStore != null) {
            return keyStore;
        }
        InputStream inputStream = this.f65209o;
        String str = this.f65206l;
        String str2 = this.f65208n;
        String str3 = this.f65207m;
        Password password = this.f65218x;
        return m3292a(inputStream, str, str2, str3, password == null ? null : password.toString());
    }

    /* renamed from: E */
    protected KeyStore m3306E() throws Exception {
        KeyStore keyStore = this.f65196N;
        if (keyStore != null) {
            return keyStore;
        }
        InputStream inputStream = this.f65214t;
        String str = this.f65211q;
        String str2 = this.f65213s;
        String str3 = this.f65212r;
        Password password = this.f65220z;
        return m3292a(inputStream, str, str2, str3, password == null ? null : password.toString());
    }

    @Deprecated
    /* renamed from: a */
    protected KeyStore m3292a(InputStream inputStream, String str, String str2, String str3, String str4) throws Exception {
        return C20969b.m3005a(inputStream, str, str2, str3, str4);
    }

    /* renamed from: r */
    protected Collection<? extends CRL> m3227r(String str) throws Exception {
        return C20969b.m3004a(str);
    }

    /* renamed from: a */
    protected KeyManager[] m3288a(KeyStore keyStore) throws Exception {
        KeyManager[] keyManagerArr = null;
        char[] cArr = null;
        if (keyStore != null) {
            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(this.f65186D);
            Password password = this.f65219y;
            if (!(password == null && (password = this.f65218x) == null)) {
                cArr = password.toString().toCharArray();
            }
            keyManagerFactory.init(keyStore, cArr);
            keyManagerArr = keyManagerFactory.getKeyManagers();
            if (this.f65210p != null) {
                for (int i = 0; i < keyManagerArr.length; i++) {
                    if (keyManagerArr[i] instanceof X509KeyManager) {
                        keyManagerArr[i] = new C20930a(this.f65210p, (X509KeyManager) keyManagerArr[i]);
                    }
                }
            }
        }
        return keyManagerArr;
    }

    /* renamed from: a */
    protected TrustManager[] m3287a(KeyStore keyStore, Collection<? extends CRL> collection) throws Exception {
        if (keyStore == null) {
            return null;
        }
        if (!this.f65189G || !this.f65187E.equalsIgnoreCase("PKIX")) {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(this.f65187E);
            trustManagerFactory.init(keyStore);
            return trustManagerFactory.getTrustManagers();
        }
        PKIXBuilderParameters pKIXBuilderParameters = new PKIXBuilderParameters(keyStore, new X509CertSelector());
        pKIXBuilderParameters.setMaxPathLength(this.f65190H);
        pKIXBuilderParameters.setRevocationEnabled(true);
        if (collection != null && !collection.isEmpty()) {
            pKIXBuilderParameters.addCertStore(CertStore.getInstance("Collection", new CollectionCertStoreParameters(collection)));
        }
        if (this.f65192J) {
            System.setProperty("com.sun.security.enableCRLDP", "true");
        }
        if (this.f65193K) {
            Security.setProperty("ocsp.enable", "true");
            String str = this.f65194L;
            if (str != null) {
                Security.setProperty("ocsp.responderURL", str);
            }
        }
        TrustManagerFactory trustManagerFactory2 = TrustManagerFactory.getInstance(this.f65187E);
        trustManagerFactory2.init(new CertPathTrustManagerParameters(pKIXBuilderParameters));
        return trustManagerFactory2.getTrustManagers();
    }

    /* renamed from: F */
    public void m3305F() {
        if (this.f65200R == null) {
            if (this.f65195M == null && this.f65209o == null && this.f65206l == null) {
                throw new IllegalStateException("SSL doesn't have a valid keystore");
            }
            if (this.f65196N == null && this.f65214t == null && this.f65211q == null) {
                this.f65196N = this.f65195M;
                this.f65211q = this.f65206l;
                this.f65214t = this.f65209o;
                this.f65213s = this.f65208n;
                this.f65212r = this.f65207m;
                this.f65220z = this.f65218x;
                this.f65187E = this.f65186D;
            }
            InputStream inputStream = this.f65209o;
            if (inputStream != null && inputStream == this.f65214t) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    C20950k.m3083b(this.f65209o, byteArrayOutputStream);
                    this.f65209o.close();
                    this.f65209o = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    this.f65214t = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            }
        }
    }

    /* renamed from: a */
    public String[] m3281a(String[] strArr, String[] strArr2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<String> set = this.f65203i;
        if (set != null) {
            for (String str : set) {
                if (Arrays.asList(strArr2).contains(str)) {
                    linkedHashSet.add(str);
                }
            }
        } else {
            linkedHashSet.addAll(Arrays.asList(strArr));
        }
        Set<String> set2 = this.f65202h;
        if (set2 != null) {
            linkedHashSet.removeAll(set2);
        }
        return (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
    }

    /* renamed from: b */
    public String[] m3272b(String[] strArr, String[] strArr2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<String> set = this.f65205k;
        if (set != null) {
            for (String str : set) {
                if (Arrays.asList(strArr2).contains(str)) {
                    linkedHashSet.add(str);
                }
            }
        } else {
            linkedHashSet.addAll(Arrays.asList(strArr));
        }
        Set<String> set2 = this.f65204j;
        if (set2 != null) {
            linkedHashSet.removeAll(set2);
        }
        return (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
    }

    /* renamed from: G */
    protected void m3304G() {
        if (isStarted()) {
            throw new IllegalStateException("Cannot modify configuration when " + getState());
        }
    }

    /* renamed from: H */
    public boolean m3303H() {
        return this.f65192J;
    }

    /* renamed from: g */
    public void m3251g(boolean z) {
        m3304G();
        this.f65192J = z;
    }

    /* renamed from: I */
    public boolean m3302I() {
        return this.f65193K;
    }

    /* renamed from: h */
    public void m3248h(boolean z) {
        m3304G();
        this.f65193K = z;
    }

    /* renamed from: J */
    public String m3301J() {
        return this.f65194L;
    }

    /* renamed from: s */
    public void m3225s(String str) {
        m3304G();
        this.f65194L = str;
    }

    /* renamed from: b */
    public void m3276b(KeyStore keyStore) {
        m3304G();
        this.f65195M = keyStore;
    }

    /* renamed from: c */
    public void m3268c(KeyStore keyStore) {
        m3304G();
        this.f65196N = keyStore;
    }

    /* renamed from: a */
    public void m3284a(AbstractC20925e eVar) {
        m3304G();
        try {
            this.f65209o = eVar.mo3322f();
        } catch (IOException unused) {
            throw new InvalidParameterException("Unable to get resource input stream for resource " + eVar.toString());
        }
    }

    /* renamed from: b */
    public void m3275b(AbstractC20925e eVar) {
        m3304G();
        try {
            this.f65214t = eVar.mo3322f();
        } catch (IOException unused) {
            throw new InvalidParameterException("Unable to get resource input stream for resource " + eVar.toString());
        }
    }

    /* renamed from: K */
    public boolean m3300K() {
        return this.f65197O;
    }

    /* renamed from: i */
    public void m3245i(boolean z) {
        this.f65197O = z;
    }

    /* renamed from: L */
    public int m3299L() {
        return this.f65198P;
    }

    /* renamed from: b */
    public void m3279b(int i) {
        this.f65198P = i;
    }

    /* renamed from: M */
    public int m3298M() {
        return this.f65199Q;
    }

    /* renamed from: c */
    public void m3270c(int i) {
        this.f65199Q = i;
    }

    /* renamed from: a */
    public SSLServerSocket m3289a(String str, int i, int i2) throws IOException {
        SSLServerSocketFactory serverSocketFactory = this.f65200R.getServerSocketFactory();
        SSLServerSocket sSLServerSocket = (SSLServerSocket) (str == null ? serverSocketFactory.createServerSocket(i, i2) : serverSocketFactory.createServerSocket(i, i2, InetAddress.getByName(str)));
        if (m3232p()) {
            sSLServerSocket.setWantClientAuth(m3232p());
        }
        if (m3234o()) {
            sSLServerSocket.setNeedClientAuth(m3234o());
        }
        sSLServerSocket.setEnabledCipherSuites(m3272b(sSLServerSocket.getEnabledCipherSuites(), sSLServerSocket.getSupportedCipherSuites()));
        sSLServerSocket.setEnabledProtocols(m3281a(sSLServerSocket.getEnabledProtocols(), sSLServerSocket.getSupportedProtocols()));
        return sSLServerSocket;
    }

    /* renamed from: N */
    public SSLSocket m3297N() throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f65200R.getSocketFactory().createSocket();
        if (m3232p()) {
            sSLSocket.setWantClientAuth(m3232p());
        }
        if (m3234o()) {
            sSLSocket.setNeedClientAuth(m3234o());
        }
        sSLSocket.setEnabledCipherSuites(m3272b(sSLSocket.getEnabledCipherSuites(), sSLSocket.getSupportedCipherSuites()));
        sSLSocket.setEnabledProtocols(m3281a(sSLSocket.getEnabledProtocols(), sSLSocket.getSupportedProtocols()));
        return sSLSocket;
    }

    /* renamed from: a */
    public SSLEngine m3290a(String str, int i) {
        SSLEngine createSSLEngine = m3300K() ? this.f65200R.createSSLEngine(str, i) : this.f65200R.createSSLEngine();
        m3285a(createSSLEngine);
        return createSSLEngine;
    }

    /* renamed from: O */
    public SSLEngine m3296O() {
        SSLEngine createSSLEngine = this.f65200R.createSSLEngine();
        m3285a(createSSLEngine);
        return createSSLEngine;
    }

    /* renamed from: a */
    public void m3285a(SSLEngine sSLEngine) {
        if (m3232p()) {
            sSLEngine.setWantClientAuth(m3232p());
        }
        if (m3234o()) {
            sSLEngine.setNeedClientAuth(m3234o());
        }
        sSLEngine.setEnabledCipherSuites(m3272b(sSLEngine.getEnabledCipherSuites(), sSLEngine.getSupportedCipherSuites()));
        sSLEngine.setEnabledProtocols(m3281a(sSLEngine.getEnabledProtocols(), sSLEngine.getSupportedProtocols()));
    }

    public String toString() {
        return String.format("%s@%x(%s,%s)", getClass().getSimpleName(), Integer.valueOf(hashCode()), this.f65206l, this.f65211q);
    }
}
