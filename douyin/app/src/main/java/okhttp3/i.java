package okhttp3;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: CipherSuite.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    final String f10346a;

    /* renamed from: b  reason: collision with root package name */
    static final Comparator<String> f10343b = new a();

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, i> f10344c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    public static final i f10345d = a("SSL_RSA_WITH_NULL_MD5", 1);
    public static final i e = a("SSL_RSA_WITH_NULL_SHA", 2);
    public static final i f = a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
    public static final i g = a("SSL_RSA_WITH_RC4_128_MD5", 4);
    public static final i h = a("SSL_RSA_WITH_RC4_128_SHA", 5);
    public static final i i = a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
    public static final i j = a("SSL_RSA_WITH_DES_CBC_SHA", 9);
    public static final i k = a("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
    public static final i l = a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
    public static final i m = a("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
    public static final i n = a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
    public static final i o = a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
    public static final i p = a("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
    public static final i q = a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
    public static final i r = a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
    public static final i s = a("SSL_DH_anon_WITH_RC4_128_MD5", 24);
    public static final i t = a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
    public static final i u = a("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
    public static final i v = a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
    public static final i w = a("TLS_KRB5_WITH_DES_CBC_SHA", 30);
    public static final i x = a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
    public static final i y = a("TLS_KRB5_WITH_RC4_128_SHA", 32);
    public static final i z = a("TLS_KRB5_WITH_DES_CBC_MD5", 34);
    public static final i A = a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
    public static final i B = a("TLS_KRB5_WITH_RC4_128_MD5", 36);
    public static final i C = a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
    public static final i D = a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
    public static final i E = a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
    public static final i F = a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
    public static final i G = a("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
    public static final i H = a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
    public static final i I = a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
    public static final i J = a("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
    public static final i K = a("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
    public static final i L = a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
    public static final i M = a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
    public static final i N = a("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
    public static final i O = a("TLS_RSA_WITH_NULL_SHA256", 59);
    public static final i P = a("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
    public static final i Q = a("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
    public static final i R = a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
    public static final i S = a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
    public static final i T = a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
    public static final i U = a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
    public static final i V = a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
    public static final i W = a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
    public static final i X = a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
    public static final i Y = a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
    public static final i Z = a("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
    public static final i a0 = a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
    public static final i b0 = a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", TsExtractor.A);
    public static final i c0 = a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
    public static final i d0 = a("TLS_PSK_WITH_RC4_128_SHA", TsExtractor.y);
    public static final i e0 = a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
    public static final i f0 = a("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
    public static final i g0 = a("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
    public static final i h0 = a("TLS_RSA_WITH_SEED_CBC_SHA", 150);
    public static final i i0 = a("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
    public static final i j0 = a("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
    public static final i k0 = a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
    public static final i l0 = a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
    public static final i m0 = a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
    public static final i n0 = a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
    public static final i o0 = a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
    public static final i p0 = a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
    public static final i q0 = a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
    public static final i r0 = a("TLS_FALLBACK_SCSV", 22016);
    public static final i s0 = a("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
    public static final i t0 = a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
    public static final i u0 = a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
    public static final i v0 = a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
    public static final i w0 = a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
    public static final i x0 = a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
    public static final i y0 = a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
    public static final i z0 = a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
    public static final i A0 = a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
    public static final i B0 = a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
    public static final i C0 = a("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
    public static final i D0 = a("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
    public static final i E0 = a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
    public static final i F0 = a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
    public static final i G0 = a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
    public static final i H0 = a("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
    public static final i I0 = a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
    public static final i J0 = a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
    public static final i K0 = a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
    public static final i L0 = a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
    public static final i M0 = a("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
    public static final i N0 = a("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
    public static final i O0 = a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
    public static final i P0 = a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
    public static final i Q0 = a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
    public static final i R0 = a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
    public static final i S0 = a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
    public static final i T0 = a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
    public static final i U0 = a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
    public static final i V0 = a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
    public static final i W0 = a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
    public static final i X0 = a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
    public static final i Y0 = a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
    public static final i Z0 = a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
    public static final i a1 = a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
    public static final i b1 = a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
    public static final i c1 = a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
    public static final i d1 = a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
    public static final i e1 = a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
    public static final i f1 = a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
    public static final i g1 = a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
    public static final i h1 = a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
    public static final i i1 = a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
    public static final i j1 = a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
    public static final i k1 = a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    public static final i l1 = a("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
    public static final i m1 = a("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
    public static final i n1 = a("TLS_AES_128_GCM_SHA256", 4865);
    public static final i o1 = a("TLS_AES_256_GCM_SHA384", 4866);
    public static final i p1 = a("TLS_CHACHA20_POLY1305_SHA256", 4867);
    public static final i q1 = a("TLS_AES_128_CCM_SHA256", 4868);
    public static final i r1 = a("TLS_AES_256_CCM_8_SHA256", 4869);

    /* compiled from: CipherSuite.java */
    /* loaded from: classes2.dex */
    class a implements Comparator<String> {
        a() {
        }

        /* renamed from: a */
        public int compare(String str, String str2) {
            int min = Math.min(str.length(), str2.length());
            for (int i = 4; i < min; i++) {
                char charAt = str.charAt(i);
                char charAt2 = str2.charAt(i);
                if (charAt != charAt2) {
                    return charAt < charAt2 ? -1 : 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    private i(String str) {
        if (str != null) {
            this.f10346a = str;
            return;
        }
        throw new NullPointerException();
    }

    public static synchronized i a(String str) {
        i iVar;
        synchronized (i.class) {
            iVar = f10344c.get(str);
            if (iVar == null) {
                iVar = f10344c.get(b(str));
                if (iVar == null) {
                    iVar = new i(str);
                }
                f10344c.put(str, iVar);
            }
        }
        return iVar;
    }

    private static String b(String str) {
        if (str.startsWith("TLS_")) {
            return "SSL_" + str.substring(4);
        } else if (!str.startsWith("SSL_")) {
            return str;
        } else {
            return "TLS_" + str.substring(4);
        }
    }

    public String toString() {
        return this.f10346a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<i> a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static i a(String str, int i2) {
        i iVar = new i(str);
        f10344c.put(str, iVar);
        return iVar;
    }

    public String a() {
        return this.f10346a;
    }
}
