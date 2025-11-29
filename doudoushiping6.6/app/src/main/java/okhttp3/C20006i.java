package okhttp3;

import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: okhttp3.i */
/* loaded from: classes3.dex */
public final class C20006i {

    /* renamed from: bq */
    final String f61593bq;

    /* renamed from: a */
    static final Comparator<String> f61498a = new Comparator<String>() { // from class: okhttp3.i.1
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
    private static final Map<String, C20006i> f61568br = new LinkedHashMap();

    /* renamed from: b */
    public static final C20006i f61551b = m8406a("SSL_RSA_WITH_NULL_MD5", 1);

    /* renamed from: c */
    public static final C20006i f61569c = m8406a("SSL_RSA_WITH_NULL_SHA", 2);

    /* renamed from: d */
    public static final C20006i f61570d = m8406a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);

    /* renamed from: e */
    public static final C20006i f61571e = m8406a("SSL_RSA_WITH_RC4_128_MD5", 4);

    /* renamed from: f */
    public static final C20006i f61572f = m8406a("SSL_RSA_WITH_RC4_128_SHA", 5);

    /* renamed from: g */
    public static final C20006i f61573g = m8406a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);

    /* renamed from: h */
    public static final C20006i f61574h = m8406a("SSL_RSA_WITH_DES_CBC_SHA", 9);

    /* renamed from: i */
    public static final C20006i f61575i = m8406a("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);

    /* renamed from: j */
    public static final C20006i f61576j = m8406a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);

    /* renamed from: k */
    public static final C20006i f61577k = m8406a("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);

    /* renamed from: l */
    public static final C20006i f61578l = m8406a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);

    /* renamed from: m */
    public static final C20006i f61579m = m8406a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);

    /* renamed from: n */
    public static final C20006i f61580n = m8406a("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);

    /* renamed from: o */
    public static final C20006i f61581o = m8406a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);

    /* renamed from: p */
    public static final C20006i f61582p = m8406a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);

    /* renamed from: q */
    public static final C20006i f61583q = m8406a("SSL_DH_anon_WITH_RC4_128_MD5", 24);

    /* renamed from: r */
    public static final C20006i f61584r = m8406a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);

    /* renamed from: s */
    public static final C20006i f61585s = m8406a("SSL_DH_anon_WITH_DES_CBC_SHA", 26);

    /* renamed from: t */
    public static final C20006i f61586t = m8406a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);

    /* renamed from: u */
    public static final C20006i f61587u = m8406a("TLS_KRB5_WITH_DES_CBC_SHA", 30);

    /* renamed from: v */
    public static final C20006i f61588v = m8406a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);

    /* renamed from: w */
    public static final C20006i f61589w = m8406a("TLS_KRB5_WITH_RC4_128_SHA", 32);

    /* renamed from: x */
    public static final C20006i f61590x = m8406a("TLS_KRB5_WITH_DES_CBC_MD5", 34);

    /* renamed from: y */
    public static final C20006i f61591y = m8406a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);

    /* renamed from: z */
    public static final C20006i f61592z = m8406a("TLS_KRB5_WITH_RC4_128_MD5", 36);

    /* renamed from: A */
    public static final C20006i f61472A = m8406a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);

    /* renamed from: B */
    public static final C20006i f61473B = m8406a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);

    /* renamed from: C */
    public static final C20006i f61474C = m8406a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);

    /* renamed from: D */
    public static final C20006i f61475D = m8406a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);

    /* renamed from: E */
    public static final C20006i f61476E = m8406a("TLS_RSA_WITH_AES_128_CBC_SHA", 47);

    /* renamed from: F */
    public static final C20006i f61477F = m8406a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);

    /* renamed from: G */
    public static final C20006i f61478G = m8406a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);

    /* renamed from: H */
    public static final C20006i f61479H = m8406a("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);

    /* renamed from: I */
    public static final C20006i f61480I = m8406a("TLS_RSA_WITH_AES_256_CBC_SHA", 53);

    /* renamed from: J */
    public static final C20006i f61481J = m8406a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);

    /* renamed from: K */
    public static final C20006i f61482K = m8406a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);

    /* renamed from: L */
    public static final C20006i f61483L = m8406a("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);

    /* renamed from: M */
    public static final C20006i f61484M = m8406a("TLS_RSA_WITH_NULL_SHA256", 59);

    /* renamed from: N */
    public static final C20006i f61485N = m8406a("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);

    /* renamed from: O */
    public static final C20006i f61486O = m8406a("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);

    /* renamed from: P */
    public static final C20006i f61487P = m8406a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);

    /* renamed from: Q */
    public static final C20006i f61488Q = m8406a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);

    /* renamed from: R */
    public static final C20006i f61489R = m8406a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);

    /* renamed from: S */
    public static final C20006i f61490S = m8406a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);

    /* renamed from: T */
    public static final C20006i f61491T = m8406a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);

    /* renamed from: U */
    public static final C20006i f61492U = m8406a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);

    /* renamed from: V */
    public static final C20006i f61493V = m8406a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);

    /* renamed from: W */
    public static final C20006i f61494W = m8406a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);

    /* renamed from: X */
    public static final C20006i f61495X = m8406a("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);

    /* renamed from: Y */
    public static final C20006i f61496Y = m8406a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", Opcodes.LONG_TO_INT);

    /* renamed from: Z */
    public static final C20006i f61497Z = m8406a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);

    /* renamed from: aa */
    public static final C20006i f61525aa = m8406a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", Opcodes.FLOAT_TO_LONG);

    /* renamed from: ab */
    public static final C20006i f61526ab = m8406a("TLS_PSK_WITH_RC4_128_SHA", 138);

    /* renamed from: ac */
    public static final C20006i f61527ac = m8406a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", Opcodes.DOUBLE_TO_LONG);

    /* renamed from: ad */
    public static final C20006i f61528ad = m8406a("TLS_PSK_WITH_AES_128_CBC_SHA", 140);

    /* renamed from: ae */
    public static final C20006i f61529ae = m8406a("TLS_PSK_WITH_AES_256_CBC_SHA", 141);

    /* renamed from: af */
    public static final C20006i f61530af = m8406a("TLS_RSA_WITH_SEED_CBC_SHA", 150);

    /* renamed from: ag */
    public static final C20006i f61531ag = m8406a("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);

    /* renamed from: ah */
    public static final C20006i f61532ah = m8406a("TLS_RSA_WITH_AES_256_GCM_SHA384", Opcodes.MUL_LONG);

    /* renamed from: ai */
    public static final C20006i f61533ai = m8406a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", Opcodes.DIV_LONG);

    /* renamed from: aj */
    public static final C20006i f61534aj = m8406a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", Opcodes.REM_LONG);

    /* renamed from: ak */
    public static final C20006i f61535ak = m8406a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);

    /* renamed from: al */
    public static final C20006i f61536al = m8406a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);

    /* renamed from: am */
    public static final C20006i f61537am = m8406a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);

    /* renamed from: an */
    public static final C20006i f61538an = m8406a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);

    /* renamed from: ao */
    public static final C20006i f61539ao = m8406a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);

    /* renamed from: ap */
    public static final C20006i f61540ap = m8406a("TLS_FALLBACK_SCSV", 22016);

    /* renamed from: aq */
    public static final C20006i f61541aq = m8406a("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);

    /* renamed from: ar */
    public static final C20006i f61542ar = m8406a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);

    /* renamed from: as */
    public static final C20006i f61543as = m8406a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);

    /* renamed from: at */
    public static final C20006i f61544at = m8406a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);

    /* renamed from: au */
    public static final C20006i f61545au = m8406a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);

    /* renamed from: av */
    public static final C20006i f61546av = m8406a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);

    /* renamed from: aw */
    public static final C20006i f61547aw = m8406a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);

    /* renamed from: ax */
    public static final C20006i f61548ax = m8406a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);

    /* renamed from: ay */
    public static final C20006i f61549ay = m8406a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);

    /* renamed from: az */
    public static final C20006i f61550az = m8406a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);

    /* renamed from: aA */
    public static final C20006i f61499aA = m8406a("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);

    /* renamed from: aB */
    public static final C20006i f61500aB = m8406a("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);

    /* renamed from: aC */
    public static final C20006i f61501aC = m8406a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);

    /* renamed from: aD */
    public static final C20006i f61502aD = m8406a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);

    /* renamed from: aE */
    public static final C20006i f61503aE = m8406a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);

    /* renamed from: aF */
    public static final C20006i f61504aF = m8406a("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);

    /* renamed from: aG */
    public static final C20006i f61505aG = m8406a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);

    /* renamed from: aH */
    public static final C20006i f61506aH = m8406a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);

    /* renamed from: aI */
    public static final C20006i f61507aI = m8406a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);

    /* renamed from: aJ */
    public static final C20006i f61508aJ = m8406a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);

    /* renamed from: aK */
    public static final C20006i f61509aK = m8406a("TLS_ECDH_anon_WITH_NULL_SHA", 49173);

    /* renamed from: aL */
    public static final C20006i f61510aL = m8406a("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);

    /* renamed from: aM */
    public static final C20006i f61511aM = m8406a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);

    /* renamed from: aN */
    public static final C20006i f61512aN = m8406a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);

    /* renamed from: aO */
    public static final C20006i f61513aO = m8406a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);

    /* renamed from: aP */
    public static final C20006i f61514aP = m8406a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);

    /* renamed from: aQ */
    public static final C20006i f61515aQ = m8406a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);

    /* renamed from: aR */
    public static final C20006i f61516aR = m8406a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);

    /* renamed from: aS */
    public static final C20006i f61517aS = m8406a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);

    /* renamed from: aT */
    public static final C20006i f61518aT = m8406a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);

    /* renamed from: aU */
    public static final C20006i f61519aU = m8406a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);

    /* renamed from: aV */
    public static final C20006i f61520aV = m8406a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);

    /* renamed from: aW */
    public static final C20006i f61521aW = m8406a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);

    /* renamed from: aX */
    public static final C20006i f61522aX = m8406a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);

    /* renamed from: aY */
    public static final C20006i f61523aY = m8406a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);

    /* renamed from: aZ */
    public static final C20006i f61524aZ = m8406a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);

    /* renamed from: ba */
    public static final C20006i f61552ba = m8406a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);

    /* renamed from: bb */
    public static final C20006i f61553bb = m8406a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);

    /* renamed from: bc */
    public static final C20006i f61554bc = m8406a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);

    /* renamed from: bd */
    public static final C20006i f61555bd = m8406a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);

    /* renamed from: be */
    public static final C20006i f61556be = m8406a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);

    /* renamed from: bf */
    public static final C20006i f61557bf = m8406a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);

    /* renamed from: bg */
    public static final C20006i f61558bg = m8406a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);

    /* renamed from: bh */
    public static final C20006i f61559bh = m8406a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);

    /* renamed from: bi */
    public static final C20006i f61560bi = m8406a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);

    /* renamed from: bj */
    public static final C20006i f61561bj = m8406a("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);

    /* renamed from: bk */
    public static final C20006i f61562bk = m8406a("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);

    /* renamed from: bl */
    public static final C20006i f61563bl = m8406a("TLS_AES_128_GCM_SHA256", 4865);

    /* renamed from: bm */
    public static final C20006i f61564bm = m8406a("TLS_AES_256_GCM_SHA384", 4866);

    /* renamed from: bn */
    public static final C20006i f61565bn = m8406a("TLS_CHACHA20_POLY1305_SHA256", 4867);

    /* renamed from: bo */
    public static final C20006i f61566bo = m8406a("TLS_AES_128_CCM_SHA256", 4868);

    /* renamed from: bp */
    public static final C20006i f61567bp = m8406a("TLS_AES_256_CCM_8_SHA256", 4869);

    /* renamed from: a */
    public static synchronized C20006i m8407a(String str) {
        C20006i iVar;
        synchronized (C20006i.class) {
            iVar = f61568br.get(str);
            if (iVar == null) {
                iVar = f61568br.get(m8404b(str));
                if (iVar == null) {
                    iVar = new C20006i(str);
                }
                f61568br.put(str, iVar);
            }
        }
        return iVar;
    }

    /* renamed from: b */
    private static String m8404b(String str) {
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
    public static List<C20006i> m8405a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(m8407a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private C20006i(String str) {
        if (str != null) {
            this.f61593bq = str;
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    private static C20006i m8406a(String str, int i) {
        C20006i iVar = new C20006i(str);
        f61568br.put(str, iVar);
        return iVar;
    }

    /* renamed from: a */
    public String m8408a() {
        return this.f61593bq;
    }

    public String toString() {
        return this.f61593bq;
    }
}
