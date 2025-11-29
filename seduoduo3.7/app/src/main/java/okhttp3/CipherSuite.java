package okhttp3;

import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p381d.C5126b;

/* loaded from: classes3.dex */
public final class CipherSuite {

    /* renamed from: qb */
    public final String f41458qb;

    /* renamed from: a */
    public static final Comparator<String> f41390a = C5126b.f35099a;

    /* renamed from: b */
    public static final Map<String, CipherSuite> f41393b = new LinkedHashMap();

    /* renamed from: c */
    public static final CipherSuite f41396c = m3384a("SSL_RSA_WITH_NULL_MD5", 1);

    /* renamed from: d */
    public static final CipherSuite f41399d = m3384a("SSL_RSA_WITH_NULL_SHA", 2);

    /* renamed from: e */
    public static final CipherSuite f41402e = m3384a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);

    /* renamed from: f */
    public static final CipherSuite f41405f = m3384a("SSL_RSA_WITH_RC4_128_MD5", 4);

    /* renamed from: g */
    public static final CipherSuite f41408g = m3384a("SSL_RSA_WITH_RC4_128_SHA", 5);

    /* renamed from: h */
    public static final CipherSuite f41411h = m3384a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);

    /* renamed from: i */
    public static final CipherSuite f41414i = m3384a("SSL_RSA_WITH_DES_CBC_SHA", 9);

    /* renamed from: j */
    public static final CipherSuite f41417j = m3384a("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);

    /* renamed from: k */
    public static final CipherSuite f41420k = m3384a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);

    /* renamed from: l */
    public static final CipherSuite f41423l = m3384a("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);

    /* renamed from: m */
    public static final CipherSuite f41426m = m3384a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);

    /* renamed from: n */
    public static final CipherSuite f41429n = m3384a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);

    /* renamed from: o */
    public static final CipherSuite f41432o = m3384a("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);

    /* renamed from: p */
    public static final CipherSuite f41435p = m3384a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);

    /* renamed from: q */
    public static final CipherSuite f41438q = m3384a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);

    /* renamed from: r */
    public static final CipherSuite f41440r = m3384a("SSL_DH_anon_WITH_RC4_128_MD5", 24);

    /* renamed from: s */
    public static final CipherSuite f41442s = m3384a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);

    /* renamed from: t */
    public static final CipherSuite f41444t = m3384a("SSL_DH_anon_WITH_DES_CBC_SHA", 26);

    /* renamed from: u */
    public static final CipherSuite f41446u = m3384a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);

    /* renamed from: v */
    public static final CipherSuite f41448v = m3384a("TLS_KRB5_WITH_DES_CBC_SHA", 30);

    /* renamed from: w */
    public static final CipherSuite f41450w = m3384a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);

    /* renamed from: x */
    public static final CipherSuite f41452x = m3384a("TLS_KRB5_WITH_RC4_128_SHA", 32);

    /* renamed from: y */
    public static final CipherSuite f41454y = m3384a("TLS_KRB5_WITH_DES_CBC_MD5", 34);

    /* renamed from: z */
    public static final CipherSuite f41456z = m3384a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);

    /* renamed from: A */
    public static final CipherSuite f41337A = m3384a("TLS_KRB5_WITH_RC4_128_MD5", 36);

    /* renamed from: B */
    public static final CipherSuite f41339B = m3384a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);

    /* renamed from: C */
    public static final CipherSuite f41341C = m3384a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);

    /* renamed from: D */
    public static final CipherSuite f41343D = m3384a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);

    /* renamed from: E */
    public static final CipherSuite f41345E = m3384a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);

    /* renamed from: F */
    public static final CipherSuite f41347F = m3384a("TLS_RSA_WITH_AES_128_CBC_SHA", 47);

    /* renamed from: G */
    public static final CipherSuite f41349G = m3384a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);

    /* renamed from: H */
    public static final CipherSuite f41351H = m3384a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);

    /* renamed from: I */
    public static final CipherSuite f41353I = m3384a("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);

    /* renamed from: J */
    public static final CipherSuite f41355J = m3384a("TLS_RSA_WITH_AES_256_CBC_SHA", 53);

    /* renamed from: K */
    public static final CipherSuite f41357K = m3384a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);

    /* renamed from: L */
    public static final CipherSuite f41359L = m3384a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);

    /* renamed from: M */
    public static final CipherSuite f41361M = m3384a("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);

    /* renamed from: N */
    public static final CipherSuite f41363N = m3384a("TLS_RSA_WITH_NULL_SHA256", 59);

    /* renamed from: O */
    public static final CipherSuite f41365O = m3384a("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);

    /* renamed from: P */
    public static final CipherSuite f41367P = m3384a("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);

    /* renamed from: Q */
    public static final CipherSuite f41369Q = m3384a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);

    /* renamed from: R */
    public static final CipherSuite f41371R = m3384a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);

    /* renamed from: S */
    public static final CipherSuite f41373S = m3384a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);

    /* renamed from: T */
    public static final CipherSuite f41375T = m3384a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);

    /* renamed from: U */
    public static final CipherSuite f41377U = m3384a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);

    /* renamed from: V */
    public static final CipherSuite f41379V = m3384a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);

    /* renamed from: W */
    public static final CipherSuite f41381W = m3384a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);

    /* renamed from: X */
    public static final CipherSuite f41383X = m3384a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);

    /* renamed from: Y */
    public static final CipherSuite f41385Y = m3384a("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);

    /* renamed from: Z */
    public static final CipherSuite f41387Z = m3384a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);

    /* renamed from: aa */
    public static final CipherSuite f41391aa = m3384a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);

    /* renamed from: ba */
    public static final CipherSuite f41394ba = m3384a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);

    /* renamed from: ca */
    public static final CipherSuite f41397ca = m3384a("TLS_PSK_WITH_RC4_128_SHA", 138);

    /* renamed from: da */
    public static final CipherSuite f41400da = m3384a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);

    /* renamed from: ea */
    public static final CipherSuite f41403ea = m3384a("TLS_PSK_WITH_AES_128_CBC_SHA", (int) TbsListener.ErrorCode.NEEDDOWNLOAD_1);

    /* renamed from: fa */
    public static final CipherSuite f41406fa = m3384a("TLS_PSK_WITH_AES_256_CBC_SHA", (int) TbsListener.ErrorCode.NEEDDOWNLOAD_2);

    /* renamed from: ga */
    public static final CipherSuite f41409ga = m3384a("TLS_RSA_WITH_SEED_CBC_SHA", 150);

    /* renamed from: ha */
    public static final CipherSuite f41412ha = m3384a("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);

    /* renamed from: ia */
    public static final CipherSuite f41415ia = m3384a("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);

    /* renamed from: ja */
    public static final CipherSuite f41418ja = m3384a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);

    /* renamed from: ka */
    public static final CipherSuite f41421ka = m3384a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);

    /* renamed from: la */
    public static final CipherSuite f41424la = m3384a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", (int) TbsListener.ErrorCode.STARTDOWNLOAD_3);

    /* renamed from: ma */
    public static final CipherSuite f41427ma = m3384a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", (int) TbsListener.ErrorCode.STARTDOWNLOAD_4);

    /* renamed from: na */
    public static final CipherSuite f41430na = m3384a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", (int) TbsListener.ErrorCode.STARTDOWNLOAD_7);

    /* renamed from: oa */
    public static final CipherSuite f41433oa = m3384a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", (int) TbsListener.ErrorCode.STARTDOWNLOAD_8);

    /* renamed from: pa */
    public static final CipherSuite f41436pa = m3384a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);

    /* renamed from: qa */
    public static final CipherSuite f41439qa = m3384a("TLS_FALLBACK_SCSV", 22016);

    /* renamed from: ra */
    public static final CipherSuite f41441ra = m3384a("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);

    /* renamed from: sa */
    public static final CipherSuite f41443sa = m3384a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);

    /* renamed from: ta */
    public static final CipherSuite f41445ta = m3384a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);

    /* renamed from: ua */
    public static final CipherSuite f41447ua = m3384a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);

    /* renamed from: va */
    public static final CipherSuite f41449va = m3384a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);

    /* renamed from: wa */
    public static final CipherSuite f41451wa = m3384a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);

    /* renamed from: xa */
    public static final CipherSuite f41453xa = m3384a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);

    /* renamed from: ya */
    public static final CipherSuite f41455ya = m3384a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);

    /* renamed from: za */
    public static final CipherSuite f41457za = m3384a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);

    /* renamed from: Aa */
    public static final CipherSuite f41338Aa = m3384a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);

    /* renamed from: Ba */
    public static final CipherSuite f41340Ba = m3384a("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);

    /* renamed from: Ca */
    public static final CipherSuite f41342Ca = m3384a("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);

    /* renamed from: Da */
    public static final CipherSuite f41344Da = m3384a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);

    /* renamed from: Ea */
    public static final CipherSuite f41346Ea = m3384a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);

    /* renamed from: Fa */
    public static final CipherSuite f41348Fa = m3384a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);

    /* renamed from: Ga */
    public static final CipherSuite f41350Ga = m3384a("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);

    /* renamed from: Ha */
    public static final CipherSuite f41352Ha = m3384a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);

    /* renamed from: Ia */
    public static final CipherSuite f41354Ia = m3384a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);

    /* renamed from: Ja */
    public static final CipherSuite f41356Ja = m3384a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);

    /* renamed from: Ka */
    public static final CipherSuite f41358Ka = m3384a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);

    /* renamed from: La */
    public static final CipherSuite f41360La = m3384a("TLS_ECDH_anon_WITH_NULL_SHA", 49173);

    /* renamed from: Ma */
    public static final CipherSuite f41362Ma = m3384a("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);

    /* renamed from: Na */
    public static final CipherSuite f41364Na = m3384a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);

    /* renamed from: Oa */
    public static final CipherSuite f41366Oa = m3384a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);

    /* renamed from: Pa */
    public static final CipherSuite f41368Pa = m3384a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);

    /* renamed from: Qa */
    public static final CipherSuite f41370Qa = m3384a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);

    /* renamed from: Ra */
    public static final CipherSuite f41372Ra = m3384a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);

    /* renamed from: Sa */
    public static final CipherSuite f41374Sa = m3384a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);

    /* renamed from: Ta */
    public static final CipherSuite f41376Ta = m3384a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);

    /* renamed from: Ua */
    public static final CipherSuite f41378Ua = m3384a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);

    /* renamed from: Va */
    public static final CipherSuite f41380Va = m3384a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);

    /* renamed from: Wa */
    public static final CipherSuite f41382Wa = m3384a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);

    /* renamed from: Xa */
    public static final CipherSuite f41384Xa = m3384a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);

    /* renamed from: Ya */
    public static final CipherSuite f41386Ya = m3384a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);

    /* renamed from: Za */
    public static final CipherSuite f41388Za = m3384a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);

    /* renamed from: _a */
    public static final CipherSuite f41389_a = m3384a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);

    /* renamed from: ab */
    public static final CipherSuite f41392ab = m3384a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);

    /* renamed from: bb */
    public static final CipherSuite f41395bb = m3384a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);

    /* renamed from: cb */
    public static final CipherSuite f41398cb = m3384a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);

    /* renamed from: db */
    public static final CipherSuite f41401db = m3384a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);

    /* renamed from: eb */
    public static final CipherSuite f41404eb = m3384a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);

    /* renamed from: fb */
    public static final CipherSuite f41407fb = m3384a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);

    /* renamed from: gb */
    public static final CipherSuite f41410gb = m3384a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);

    /* renamed from: hb */
    public static final CipherSuite f41413hb = m3384a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);

    /* renamed from: ib */
    public static final CipherSuite f41416ib = m3384a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);

    /* renamed from: jb */
    public static final CipherSuite f41419jb = m3384a("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);

    /* renamed from: kb */
    public static final CipherSuite f41422kb = m3384a("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);

    /* renamed from: lb */
    public static final CipherSuite f41425lb = m3384a("TLS_AES_128_GCM_SHA256", 4865);

    /* renamed from: mb */
    public static final CipherSuite f41428mb = m3384a("TLS_AES_256_GCM_SHA384", 4866);

    /* renamed from: nb */
    public static final CipherSuite f41431nb = m3384a("TLS_CHACHA20_POLY1305_SHA256", 4867);

    /* renamed from: ob */
    public static final CipherSuite f41434ob = m3384a("TLS_AES_128_CCM_SHA256", 4868);

    /* renamed from: pb */
    public static final CipherSuite f41437pb = m3384a("TLS_AES_128_CCM_8_SHA256", 4869);

    public CipherSuite(String str) {
        if (str != null) {
            this.f41458qb = str;
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    public static /* synthetic */ int m3383a(String str, String str2) {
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

    /* renamed from: b */
    public static String m3381b(String str) {
        if (str.startsWith("TLS_")) {
            return "SSL_" + str.substring(4);
        } else if (!str.startsWith("SSL_")) {
            return str;
        } else {
            return "TLS_" + str.substring(4);
        }
    }

    public String toString() {
        return this.f41458qb;
    }

    /* renamed from: a */
    public static synchronized CipherSuite m3385a(String str) {
        CipherSuite cipherSuite;
        synchronized (CipherSuite.class) {
            cipherSuite = f41393b.get(str);
            if (cipherSuite == null) {
                cipherSuite = f41393b.get(m3381b(str));
                if (cipherSuite == null) {
                    cipherSuite = new CipherSuite(str);
                }
                f41393b.put(str, cipherSuite);
            }
        }
        return cipherSuite;
    }

    /* renamed from: a */
    public static List<CipherSuite> m3382a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(m3385a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public static CipherSuite m3384a(String str, int i) {
        CipherSuite cipherSuite = new CipherSuite(str);
        f41393b.put(str, cipherSuite);
        return cipherSuite;
    }

    /* renamed from: a */
    public String m3386a() {
        return this.f41458qb;
    }
}
