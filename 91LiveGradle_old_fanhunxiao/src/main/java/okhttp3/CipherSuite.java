package okhttp3;

import android.support.p006v8.renderscript.ScriptIntrinsicBLAS;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p114io.agora.rtc.Constants;

public final class CipherSuite {
    private static final Map<String, CipherSuite> INSTANCES = new TreeMap(ORDER_BY_NAME);
    static final Comparator<String> ORDER_BY_NAME = new Comparator<String>() {
        /* class okhttp3.CipherSuite.C49751 */

        public int compare(String str, String str2) {
            int min = Math.min(str.length(), str2.length());
            for (int i = 4; i < min; i++) {
                char charAt = str.charAt(i);
                char charAt2 = str2.charAt(i);
                if (charAt != charAt2) {
                    if (charAt < charAt2) {
                        return -1;
                    } else {
                        return 1;
                    }
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length == length2) {
                return 0;
            }
            if (length < length2) {
                return -1;
            }
            return 1;
        }
    };
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256 = m3323of("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384 = m3323of("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256 = m3323of("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA = m3323of("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256 = m3323of("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA = m3323of("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384 = m3323of("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
    public static final CipherSuite TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = m3323of("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
    public static final CipherSuite TLS_RSA_WITH_3DES_EDE_CBC_SHA = m3323of("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
    public static final CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA = m3323of("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
    public static final CipherSuite TLS_RSA_WITH_AES_128_GCM_SHA256 = m3323of("TLS_RSA_WITH_AES_128_GCM_SHA256", Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED);
    public static final CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA = m3323of("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
    public static final CipherSuite TLS_RSA_WITH_AES_256_GCM_SHA384 = m3323of("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
    final String javaName;

    static {
        m3323of("SSL_RSA_WITH_NULL_MD5", 1);
        m3323of("SSL_RSA_WITH_NULL_SHA", 2);
        m3323of("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        m3323of("SSL_RSA_WITH_RC4_128_MD5", 4);
        m3323of("SSL_RSA_WITH_RC4_128_SHA", 5);
        m3323of("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        m3323of("SSL_RSA_WITH_DES_CBC_SHA", 9);
        m3323of("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        m3323of("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        m3323of("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        m3323of("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        m3323of("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        m3323of("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        m3323of("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        m3323of("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        m3323of("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        m3323of("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        m3323of("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        m3323of("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        m3323of("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        m3323of("TLS_KRB5_WITH_RC4_128_SHA", 32);
        m3323of("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        m3323of("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        m3323of("TLS_KRB5_WITH_RC4_128_MD5", 36);
        m3323of("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        m3323of("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        m3323of("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        m3323of("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        m3323of("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        m3323of("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        m3323of("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        m3323of("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        m3323of("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        m3323of("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        m3323of("TLS_RSA_WITH_NULL_SHA256", 59);
        m3323of("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        m3323of("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        m3323of("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        m3323of("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        m3323of("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        m3323of("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        m3323of("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        m3323of("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        m3323of("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
        m3323of("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        m3323of("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        m3323of("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", ScriptIntrinsicBLAS.UNIT);
        m3323of("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        m3323of("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        m3323of("TLS_PSK_WITH_RC4_128_SHA", 138);
        m3323of("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
        m3323of("TLS_PSK_WITH_AES_128_CBC_SHA", TbsListener.ErrorCode.NEEDDOWNLOAD_1);
        m3323of("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
        m3323of("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        m3323of("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
        m3323of("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
        m3323of("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", TbsListener.ErrorCode.STARTDOWNLOAD_3);
        m3323of("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", TbsListener.ErrorCode.STARTDOWNLOAD_4);
        m3323of("TLS_DH_anon_WITH_AES_128_GCM_SHA256", TbsListener.ErrorCode.STARTDOWNLOAD_7);
        m3323of("TLS_DH_anon_WITH_AES_256_GCM_SHA384", TbsListener.ErrorCode.STARTDOWNLOAD_8);
        m3323of("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        m3323of("TLS_FALLBACK_SCSV", 22016);
        m3323of("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        m3323of("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        m3323of("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        m3323of("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        m3323of("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        m3323of("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        m3323of("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        m3323of("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        m3323of("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        m3323of("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        m3323of("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        m3323of("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        m3323of("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        m3323of("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        m3323of("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        m3323of("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        m3323of("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        m3323of("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        m3323of("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        m3323of("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        m3323of("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        m3323of("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        m3323of("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        m3323of("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        m3323of("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        m3323of("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        m3323of("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        m3323of("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        m3323of("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        m3323of("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        m3323of("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        m3323of("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        m3323of("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        m3323of("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        m3323of("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        m3323of("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        m3323of("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        m3323of("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
    }

    public static synchronized CipherSuite forJavaName(String str) {
        CipherSuite cipherSuite;
        synchronized (CipherSuite.class) {
            cipherSuite = INSTANCES.get(str);
            if (cipherSuite == null) {
                cipherSuite = new CipherSuite(str);
                INSTANCES.put(str, cipherSuite);
            }
        }
        return cipherSuite;
    }

    static List<CipherSuite> forJavaNames(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(forJavaName(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private CipherSuite(String str) {
        if (str != null) {
            this.javaName = str;
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: of */
    private static CipherSuite m3323of(String str, int i) {
        return forJavaName(str);
    }

    public String toString() {
        return this.javaName;
    }
}
