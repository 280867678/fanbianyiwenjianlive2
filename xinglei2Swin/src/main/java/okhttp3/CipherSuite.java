package okhttp3;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import io.agora.rtc.Constants;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0006J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\t"}, d2 = {"Lokhttp3/CipherSuite;", "", "javaName", "", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "-deprecated_javaName", "toString", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class CipherSuite {
    public static final CipherSuite$Companion Companion = new CipherSuite$Companion(null);
    private static final Map<String, CipherSuite> INSTANCES = new LinkedHashMap();
    @NotNull
    private static final Comparator<String> ORDER_BY_NAME = new CipherSuite$Companion$ORDER_BY_NAME$1();
    @NotNull
    @JvmField
    public static final CipherSuite TLS_AES_128_CCM_8_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_AES_128_CCM_8_SHA256", 4869);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_AES_128_CCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_AES_128_CCM_SHA256", 4868);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_AES_128_GCM_SHA256", 4865);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_AES_256_GCM_SHA384", 4866);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_CHACHA20_POLY1305_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_CHACHA20_POLY1305_SHA256", 4867);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", TsExtractor.TS_STREAM_TYPE_E_AC3);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_DSS_WITH_DES_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DHE_RSA_WITH_DES_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_EXPORT_WITH_RC4_40_MD5 = CipherSuite$Companion.access$init(Companion, "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_DH_anon_WITH_AES_256_GCM_SHA384", ErrorCode.STARTDOWNLOAD_8);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_DES_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_DH_anon_WITH_DES_CBC_SHA", 26);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_DH_anon_WITH_RC4_128_MD5 = CipherSuite$Companion.access$init(Companion, "SSL_DH_anon_WITH_RC4_128_MD5", 24);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_NULL_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_RC4_128_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_NULL_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDHE_RSA_WITH_RC4_128_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_NULL_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_RC4_128_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_NULL_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_RSA_WITH_RC4_128_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_anon_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_anon_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_anon_WITH_NULL_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_anon_WITH_NULL_SHA", 49173);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_ECDH_anon_WITH_RC4_128_SHA = CipherSuite$Companion.access$init(Companion, "TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_EMPTY_RENEGOTIATION_INFO_SCSV = CipherSuite$Companion.access$init(Companion, "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_FALLBACK_SCSV = CipherSuite$Companion.access$init(Companion, "TLS_FALLBACK_SCSV", 22016);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5 = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_RC4_40_MD5 = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_RC4_40_SHA = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_WITH_3DES_EDE_CBC_MD5 = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_WITH_DES_CBC_MD5 = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_WITH_DES_CBC_MD5", 34);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_WITH_DES_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_WITH_DES_CBC_SHA", 30);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_WITH_RC4_128_MD5 = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_WITH_RC4_128_MD5", 36);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_KRB5_WITH_RC4_128_SHA = CipherSuite$Companion.access$init(Companion, "TLS_KRB5_WITH_RC4_128_SHA", 32);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_PSK_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_PSK_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_PSK_WITH_AES_128_CBC_SHA", ErrorCode.NEEDDOWNLOAD_1);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_PSK_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_PSK_WITH_AES_256_CBC_SHA", ErrorCode.NEEDDOWNLOAD_2);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_PSK_WITH_RC4_128_SHA = CipherSuite$Companion.access$init(Companion, "TLS_PSK_WITH_RC4_128_SHA", TsExtractor.TS_STREAM_TYPE_DTS);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_EXPORT_WITH_DES40_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_EXPORT_WITH_RC4_40_MD5 = CipherSuite$Companion.access$init(Companion, "SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_3DES_EDE_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_AES_128_CBC_SHA", 47);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_AES_128_GCM_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_AES_128_GCM_SHA256", Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_AES_256_CBC_SHA", 53);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_AES_256_GCM_SHA384 = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_CAMELLIA_128_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_CAMELLIA_256_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_DES_CBC_SHA = CipherSuite$Companion.access$init(Companion, "SSL_RSA_WITH_DES_CBC_SHA", 9);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_NULL_MD5 = CipherSuite$Companion.access$init(Companion, "SSL_RSA_WITH_NULL_MD5", 1);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_NULL_SHA = CipherSuite$Companion.access$init(Companion, "SSL_RSA_WITH_NULL_SHA", 2);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_NULL_SHA256 = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_NULL_SHA256", 59);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_RC4_128_MD5 = CipherSuite$Companion.access$init(Companion, "SSL_RSA_WITH_RC4_128_MD5", 4);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_RC4_128_SHA = CipherSuite$Companion.access$init(Companion, "SSL_RSA_WITH_RC4_128_SHA", 5);
    @NotNull
    @JvmField
    public static final CipherSuite TLS_RSA_WITH_SEED_CBC_SHA = CipherSuite$Companion.access$init(Companion, "TLS_RSA_WITH_SEED_CBC_SHA", 150);
    @NotNull
    private final String javaName;

    @JvmStatic
    @NotNull
    public static final synchronized CipherSuite forJavaName(@NotNull String str) {
        CipherSuite forJavaName;
        synchronized (CipherSuite.class) {
            forJavaName = Companion.forJavaName(str);
        }
        return forJavaName;
    }

    private CipherSuite(String str) {
        this.javaName = str;
    }

    @NotNull
    @JvmName(name = "javaName")
    public final String javaName() {
        return this.javaName;
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "javaName", imports = {}))
    @JvmName(name = "-deprecated_javaName")
    public final String -deprecated_javaName() {
        return this.javaName;
    }

    @NotNull
    public String toString() {
        return this.javaName;
    }
}
