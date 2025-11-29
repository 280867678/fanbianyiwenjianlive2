package okhttp3;

import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: okhttp3.i */
/* loaded from: classes2.dex */
public final class CipherSuite {

    /* renamed from: bq */
    final String f33126bq;

    /* renamed from: a */
    static final Comparator<String> f33031a = new Comparator<String>() { // from class: okhttp3.i.1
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
    };

    /* renamed from: br */
    private static final Map<String, CipherSuite> f33101br = new LinkedHashMap();

    /* renamed from: b */
    public static final CipherSuite f33084b = m1721a("SSL_RSA_WITH_NULL_MD5", 1);

    /* renamed from: c */
    public static final CipherSuite f33102c = m1721a("SSL_RSA_WITH_NULL_SHA", 2);

    /* renamed from: d */
    public static final CipherSuite f33103d = m1721a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);

    /* renamed from: e */
    public static final CipherSuite f33104e = m1721a("SSL_RSA_WITH_RC4_128_MD5", 4);

    /* renamed from: f */
    public static final CipherSuite f33105f = m1721a("SSL_RSA_WITH_RC4_128_SHA", 5);

    /* renamed from: g */
    public static final CipherSuite f33106g = m1721a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);

    /* renamed from: h */
    public static final CipherSuite f33107h = m1721a("SSL_RSA_WITH_DES_CBC_SHA", 9);

    /* renamed from: i */
    public static final CipherSuite f33108i = m1721a("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);

    /* renamed from: j */
    public static final CipherSuite f33109j = m1721a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);

    /* renamed from: k */
    public static final CipherSuite f33110k = m1721a("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);

    /* renamed from: l */
    public static final CipherSuite f33111l = m1721a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);

    /* renamed from: m */
    public static final CipherSuite f33112m = m1721a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);

    /* renamed from: n */
    public static final CipherSuite f33113n = m1721a("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);

    /* renamed from: o */
    public static final CipherSuite f33114o = m1721a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);

    /* renamed from: p */
    public static final CipherSuite f33115p = m1721a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);

    /* renamed from: q */
    public static final CipherSuite f33116q = m1721a("SSL_DH_anon_WITH_RC4_128_MD5", 24);

    /* renamed from: r */
    public static final CipherSuite f33117r = m1721a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);

    /* renamed from: s */
    public static final CipherSuite f33118s = m1721a("SSL_DH_anon_WITH_DES_CBC_SHA", 26);

    /* renamed from: t */
    public static final CipherSuite f33119t = m1721a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);

    /* renamed from: u */
    public static final CipherSuite f33120u = m1721a("TLS_KRB5_WITH_DES_CBC_SHA", 30);

    /* renamed from: v */
    public static final CipherSuite f33121v = m1721a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);

    /* renamed from: w */
    public static final CipherSuite f33122w = m1721a("TLS_KRB5_WITH_RC4_128_SHA", 32);

    /* renamed from: x */
    public static final CipherSuite f33123x = m1721a("TLS_KRB5_WITH_DES_CBC_MD5", 34);

    /* renamed from: y */
    public static final CipherSuite f33124y = m1721a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);

    /* renamed from: z */
    public static final CipherSuite f33125z = m1721a("TLS_KRB5_WITH_RC4_128_MD5", 36);

    /* renamed from: A */
    public static final CipherSuite f33005A = m1721a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);

    /* renamed from: B */
    public static final CipherSuite f33006B = m1721a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);

    /* renamed from: C */
    public static final CipherSuite f33007C = m1721a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);

    /* renamed from: D */
    public static final CipherSuite f33008D = m1721a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);

    /* renamed from: E */
    public static final CipherSuite f33009E = m1721a("TLS_RSA_WITH_AES_128_CBC_SHA", 47);

    /* renamed from: F */
    public static final CipherSuite f33010F = m1721a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);

    /* renamed from: G */
    public static final CipherSuite f33011G = m1721a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);

    /* renamed from: H */
    public static final CipherSuite f33012H = m1721a("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);

    /* renamed from: I */
    public static final CipherSuite f33013I = m1721a("TLS_RSA_WITH_AES_256_CBC_SHA", 53);

    /* renamed from: J */
    public static final CipherSuite f33014J = m1721a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);

    /* renamed from: K */
    public static final CipherSuite f33015K = m1721a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);

    /* renamed from: L */
    public static final CipherSuite f33016L = m1721a("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);

    /* renamed from: M */
    public static final CipherSuite f33017M = m1721a("TLS_RSA_WITH_NULL_SHA256", 59);

    /* renamed from: N */
    public static final CipherSuite f33018N = m1721a("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);

    /* renamed from: O */
    public static final CipherSuite f33019O = m1721a("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);

    /* renamed from: P */
    public static final CipherSuite f33020P = m1721a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);

    /* renamed from: Q */
    public static final CipherSuite f33021Q = m1721a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);

    /* renamed from: R */
    public static final CipherSuite f33022R = m1721a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);

    /* renamed from: S */
    public static final CipherSuite f33023S = m1721a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);

    /* renamed from: T */
    public static final CipherSuite f33024T = m1721a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);

    /* renamed from: U */
    public static final CipherSuite f33025U = m1721a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);

    /* renamed from: V */
    public static final CipherSuite f33026V = m1721a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);

    /* renamed from: W */
    public static final CipherSuite f33027W = m1721a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);

    /* renamed from: X */
    public static final CipherSuite f33028X = m1721a("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);

    /* renamed from: Y */
    public static final CipherSuite f33029Y = m1721a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);

    /* renamed from: Z */
    public static final CipherSuite f33030Z = m1721a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", TsExtractor.f14781o);

    /* renamed from: aa */
    public static final CipherSuite f33058aa = m1721a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);

    /* renamed from: ab */
    public static final CipherSuite f33059ab = m1721a("TLS_PSK_WITH_RC4_128_SHA", TsExtractor.f14779m);

    /* renamed from: ac */
    public static final CipherSuite f33060ac = m1721a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);

    /* renamed from: ad */
    public static final CipherSuite f33061ad = m1721a("TLS_PSK_WITH_AES_128_CBC_SHA", 140);

    /* renamed from: ae */
    public static final CipherSuite f33062ae = m1721a("TLS_PSK_WITH_AES_256_CBC_SHA", 141);

    /* renamed from: af */
    public static final CipherSuite f33063af = m1721a("TLS_RSA_WITH_SEED_CBC_SHA", 150);

    /* renamed from: ag */
    public static final CipherSuite f33064ag = m1721a("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);

    /* renamed from: ah */
    public static final CipherSuite f33065ah = m1721a("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);

    /* renamed from: ai */
    public static final CipherSuite f33066ai = m1721a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);

    /* renamed from: aj */
    public static final CipherSuite f33067aj = m1721a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);

    /* renamed from: ak */
    public static final CipherSuite f33068ak = m1721a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);

    /* renamed from: al */
    public static final CipherSuite f33069al = m1721a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);

    /* renamed from: am */
    public static final CipherSuite f33070am = m1721a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);

    /* renamed from: an */
    public static final CipherSuite f33071an = m1721a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);

    /* renamed from: ao */
    public static final CipherSuite f33072ao = m1721a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);

    /* renamed from: ap */
    public static final CipherSuite f33073ap = m1721a("TLS_FALLBACK_SCSV", 22016);

    /* renamed from: aq */
    public static final CipherSuite f33074aq = m1721a("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);

    /* renamed from: ar */
    public static final CipherSuite f33075ar = m1721a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);

    /* renamed from: as */
    public static final CipherSuite f33076as = m1721a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);

    /* renamed from: at */
    public static final CipherSuite f33077at = m1721a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);

    /* renamed from: au */
    public static final CipherSuite f33078au = m1721a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);

    /* renamed from: av */
    public static final CipherSuite f33079av = m1721a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);

    /* renamed from: aw */
    public static final CipherSuite f33080aw = m1721a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);

    /* renamed from: ax */
    public static final CipherSuite f33081ax = m1721a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);

    /* renamed from: ay */
    public static final CipherSuite f33082ay = m1721a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);

    /* renamed from: az */
    public static final CipherSuite f33083az = m1721a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);

    /* renamed from: aA */
    public static final CipherSuite f33032aA = m1721a("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);

    /* renamed from: aB */
    public static final CipherSuite f33033aB = m1721a("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);

    /* renamed from: aC */
    public static final CipherSuite f33034aC = m1721a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);

    /* renamed from: aD */
    public static final CipherSuite f33035aD = m1721a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);

    /* renamed from: aE */
    public static final CipherSuite f33036aE = m1721a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);

    /* renamed from: aF */
    public static final CipherSuite f33037aF = m1721a("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);

    /* renamed from: aG */
    public static final CipherSuite f33038aG = m1721a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);

    /* renamed from: aH */
    public static final CipherSuite f33039aH = m1721a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);

    /* renamed from: aI */
    public static final CipherSuite f33040aI = m1721a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);

    /* renamed from: aJ */
    public static final CipherSuite f33041aJ = m1721a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);

    /* renamed from: aK */
    public static final CipherSuite f33042aK = m1721a("TLS_ECDH_anon_WITH_NULL_SHA", 49173);

    /* renamed from: aL */
    public static final CipherSuite f33043aL = m1721a("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);

    /* renamed from: aM */
    public static final CipherSuite f33044aM = m1721a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);

    /* renamed from: aN */
    public static final CipherSuite f33045aN = m1721a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);

    /* renamed from: aO */
    public static final CipherSuite f33046aO = m1721a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);

    /* renamed from: aP */
    public static final CipherSuite f33047aP = m1721a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);

    /* renamed from: aQ */
    public static final CipherSuite f33048aQ = m1721a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);

    /* renamed from: aR */
    public static final CipherSuite f33049aR = m1721a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);

    /* renamed from: aS */
    public static final CipherSuite f33050aS = m1721a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);

    /* renamed from: aT */
    public static final CipherSuite f33051aT = m1721a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);

    /* renamed from: aU */
    public static final CipherSuite f33052aU = m1721a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);

    /* renamed from: aV */
    public static final CipherSuite f33053aV = m1721a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);

    /* renamed from: aW */
    public static final CipherSuite f33054aW = m1721a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);

    /* renamed from: aX */
    public static final CipherSuite f33055aX = m1721a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);

    /* renamed from: aY */
    public static final CipherSuite f33056aY = m1721a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);

    /* renamed from: aZ */
    public static final CipherSuite f33057aZ = m1721a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);

    /* renamed from: ba */
    public static final CipherSuite f33085ba = m1721a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);

    /* renamed from: bb */
    public static final CipherSuite f33086bb = m1721a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);

    /* renamed from: bc */
    public static final CipherSuite f33087bc = m1721a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);

    /* renamed from: bd */
    public static final CipherSuite f33088bd = m1721a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);

    /* renamed from: be */
    public static final CipherSuite f33089be = m1721a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);

    /* renamed from: bf */
    public static final CipherSuite f33090bf = m1721a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);

    /* renamed from: bg */
    public static final CipherSuite f33091bg = m1721a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);

    /* renamed from: bh */
    public static final CipherSuite f33092bh = m1721a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);

    /* renamed from: bi */
    public static final CipherSuite f33093bi = m1721a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);

    /* renamed from: bj */
    public static final CipherSuite f33094bj = m1721a("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);

    /* renamed from: bk */
    public static final CipherSuite f33095bk = m1721a("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);

    /* renamed from: bl */
    public static final CipherSuite f33096bl = m1721a("TLS_AES_128_GCM_SHA256", 4865);

    /* renamed from: bm */
    public static final CipherSuite f33097bm = m1721a("TLS_AES_256_GCM_SHA384", 4866);

    /* renamed from: bn */
    public static final CipherSuite f33098bn = m1721a("TLS_CHACHA20_POLY1305_SHA256", 4867);

    /* renamed from: bo */
    public static final CipherSuite f33099bo = m1721a("TLS_AES_128_CCM_SHA256", 4868);

    /* renamed from: bp */
    public static final CipherSuite f33100bp = m1721a("TLS_AES_256_CCM_8_SHA256", 4869);

    /* renamed from: a */
    public static synchronized CipherSuite m1722a(String str) {
        CipherSuite iVar;
        synchronized (CipherSuite.class) {
            iVar = f33101br.get(str);
            if (iVar == null) {
                iVar = f33101br.get(m1719b(str));
                if (iVar == null) {
                    iVar = new CipherSuite(str);
                }
                f33101br.put(str, iVar);
            }
        }
        return iVar;
    }

    /* renamed from: b */
    private static String m1719b(String str) {
        if (str.startsWith("TLS_")) {
            return "SSL_" + str.substring(4);
        } else if (!str.startsWith("SSL_")) {
            return str;
        } else {
            return "TLS_" + str.substring(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static List<CipherSuite> m1720a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(m1722a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private CipherSuite(String str) {
        if (str != null) {
            this.f33126bq = str;
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    private static CipherSuite m1721a(String str, int i) {
        CipherSuite iVar = new CipherSuite(str);
        f33101br.put(str, iVar);
        return iVar;
    }

    /* renamed from: a */
    public String m1723a() {
        return this.f33126bq;
    }

    public String toString() {
        return this.f33126bq;
    }
}
