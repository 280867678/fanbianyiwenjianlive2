package okhttp3;

import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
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
    final String f36644bq;

    /* renamed from: a */
    static final Comparator<String> f36549a = new Comparator<String>() { // from class: okhttp3.i.1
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
    private static final Map<String, CipherSuite> f36619br = new LinkedHashMap();

    /* renamed from: b */
    public static final CipherSuite f36602b = m1721a("SSL_RSA_WITH_NULL_MD5", 1);

    /* renamed from: c */
    public static final CipherSuite f36620c = m1721a("SSL_RSA_WITH_NULL_SHA", 2);

    /* renamed from: d */
    public static final CipherSuite f36621d = m1721a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);

    /* renamed from: e */
    public static final CipherSuite f36622e = m1721a("SSL_RSA_WITH_RC4_128_MD5", 4);

    /* renamed from: f */
    public static final CipherSuite f36623f = m1721a("SSL_RSA_WITH_RC4_128_SHA", 5);

    /* renamed from: g */
    public static final CipherSuite f36624g = m1721a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);

    /* renamed from: h */
    public static final CipherSuite f36625h = m1721a("SSL_RSA_WITH_DES_CBC_SHA", 9);

    /* renamed from: i */
    public static final CipherSuite f36626i = m1721a("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);

    /* renamed from: j */
    public static final CipherSuite f36627j = m1721a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);

    /* renamed from: k */
    public static final CipherSuite f36628k = m1721a("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);

    /* renamed from: l */
    public static final CipherSuite f36629l = m1721a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);

    /* renamed from: m */
    public static final CipherSuite f36630m = m1721a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);

    /* renamed from: n */
    public static final CipherSuite f36631n = m1721a("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);

    /* renamed from: o */
    public static final CipherSuite f36632o = m1721a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);

    /* renamed from: p */
    public static final CipherSuite f36633p = m1721a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);

    /* renamed from: q */
    public static final CipherSuite f36634q = m1721a("SSL_DH_anon_WITH_RC4_128_MD5", 24);

    /* renamed from: r */
    public static final CipherSuite f36635r = m1721a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);

    /* renamed from: s */
    public static final CipherSuite f36636s = m1721a("SSL_DH_anon_WITH_DES_CBC_SHA", 26);

    /* renamed from: t */
    public static final CipherSuite f36637t = m1721a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);

    /* renamed from: u */
    public static final CipherSuite f36638u = m1721a("TLS_KRB5_WITH_DES_CBC_SHA", 30);

    /* renamed from: v */
    public static final CipherSuite f36639v = m1721a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);

    /* renamed from: w */
    public static final CipherSuite f36640w = m1721a("TLS_KRB5_WITH_RC4_128_SHA", 32);

    /* renamed from: x */
    public static final CipherSuite f36641x = m1721a("TLS_KRB5_WITH_DES_CBC_MD5", 34);

    /* renamed from: y */
    public static final CipherSuite f36642y = m1721a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);

    /* renamed from: z */
    public static final CipherSuite f36643z = m1721a("TLS_KRB5_WITH_RC4_128_MD5", 36);

    /* renamed from: A */
    public static final CipherSuite f36523A = m1721a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);

    /* renamed from: B */
    public static final CipherSuite f36524B = m1721a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);

    /* renamed from: C */
    public static final CipherSuite f36525C = m1721a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);

    /* renamed from: D */
    public static final CipherSuite f36526D = m1721a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);

    /* renamed from: E */
    public static final CipherSuite f36527E = m1721a("TLS_RSA_WITH_AES_128_CBC_SHA", 47);

    /* renamed from: F */
    public static final CipherSuite f36528F = m1721a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);

    /* renamed from: G */
    public static final CipherSuite f36529G = m1721a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);

    /* renamed from: H */
    public static final CipherSuite f36530H = m1721a("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);

    /* renamed from: I */
    public static final CipherSuite f36531I = m1721a("TLS_RSA_WITH_AES_256_CBC_SHA", 53);

    /* renamed from: J */
    public static final CipherSuite f36532J = m1721a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);

    /* renamed from: K */
    public static final CipherSuite f36533K = m1721a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);

    /* renamed from: L */
    public static final CipherSuite f36534L = m1721a("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);

    /* renamed from: M */
    public static final CipherSuite f36535M = m1721a("TLS_RSA_WITH_NULL_SHA256", 59);

    /* renamed from: N */
    public static final CipherSuite f36536N = m1721a("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);

    /* renamed from: O */
    public static final CipherSuite f36537O = m1721a("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);

    /* renamed from: P */
    public static final CipherSuite f36538P = m1721a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);

    /* renamed from: Q */
    public static final CipherSuite f36539Q = m1721a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);

    /* renamed from: R */
    public static final CipherSuite f36540R = m1721a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);

    /* renamed from: S */
    public static final CipherSuite f36541S = m1721a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);

    /* renamed from: T */
    public static final CipherSuite f36542T = m1721a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);

    /* renamed from: U */
    public static final CipherSuite f36543U = m1721a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);

    /* renamed from: V */
    public static final CipherSuite f36544V = m1721a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);

    /* renamed from: W */
    public static final CipherSuite f36545W = m1721a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);

    /* renamed from: X */
    public static final CipherSuite f36546X = m1721a("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);

    /* renamed from: Y */
    public static final CipherSuite f36547Y = m1721a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);

    /* renamed from: Z */
    public static final CipherSuite f36548Z = m1721a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", TsExtractor.f16807o);

    /* renamed from: aa */
    public static final CipherSuite f36576aa = m1721a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);

    /* renamed from: ab */
    public static final CipherSuite f36577ab = m1721a("TLS_PSK_WITH_RC4_128_SHA", TsExtractor.f16805m);

    /* renamed from: ac */
    public static final CipherSuite f36578ac = m1721a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);

    /* renamed from: ad */
    public static final CipherSuite f36579ad = m1721a("TLS_PSK_WITH_AES_128_CBC_SHA", 140);

    /* renamed from: ae */
    public static final CipherSuite f36580ae = m1721a("TLS_PSK_WITH_AES_256_CBC_SHA", 141);

    /* renamed from: af */
    public static final CipherSuite f36581af = m1721a("TLS_RSA_WITH_SEED_CBC_SHA", 150);

    /* renamed from: ag */
    public static final CipherSuite f36582ag = m1721a("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);

    /* renamed from: ah */
    public static final CipherSuite f36583ah = m1721a("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);

    /* renamed from: ai */
    public static final CipherSuite f36584ai = m1721a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);

    /* renamed from: aj */
    public static final CipherSuite f36585aj = m1721a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);

    /* renamed from: ak */
    public static final CipherSuite f36586ak = m1721a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);

    /* renamed from: al */
    public static final CipherSuite f36587al = m1721a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);

    /* renamed from: am */
    public static final CipherSuite f36588am = m1721a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);

    /* renamed from: an */
    public static final CipherSuite f36589an = m1721a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);

    /* renamed from: ao */
    public static final CipherSuite f36590ao = m1721a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);

    /* renamed from: ap */
    public static final CipherSuite f36591ap = m1721a("TLS_FALLBACK_SCSV", 22016);

    /* renamed from: aq */
    public static final CipherSuite f36592aq = m1721a("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);

    /* renamed from: ar */
    public static final CipherSuite f36593ar = m1721a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);

    /* renamed from: as */
    public static final CipherSuite f36594as = m1721a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);

    /* renamed from: at */
    public static final CipherSuite f36595at = m1721a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);

    /* renamed from: au */
    public static final CipherSuite f36596au = m1721a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);

    /* renamed from: av */
    public static final CipherSuite f36597av = m1721a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);

    /* renamed from: aw */
    public static final CipherSuite f36598aw = m1721a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);

    /* renamed from: ax */
    public static final CipherSuite f36599ax = m1721a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);

    /* renamed from: ay */
    public static final CipherSuite f36600ay = m1721a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);

    /* renamed from: az */
    public static final CipherSuite f36601az = m1721a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);

    /* renamed from: aA */
    public static final CipherSuite f36550aA = m1721a("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);

    /* renamed from: aB */
    public static final CipherSuite f36551aB = m1721a("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);

    /* renamed from: aC */
    public static final CipherSuite f36552aC = m1721a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);

    /* renamed from: aD */
    public static final CipherSuite f36553aD = m1721a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);

    /* renamed from: aE */
    public static final CipherSuite f36554aE = m1721a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);

    /* renamed from: aF */
    public static final CipherSuite f36555aF = m1721a("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);

    /* renamed from: aG */
    public static final CipherSuite f36556aG = m1721a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);

    /* renamed from: aH */
    public static final CipherSuite f36557aH = m1721a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);

    /* renamed from: aI */
    public static final CipherSuite f36558aI = m1721a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);

    /* renamed from: aJ */
    public static final CipherSuite f36559aJ = m1721a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);

    /* renamed from: aK */
    public static final CipherSuite f36560aK = m1721a("TLS_ECDH_anon_WITH_NULL_SHA", 49173);

    /* renamed from: aL */
    public static final CipherSuite f36561aL = m1721a("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);

    /* renamed from: aM */
    public static final CipherSuite f36562aM = m1721a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);

    /* renamed from: aN */
    public static final CipherSuite f36563aN = m1721a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);

    /* renamed from: aO */
    public static final CipherSuite f36564aO = m1721a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);

    /* renamed from: aP */
    public static final CipherSuite f36565aP = m1721a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);

    /* renamed from: aQ */
    public static final CipherSuite f36566aQ = m1721a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);

    /* renamed from: aR */
    public static final CipherSuite f36567aR = m1721a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);

    /* renamed from: aS */
    public static final CipherSuite f36568aS = m1721a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);

    /* renamed from: aT */
    public static final CipherSuite f36569aT = m1721a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);

    /* renamed from: aU */
    public static final CipherSuite f36570aU = m1721a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);

    /* renamed from: aV */
    public static final CipherSuite f36571aV = m1721a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);

    /* renamed from: aW */
    public static final CipherSuite f36572aW = m1721a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);

    /* renamed from: aX */
    public static final CipherSuite f36573aX = m1721a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);

    /* renamed from: aY */
    public static final CipherSuite f36574aY = m1721a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);

    /* renamed from: aZ */
    public static final CipherSuite f36575aZ = m1721a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);

    /* renamed from: ba */
    public static final CipherSuite f36603ba = m1721a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);

    /* renamed from: bb */
    public static final CipherSuite f36604bb = m1721a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);

    /* renamed from: bc */
    public static final CipherSuite f36605bc = m1721a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);

    /* renamed from: bd */
    public static final CipherSuite f36606bd = m1721a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);

    /* renamed from: be */
    public static final CipherSuite f36607be = m1721a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);

    /* renamed from: bf */
    public static final CipherSuite f36608bf = m1721a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);

    /* renamed from: bg */
    public static final CipherSuite f36609bg = m1721a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);

    /* renamed from: bh */
    public static final CipherSuite f36610bh = m1721a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);

    /* renamed from: bi */
    public static final CipherSuite f36611bi = m1721a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);

    /* renamed from: bj */
    public static final CipherSuite f36612bj = m1721a("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);

    /* renamed from: bk */
    public static final CipherSuite f36613bk = m1721a("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);

    /* renamed from: bl */
    public static final CipherSuite f36614bl = m1721a("TLS_AES_128_GCM_SHA256", 4865);

    /* renamed from: bm */
    public static final CipherSuite f36615bm = m1721a("TLS_AES_256_GCM_SHA384", 4866);

    /* renamed from: bn */
    public static final CipherSuite f36616bn = m1721a("TLS_CHACHA20_POLY1305_SHA256", 4867);

    /* renamed from: bo */
    public static final CipherSuite f36617bo = m1721a("TLS_AES_128_CCM_SHA256", 4868);

    /* renamed from: bp */
    public static final CipherSuite f36618bp = m1721a("TLS_AES_256_CCM_8_SHA256", 4869);

    /* renamed from: a */
    public static synchronized CipherSuite m1722a(String str) {
        CipherSuite iVar;
        synchronized (CipherSuite.class) {
            iVar = f36619br.get(str);
            if (iVar == null) {
                iVar = f36619br.get(m1719b(str));
                if (iVar == null) {
                    iVar = new CipherSuite(str);
                }
                f36619br.put(str, iVar);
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
            this.f36644bq = str;
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    private static CipherSuite m1721a(String str, int i) {
        CipherSuite iVar = new CipherSuite(str);
        f36619br.put(str, iVar);
        return iVar;
    }

    /* renamed from: a */
    public String m1723a() {
        return this.f36644bq;
    }

    public String toString() {
        return this.f36644bq;
    }
}
