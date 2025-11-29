package com.amazonaws.mobileconnectors.cognitoidentityprovider.util;

import android.content.Context;
import android.os.Build;
import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
import com.amazonaws.util.StringUtils;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.mipush.sdk.C16737c;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class CognitoDeviceHelper {

    /* renamed from: a */
    public static final int f7277a = 10;

    /* renamed from: e */
    private static final String f7281e = "CognitoIdentityProviderDeviceCache";

    /* renamed from: f */
    private static final String f7282f = "DeviceKey";

    /* renamed from: g */
    private static final String f7283g = "DeviceGroupKey";

    /* renamed from: h */
    private static final String f7284h = "DeviceSecret";

    /* renamed from: d */
    private static final Log f7280d = LogFactory.m65837a(CognitoDeviceHelper.class);

    /* renamed from: i */
    private static final Object f7285i = new Object();

    /* renamed from: b */
    static deviceSRP f7278b = null;

    /* renamed from: c */
    static Map<String, AWSKeyValueStore> f7279c = new HashMap();

    /* renamed from: j */
    private static boolean f7286j = true;

    /* renamed from: a */
    public static void m65024a(boolean z) {
        synchronized (f7285i) {
            try {
                f7286j = z;
                for (String str : f7279c.keySet()) {
                    f7279c.get(str).m65876a(z);
                }
            } catch (Exception e) {
                f7280d.mo65840e("Error in setting the isPersistenceEnabled flag in the key-value store.", e);
            }
        }
    }

    /* renamed from: a */
    private static AWSKeyValueStore m65028a(Context context, String str, String str2) {
        synchronized (f7285i) {
            try {
                try {
                    String b = m65022b(str, str2);
                    if (f7279c.containsKey(b)) {
                        return f7279c.get(b);
                    }
                    AWSKeyValueStore aWSKeyValueStore = new AWSKeyValueStore(context, b, f7286j);
                    f7279c.put(b, aWSKeyValueStore);
                    return aWSKeyValueStore;
                } catch (Exception e) {
                    f7280d.mo65840e("Error in retrieving the persistent store.", e);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static String m65029a() {
        return Build.MODEL;
    }

    /* renamed from: a */
    public static String m65026a(String str, String str2, Context context) {
        try {
            AWSKeyValueStore a = m65028a(context, str, str2);
            if (a == null || !a.m65879a(f7282f)) {
                return null;
            }
            return a.m65873b(f7282f);
        } catch (Exception e) {
            f7280d.mo65840e("Error accessing SharedPreferences", e);
            return null;
        }
    }

    /* renamed from: b */
    public static String m65021b(String str, String str2, Context context) {
        try {
            AWSKeyValueStore a = m65028a(context, str, str2);
            if (a == null || !a.m65879a(f7284h)) {
                return null;
            }
            return a.m65873b(f7284h);
        } catch (Exception e) {
            f7280d.mo65840e("Error accessing SharedPreferences", e);
            return null;
        }
    }

    /* renamed from: c */
    public static String m65019c(String str, String str2, Context context) {
        try {
            AWSKeyValueStore a = m65028a(context, str, str2);
            if (a == null || !a.m65879a(f7283g)) {
                return null;
            }
            return a.m65873b(f7283g);
        } catch (Exception e) {
            f7280d.mo65840e("Error accessing SharedPreferences", e);
            return null;
        }
    }

    /* renamed from: a */
    public static void m65025a(String str, String str2, String str3, Context context) {
        try {
            m65028a(context, str, str2).m65878a(f7282f, str3);
        } catch (Exception e) {
            f7280d.mo65840e("Error accessing SharedPreferences", e);
        }
    }

    /* renamed from: b */
    public static void m65020b(String str, String str2, String str3, Context context) {
        try {
            m65028a(context, str, str2).m65878a(f7284h, str3);
        } catch (Exception e) {
            f7280d.mo65840e("Error accessing SharedPreferences", e);
        }
    }

    /* renamed from: c */
    public static void m65018c(String str, String str2, String str3, Context context) {
        try {
            m65028a(context, str, str2).m65878a(f7283g, str3);
        } catch (Exception e) {
            f7280d.mo65840e("Error accessing SharedPreferences", e);
        }
    }

    /* renamed from: d */
    public static void m65017d(String str, String str2, Context context) {
        try {
            m65028a(context, str, str2).m65880a();
        } catch (Exception e) {
            f7280d.mo65840e("Error accessing SharedPreferences", e);
        }
    }

    /* renamed from: a */
    public static Map<String, String> m65027a(String str, String str2) {
        HashMap hashMap = new HashMap();
        String b = m65023b();
        f7278b = new deviceSRP(str2, str, b);
        byte[] byteArray = f7278b.m65016a().toByteArray();
        byte[] byteArray2 = f7278b.m65007b().toByteArray();
        hashMap.put("salt", new String(Base64.encode(byteArray)));
        hashMap.put("verifier", new String(Base64.encode(byteArray2)));
        hashMap.put(C16041ao.f49884l, b);
        return hashMap;
    }

    /* renamed from: b */
    private static String m65022b(String str, String str2) {
        return "CognitoIdentityProviderDeviceCache." + str2 + "." + str;
    }

    /* loaded from: classes2.dex */
    public static class deviceSRP {

        /* renamed from: c */
        private static final String f7287c = "SHA-256";

        /* renamed from: d */
        private static final ThreadLocal<MessageDigest> f7288d = new ThreadLocal<MessageDigest>() { // from class: com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoDeviceHelper.deviceSRP.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public MessageDigest initialValue() {
                try {
                    return MessageDigest.getInstance("SHA-256");
                } catch (NoSuchAlgorithmException e) {
                    throw new ExceptionInInitializerError(e);
                }
            }
        };

        /* renamed from: e */
        private static final String f7289e = "FFFFFFFFFFFFFFFFC90FDAA22168C234C4C6628B80DC1CD129024E088A67CC74020BBEA63B139B22514A08798E3404DDEF9519B3CD3A431B302B0A6DF25F14374FE1356D6D51C245E485B576625E7EC6F44C42E9A637ED6B0BFF5CB6F406B7EDEE386BFB5A899FA5AE9F24117C4B1FE649286651ECE45B3DC2007CB8A163BF0598DA48361C55D39A69163FA8FD24CF5F83655D23DCA3AD961C62F356208552BB9ED529077096966D670C354E4ABC9804F1746C08CA18217C32905E462E36CE3BE39E772C180E86039B2783A2EC07A28FB5C55DF06F4C52C9DE2BCBF6955817183995497CEA956AE515D2261898FA051015728E5A8AAAC42DAD33170D04507A33A85521ABDF1CBA64ECFB850458DBEF0A8AEA71575D060C7DB3970F85A6E1E4C7ABF5AE8CDB0933D71E8C94E04A25619DCEE3D2261AD2EE6BF12FFA06D98A0864D87602733EC86A64521F2B18177B200CBBE117577A615D6C770988C0BAD946E208E24FA074E5AB3143DB5BFCE0FD108E4B82D120A93AD2CAFFFFFFFFFFFFFFFF";

        /* renamed from: f */
        private static final BigInteger f7290f = new BigInteger(f7289e, 16);

        /* renamed from: g */
        private static final BigInteger f7291g = BigInteger.valueOf(2);

        /* renamed from: h */
        private static final SecureRandom f7292h;

        /* renamed from: i */
        private static final int f7293i = 128;

        /* renamed from: a */
        private final BigInteger f7294a = new BigInteger(128, f7292h);

        /* renamed from: b */
        private final BigInteger f7295b;

        static {
            try {
                f7292h = SecureRandom.getInstance("SHA1PRNG");
            } catch (NoSuchAlgorithmException e) {
                throw new ExceptionInInitializerError(e);
            }
        }

        /* renamed from: a */
        public BigInteger m65016a() {
            return this.f7294a;
        }

        /* renamed from: b */
        public BigInteger m65007b() {
            return this.f7295b;
        }

        public deviceSRP(String str, String str2, String str3) {
            byte[] a = m65014a(str, str2, str3);
            this.f7295b = m65012a(this.f7294a, a);
        }

        /* renamed from: a */
        private static BigInteger m65012a(BigInteger bigInteger, byte[] bArr) {
            m65006c();
            m65013a(bigInteger);
            m65010a(bArr);
            return f7291g.modPow(new BigInteger(1, m65005d()), f7290f);
        }

        /* renamed from: a */
        private byte[] m65014a(String str, String str2, String str3) {
            m65006c();
            m65009a(str, str2, C16737c.f52579I, str3);
            return m65005d();
        }

        /* renamed from: c */
        public static void m65006c() {
            f7288d.get().reset();
        }

        /* renamed from: d */
        public static byte[] m65005d() {
            return f7288d.get().digest();
        }

        /* renamed from: a */
        public static void m65009a(String... strArr) {
            MessageDigest messageDigest = f7288d.get();
            for (String str : strArr) {
                if (str != null) {
                    messageDigest.update(str.getBytes(StringUtils.f9201a));
                }
            }
        }

        /* renamed from: a */
        public static void m65015a(String str) {
            MessageDigest messageDigest = f7288d.get();
            if (str != null) {
                messageDigest.update(str.getBytes(StringUtils.f9201a));
            }
        }

        /* renamed from: a */
        public static void m65008a(BigInteger... bigIntegerArr) {
            MessageDigest messageDigest = f7288d.get();
            for (BigInteger bigInteger : bigIntegerArr) {
                if (bigInteger != null) {
                    messageDigest.update(bigInteger.toByteArray());
                }
            }
        }

        /* renamed from: a */
        public static void m65013a(BigInteger bigInteger) {
            MessageDigest messageDigest = f7288d.get();
            if (bigInteger != null) {
                messageDigest.update(bigInteger.toByteArray());
            }
        }

        /* renamed from: a */
        public static void m65011a(ByteBuffer byteBuffer) {
            MessageDigest messageDigest = f7288d.get();
            if (byteBuffer != null) {
                messageDigest.update(byteBuffer.array());
            }
        }

        /* renamed from: a */
        public static void m65010a(byte[] bArr) {
            MessageDigest messageDigest = f7288d.get();
            if (bArr != null) {
                messageDigest.update(bArr);
            }
        }
    }

    /* renamed from: b */
    public static String m65023b() {
        return String.valueOf(UUID.randomUUID());
    }
}
