package com;

import arm.sj;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: ۖۢۢۖۖۖۖۖۢۖۖۖۢۢۢۢۖۖۖۖۢۖۢۖۖۖۖۖۢۖ */
/* renamed from: com.oe */
/* loaded from: classes6.dex */
public final class C8597oe {

    /* renamed from: b */
    public static final Comparator<String> f27699b = new C8596od();

    /* renamed from: c */
    public static final Map<String, sj> f27700c = new TreeMap(f27699b);

    /* renamed from: d */
    public static final C8597oe f27701d = m42084a("SSL_RSA_WITH_3DES_EDE_CBC_SHA");

    /* renamed from: e */
    public static final C8597oe f27702e = m42084a("TLS_RSA_WITH_AES_128_CBC_SHA");

    /* renamed from: f */
    public static final C8597oe f27703f = m42084a("TLS_RSA_WITH_AES_256_CBC_SHA");

    /* renamed from: g */
    public static final C8597oe f27704g = m42084a("TLS_RSA_WITH_AES_128_GCM_SHA256");

    /* renamed from: h */
    public static final C8597oe f27705h = m42084a("TLS_RSA_WITH_AES_256_GCM_SHA384");

    /* renamed from: i */
    public static final C8597oe f27706i = m42084a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");

    /* renamed from: j */
    public static final C8597oe f27707j = m42084a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");

    /* renamed from: k */
    public static final C8597oe f27708k = m42084a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");

    /* renamed from: l */
    public static final C8597oe f27709l = m42084a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");

    /* renamed from: m */
    public static final C8597oe f27710m = m42084a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");

    /* renamed from: n */
    public static final C8597oe f27711n = m42084a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");

    /* renamed from: o */
    public static final C8597oe f27712o = m42084a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");

    /* renamed from: p */
    public static final C8597oe f27713p = m42084a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");

    /* renamed from: q */
    public static final C8597oe f27714q = m42084a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");

    /* renamed from: r */
    public static final C8597oe f27715r = m42084a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");

    /* renamed from: a */
    public final String f27716a;

    static {
        m42084a("SSL_RSA_WITH_NULL_MD5");
        m42084a("SSL_RSA_WITH_NULL_SHA");
        m42084a("SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        m42084a("SSL_RSA_WITH_RC4_128_MD5");
        m42084a("SSL_RSA_WITH_RC4_128_SHA");
        m42084a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        m42084a("SSL_RSA_WITH_DES_CBC_SHA");
        m42084a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        m42084a("SSL_DHE_DSS_WITH_DES_CBC_SHA");
        m42084a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        m42084a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        m42084a("SSL_DHE_RSA_WITH_DES_CBC_SHA");
        m42084a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        m42084a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        m42084a("SSL_DH_anon_WITH_RC4_128_MD5");
        m42084a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        m42084a("SSL_DH_anon_WITH_DES_CBC_SHA");
        m42084a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        m42084a("TLS_KRB5_WITH_DES_CBC_SHA");
        m42084a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        m42084a("TLS_KRB5_WITH_RC4_128_SHA");
        m42084a("TLS_KRB5_WITH_DES_CBC_MD5");
        m42084a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        m42084a("TLS_KRB5_WITH_RC4_128_MD5");
        m42084a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        m42084a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        m42084a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        m42084a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        m42084a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
        m42084a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
        m42084a("TLS_DH_anon_WITH_AES_128_CBC_SHA");
        m42084a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
        m42084a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
        m42084a("TLS_DH_anon_WITH_AES_256_CBC_SHA");
        m42084a("TLS_RSA_WITH_NULL_SHA256");
        m42084a("TLS_RSA_WITH_AES_128_CBC_SHA256");
        m42084a("TLS_RSA_WITH_AES_256_CBC_SHA256");
        m42084a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
        m42084a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        m42084a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        m42084a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        m42084a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
        m42084a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
        m42084a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
        m42084a("TLS_DH_anon_WITH_AES_128_CBC_SHA256");
        m42084a("TLS_DH_anon_WITH_AES_256_CBC_SHA256");
        m42084a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        m42084a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        m42084a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        m42084a("TLS_PSK_WITH_RC4_128_SHA");
        m42084a("TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        m42084a("TLS_PSK_WITH_AES_128_CBC_SHA");
        m42084a("TLS_PSK_WITH_AES_256_CBC_SHA");
        m42084a("TLS_RSA_WITH_SEED_CBC_SHA");
        m42084a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
        m42084a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
        m42084a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
        m42084a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
        m42084a("TLS_DH_anon_WITH_AES_128_GCM_SHA256");
        m42084a("TLS_DH_anon_WITH_AES_256_GCM_SHA384");
        m42084a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        m42084a("TLS_FALLBACK_SCSV");
        m42084a("TLS_ECDH_ECDSA_WITH_NULL_SHA");
        m42084a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        m42084a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        m42084a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        m42084a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        m42084a("TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        m42084a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        m42084a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        m42084a("TLS_ECDH_RSA_WITH_NULL_SHA");
        m42084a("TLS_ECDH_RSA_WITH_RC4_128_SHA");
        m42084a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        m42084a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        m42084a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        m42084a("TLS_ECDHE_RSA_WITH_NULL_SHA");
        m42084a("TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        m42084a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        m42084a("TLS_ECDH_anon_WITH_NULL_SHA");
        m42084a("TLS_ECDH_anon_WITH_RC4_128_SHA");
        m42084a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        m42084a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
        m42084a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
        m42084a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
        m42084a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
        m42084a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        m42084a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        m42084a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
        m42084a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
        m42084a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        m42084a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        m42084a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        m42084a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        m42084a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        m42084a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        m42084a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
        m42084a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
    }

    public C8597oe(String str) {
        if (str != null) {
            this.f27716a = str;
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public static synchronized C8597oe m42084a(String str) {
        sj sjVar;
        synchronized (C8597oe.class) {
            sjVar = (C8597oe) f27700c.get(str);
            if (sjVar == null) {
                sjVar = new C8597oe(str);
                f27700c.put(str, sjVar);
            }
        }
        return sjVar;
    }

    public String toString() {
        return this.f27716a;
    }
}
