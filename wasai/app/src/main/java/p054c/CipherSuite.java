package p054c;

import com.tencent.imsdk.TIMImageElem;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: c.h */
/* loaded from: classes.dex */
public final class CipherSuite {

    /* renamed from: bj */
    final String f5010bj;

    /* renamed from: a */
    static final Comparator<String> f4922a = new Comparator<String>() { // from class: c.h.1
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

    /* renamed from: bk */
    private static final Map<String, CipherSuite> f4985bk = new TreeMap(f4922a);

    /* renamed from: b */
    public static final CipherSuite f4975b = m21106a("SSL_RSA_WITH_NULL_MD5", 1);

    /* renamed from: c */
    public static final CipherSuite f4986c = m21106a("SSL_RSA_WITH_NULL_SHA", 2);

    /* renamed from: d */
    public static final CipherSuite f4987d = m21106a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);

    /* renamed from: e */
    public static final CipherSuite f4988e = m21106a("SSL_RSA_WITH_RC4_128_MD5", 4);

    /* renamed from: f */
    public static final CipherSuite f4989f = m21106a("SSL_RSA_WITH_RC4_128_SHA", 5);

    /* renamed from: g */
    public static final CipherSuite f4990g = m21106a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);

    /* renamed from: h */
    public static final CipherSuite f4991h = m21106a("SSL_RSA_WITH_DES_CBC_SHA", 9);

    /* renamed from: i */
    public static final CipherSuite f4992i = m21106a("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);

    /* renamed from: j */
    public static final CipherSuite f4993j = m21106a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);

    /* renamed from: k */
    public static final CipherSuite f4994k = m21106a("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);

    /* renamed from: l */
    public static final CipherSuite f4995l = m21106a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);

    /* renamed from: m */
    public static final CipherSuite f4996m = m21106a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);

    /* renamed from: n */
    public static final CipherSuite f4997n = m21106a("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);

    /* renamed from: o */
    public static final CipherSuite f4998o = m21106a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);

    /* renamed from: p */
    public static final CipherSuite f4999p = m21106a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);

    /* renamed from: q */
    public static final CipherSuite f5000q = m21106a("SSL_DH_anon_WITH_RC4_128_MD5", 24);

    /* renamed from: r */
    public static final CipherSuite f5001r = m21106a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);

    /* renamed from: s */
    public static final CipherSuite f5002s = m21106a("SSL_DH_anon_WITH_DES_CBC_SHA", 26);

    /* renamed from: t */
    public static final CipherSuite f5003t = m21106a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);

    /* renamed from: u */
    public static final CipherSuite f5004u = m21106a("TLS_KRB5_WITH_DES_CBC_SHA", 30);

    /* renamed from: v */
    public static final CipherSuite f5005v = m21106a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);

    /* renamed from: w */
    public static final CipherSuite f5006w = m21106a("TLS_KRB5_WITH_RC4_128_SHA", 32);

    /* renamed from: x */
    public static final CipherSuite f5007x = m21106a("TLS_KRB5_WITH_DES_CBC_MD5", 34);

    /* renamed from: y */
    public static final CipherSuite f5008y = m21106a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);

    /* renamed from: z */
    public static final CipherSuite f5009z = m21106a("TLS_KRB5_WITH_RC4_128_MD5", 36);

    /* renamed from: A */
    public static final CipherSuite f4896A = m21106a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);

    /* renamed from: B */
    public static final CipherSuite f4897B = m21106a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);

    /* renamed from: C */
    public static final CipherSuite f4898C = m21106a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);

    /* renamed from: D */
    public static final CipherSuite f4899D = m21106a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);

    /* renamed from: E */
    public static final CipherSuite f4900E = m21106a("TLS_RSA_WITH_AES_128_CBC_SHA", 47);

    /* renamed from: F */
    public static final CipherSuite f4901F = m21106a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);

    /* renamed from: G */
    public static final CipherSuite f4902G = m21106a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);

    /* renamed from: H */
    public static final CipherSuite f4903H = m21106a("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);

    /* renamed from: I */
    public static final CipherSuite f4904I = m21106a("TLS_RSA_WITH_AES_256_CBC_SHA", 53);

    /* renamed from: J */
    public static final CipherSuite f4905J = m21106a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);

    /* renamed from: K */
    public static final CipherSuite f4906K = m21106a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);

    /* renamed from: L */
    public static final CipherSuite f4907L = m21106a("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);

    /* renamed from: M */
    public static final CipherSuite f4908M = m21106a("TLS_RSA_WITH_NULL_SHA256", 59);

    /* renamed from: N */
    public static final CipherSuite f4909N = m21106a("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);

    /* renamed from: O */
    public static final CipherSuite f4910O = m21106a("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);

    /* renamed from: P */
    public static final CipherSuite f4911P = m21106a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);

    /* renamed from: Q */
    public static final CipherSuite f4912Q = m21106a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);

    /* renamed from: R */
    public static final CipherSuite f4913R = m21106a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);

    /* renamed from: S */
    public static final CipherSuite f4914S = m21106a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);

    /* renamed from: T */
    public static final CipherSuite f4915T = m21106a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);

    /* renamed from: U */
    public static final CipherSuite f4916U = m21106a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);

    /* renamed from: V */
    public static final CipherSuite f4917V = m21106a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);

    /* renamed from: W */
    public static final CipherSuite f4918W = m21106a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);

    /* renamed from: X */
    public static final CipherSuite f4919X = m21106a("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);

    /* renamed from: Y */
    public static final CipherSuite f4920Y = m21106a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", MessageInfo.MSG_TYPE_CUSTOM_ANCHOR_CALL);

    /* renamed from: Z */
    public static final CipherSuite f4921Z = m21106a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);

    /* renamed from: aa */
    public static final CipherSuite f4949aa = m21106a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);

    /* renamed from: ab */
    public static final CipherSuite f4950ab = m21106a("TLS_PSK_WITH_RC4_128_SHA", 138);

    /* renamed from: ac */
    public static final CipherSuite f4951ac = m21106a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);

    /* renamed from: ad */
    public static final CipherSuite f4952ad = m21106a("TLS_PSK_WITH_AES_128_CBC_SHA", 140);

    /* renamed from: ae */
    public static final CipherSuite f4953ae = m21106a("TLS_PSK_WITH_AES_256_CBC_SHA", 141);

    /* renamed from: af */
    public static final CipherSuite f4954af = m21106a("TLS_RSA_WITH_SEED_CBC_SHA", 150);

    /* renamed from: ag */
    public static final CipherSuite f4955ag = m21106a("TLS_RSA_WITH_AES_128_GCM_SHA256", Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED);

    /* renamed from: ah */
    public static final CipherSuite f4956ah = m21106a("TLS_RSA_WITH_AES_256_GCM_SHA384", Constants.ERR_MODULE_NOT_FOUND);

    /* renamed from: ai */
    public static final CipherSuite f4957ai = m21106a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);

    /* renamed from: aj */
    public static final CipherSuite f4958aj = m21106a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);

    /* renamed from: ak */
    public static final CipherSuite f4959ak = m21106a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);

    /* renamed from: al */
    public static final CipherSuite f4960al = m21106a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);

    /* renamed from: am */
    public static final CipherSuite f4961am = m21106a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);

    /* renamed from: an */
    public static final CipherSuite f4962an = m21106a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);

    /* renamed from: ao */
    public static final CipherSuite f4963ao = m21106a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);

    /* renamed from: ap */
    public static final CipherSuite f4964ap = m21106a("TLS_FALLBACK_SCSV", 22016);

    /* renamed from: aq */
    public static final CipherSuite f4965aq = m21106a("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);

    /* renamed from: ar */
    public static final CipherSuite f4966ar = m21106a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);

    /* renamed from: as */
    public static final CipherSuite f4967as = m21106a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);

    /* renamed from: at */
    public static final CipherSuite f4968at = m21106a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);

    /* renamed from: au */
    public static final CipherSuite f4969au = m21106a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);

    /* renamed from: av */
    public static final CipherSuite f4970av = m21106a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);

    /* renamed from: aw */
    public static final CipherSuite f4971aw = m21106a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);

    /* renamed from: ax */
    public static final CipherSuite f4972ax = m21106a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);

    /* renamed from: ay */
    public static final CipherSuite f4973ay = m21106a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);

    /* renamed from: az */
    public static final CipherSuite f4974az = m21106a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);

    /* renamed from: aA */
    public static final CipherSuite f4923aA = m21106a("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);

    /* renamed from: aB */
    public static final CipherSuite f4924aB = m21106a("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);

    /* renamed from: aC */
    public static final CipherSuite f4925aC = m21106a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);

    /* renamed from: aD */
    public static final CipherSuite f4926aD = m21106a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);

    /* renamed from: aE */
    public static final CipherSuite f4927aE = m21106a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);

    /* renamed from: aF */
    public static final CipherSuite f4928aF = m21106a("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);

    /* renamed from: aG */
    public static final CipherSuite f4929aG = m21106a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);

    /* renamed from: aH */
    public static final CipherSuite f4930aH = m21106a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);

    /* renamed from: aI */
    public static final CipherSuite f4931aI = m21106a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);

    /* renamed from: aJ */
    public static final CipherSuite f4932aJ = m21106a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);

    /* renamed from: aK */
    public static final CipherSuite f4933aK = m21106a("TLS_ECDH_anon_WITH_NULL_SHA", 49173);

    /* renamed from: aL */
    public static final CipherSuite f4934aL = m21106a("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);

    /* renamed from: aM */
    public static final CipherSuite f4935aM = m21106a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);

    /* renamed from: aN */
    public static final CipherSuite f4936aN = m21106a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);

    /* renamed from: aO */
    public static final CipherSuite f4937aO = m21106a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);

    /* renamed from: aP */
    public static final CipherSuite f4938aP = m21106a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);

    /* renamed from: aQ */
    public static final CipherSuite f4939aQ = m21106a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);

    /* renamed from: aR */
    public static final CipherSuite f4940aR = m21106a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);

    /* renamed from: aS */
    public static final CipherSuite f4941aS = m21106a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);

    /* renamed from: aT */
    public static final CipherSuite f4942aT = m21106a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);

    /* renamed from: aU */
    public static final CipherSuite f4943aU = m21106a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);

    /* renamed from: aV */
    public static final CipherSuite f4944aV = m21106a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);

    /* renamed from: aW */
    public static final CipherSuite f4945aW = m21106a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);

    /* renamed from: aX */
    public static final CipherSuite f4946aX = m21106a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);

    /* renamed from: aY */
    public static final CipherSuite f4947aY = m21106a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);

    /* renamed from: aZ */
    public static final CipherSuite f4948aZ = m21106a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);

    /* renamed from: ba */
    public static final CipherSuite f4976ba = m21106a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);

    /* renamed from: bb */
    public static final CipherSuite f4977bb = m21106a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);

    /* renamed from: bc */
    public static final CipherSuite f4978bc = m21106a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);

    /* renamed from: bd */
    public static final CipherSuite f4979bd = m21106a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);

    /* renamed from: be */
    public static final CipherSuite f4980be = m21106a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);

    /* renamed from: bf */
    public static final CipherSuite f4981bf = m21106a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);

    /* renamed from: bg */
    public static final CipherSuite f4982bg = m21106a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);

    /* renamed from: bh */
    public static final CipherSuite f4983bh = m21106a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);

    /* renamed from: bi */
    public static final CipherSuite f4984bi = m21106a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);

    /* renamed from: a */
    public static synchronized CipherSuite m21107a(String str) {
        CipherSuite hVar;
        synchronized (CipherSuite.class) {
            hVar = f4985bk.get(str);
            if (hVar == null) {
                hVar = new CipherSuite(str);
                f4985bk.put(str, hVar);
            }
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static List<CipherSuite> m21105a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(m21107a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private CipherSuite(String str) {
        if (str != null) {
            this.f5010bj = str;
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    private static CipherSuite m21106a(String str, int i) {
        return m21107a(str);
    }

    public String toString() {
        return this.f5010bj;
    }
}
