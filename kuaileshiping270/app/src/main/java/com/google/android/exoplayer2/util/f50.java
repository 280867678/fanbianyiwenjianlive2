package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class f50 {
    public final String OooO00o;
    public static final Comparator<String> OooO0O0 = u40.OooO0Oo;
    public static final Map<String, f50> OooO0OO = new LinkedHashMap();
    public static final f50 OooO0Oo = OooO0OO("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
    public static final f50 OooO0o0 = OooO0OO("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
    public static final f50 OooO0o = OooO0OO("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
    public static final f50 OooO0oO = OooO0OO("TLS_RSA_WITH_AES_128_GCM_SHA256", Cea708Decoder.COMMAND_DF4);
    public static final f50 OooO0oo = OooO0OO("TLS_RSA_WITH_AES_256_GCM_SHA384", Cea708Decoder.COMMAND_DF5);
    public static final f50 OooO = OooO0OO("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
    public static final f50 OooOO0 = OooO0OO("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
    public static final f50 OooOO0O = OooO0OO("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
    public static final f50 OooOO0o = OooO0OO("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
    public static final f50 OooOOO0 = OooO0OO("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
    public static final f50 OooOOO = OooO0OO("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
    public static final f50 OooOOOO = OooO0OO("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
    public static final f50 OooOOOo = OooO0OO("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    public static final f50 OooOOo0 = OooO0OO("TLS_AES_128_GCM_SHA256", 4865);
    public static final f50 OooOOo = OooO0OO("TLS_AES_256_GCM_SHA384", 4866);
    public static final f50 OooOOoo = OooO0OO("TLS_CHACHA20_POLY1305_SHA256", 4867);

    static {
        OooO0OO("SSL_RSA_WITH_NULL_MD5", 1);
        OooO0OO("SSL_RSA_WITH_NULL_SHA", 2);
        OooO0OO("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        OooO0OO("SSL_RSA_WITH_RC4_128_MD5", 4);
        OooO0OO("SSL_RSA_WITH_RC4_128_SHA", 5);
        OooO0OO("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        OooO0OO("SSL_RSA_WITH_DES_CBC_SHA", 9);
        OooO0OO("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        OooO0OO("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        OooO0OO("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        OooO0OO("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        OooO0OO("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        OooO0OO("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        OooO0OO("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        OooO0OO("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        OooO0OO("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        OooO0OO("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        OooO0OO("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        OooO0OO("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        OooO0OO("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        OooO0OO("TLS_KRB5_WITH_RC4_128_SHA", 32);
        OooO0OO("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        OooO0OO("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        OooO0OO("TLS_KRB5_WITH_RC4_128_MD5", 36);
        OooO0OO("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        OooO0OO("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        OooO0OO("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        OooO0OO("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        OooO0OO("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        OooO0OO("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        OooO0OO("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        OooO0OO("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        OooO0OO("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        OooO0OO("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        OooO0OO("TLS_RSA_WITH_NULL_SHA256", 59);
        OooO0OO("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        OooO0OO("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        OooO0OO("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        OooO0OO("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        OooO0OO("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        OooO0OO("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        OooO0OO("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        OooO0OO("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        OooO0OO("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
        OooO0OO("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        OooO0OO("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        OooO0OO("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", Cea708Decoder.COMMAND_CW4);
        OooO0OO("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        OooO0OO("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        OooO0OO("TLS_PSK_WITH_RC4_128_SHA", 138);
        OooO0OO("TLS_PSK_WITH_3DES_EDE_CBC_SHA", Cea708Decoder.COMMAND_TGW);
        OooO0OO("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        OooO0OO("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
        OooO0OO("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        OooO0OO("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", Cea708Decoder.COMMAND_DF6);
        OooO0OO("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
        OooO0OO("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", TbsListener.ErrorCode.STARTDOWNLOAD_3);
        OooO0OO("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
        OooO0OO("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
        OooO0OO("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
        OooO0OO("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        OooO0OO("TLS_FALLBACK_SCSV", 22016);
        OooO0OO("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        OooO0OO("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        OooO0OO("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        OooO0OO("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        OooO0OO("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        OooO0OO("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        OooO0OO("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        OooO0OO("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        OooO0OO("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        OooO0OO("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        OooO0OO("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        OooO0OO("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        OooO0OO("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        OooO0OO("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        OooO0OO("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        OooO0OO("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        OooO0OO("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        OooO0OO("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        OooO0OO("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        OooO0OO("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        OooO0OO("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        OooO0OO("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        OooO0OO("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        OooO0OO("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        OooO0OO("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        OooO0OO("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        OooO0OO("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        OooO0OO("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        OooO0OO("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        OooO0OO("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        OooO0OO("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        OooO0OO("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        OooO0OO("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        OooO0OO("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        OooO0OO("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        OooO0OO("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        OooO0OO("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        OooO0OO("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        OooO0OO("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        OooO0OO("TLS_AES_128_CCM_SHA256", 4868);
        OooO0OO("TLS_AES_128_CCM_8_SHA256", 4869);
    }

    public f50(String str) {
        if (str != null) {
            this.OooO00o = str;
            return;
        }
        throw null;
    }

    public static synchronized f50 OooO00o(String str) {
        f50 f50Var;
        synchronized (f50.class) {
            f50Var = OooO0OO.get(str);
            if (f50Var == null) {
                f50Var = OooO0OO.get(OooO0o(str));
                if (f50Var == null) {
                    f50Var = new f50(str);
                }
                OooO0OO.put(str, f50Var);
            }
        }
        return f50Var;
    }

    public static List<f50> OooO0O0(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(OooO00o(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static f50 OooO0OO(String str, int i) {
        f50 f50Var = new f50(str);
        OooO0OO.put(str, f50Var);
        return f50Var;
    }

    public static String OooO0o(String str) {
        if (str.startsWith("TLS_")) {
            return "SSL_" + str.substring(4);
        } else if (!str.startsWith("SSL_")) {
            return str;
        } else {
            return "TLS_" + str.substring(4);
        }
    }

    public static /* synthetic */ int OooO0o0(String str, String str2) {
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

    public String OooO0Oo() {
        return this.OooO00o;
    }

    public String toString() {
        return this.OooO00o;
    }
}
