package com.amazonaws.internal.keyvaluestore;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
import com.xiaomi.mipush.sdk.C16737c;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes2.dex */
public class AWSKeyValueStore {

    /* renamed from: f */
    static final String f6372f = ".encrypted";

    /* renamed from: g */
    static final String f6373g = ".iv";

    /* renamed from: h */
    static final String f6374h = ".keyvaluestoreversion";

    /* renamed from: i */
    static final String f6375i = ".encryptionkey";

    /* renamed from: o */
    private static final int f6377o = 23;

    /* renamed from: p */
    private static final int f6378p = 18;

    /* renamed from: q */
    private static final int f6379q = 10;

    /* renamed from: r */
    private static final String f6380r = "AES/GCM/NoPadding";

    /* renamed from: s */
    private static final int f6381s = 12;

    /* renamed from: t */
    private static final int f6382t = 128;

    /* renamed from: u */
    private static final String f6383u = "UTF-8";

    /* renamed from: v */
    private static final int f6384v = 1;

    /* renamed from: b */
    Context f6385b;

    /* renamed from: c */
    SharedPreferences f6386c;

    /* renamed from: d */
    SharedPreferences f6387d;

    /* renamed from: e */
    KeyProvider f6388e;

    /* renamed from: k */
    private Map<String, String> f6389k;

    /* renamed from: l */
    private boolean f6390l;

    /* renamed from: m */
    private final String f6391m;

    /* renamed from: n */
    private SecureRandom f6392n = new SecureRandom();

    /* renamed from: w */
    private int f6393w = Build.VERSION.SDK_INT;

    /* renamed from: j */
    private static final Log f6376j = LogFactory.m65837a(AWSKeyValueStore.class);

    /* renamed from: a */
    static Map<String, HashMap<String, String>> f6371a = new HashMap();

    /* renamed from: e */
    private static Map<String, String> m65866e(String str) {
        if (f6371a.containsKey(str)) {
            return f6371a.get(str);
        }
        HashMap<String, String> hashMap = new HashMap<>();
        f6371a.put(str, hashMap);
        return hashMap;
    }

    public AWSKeyValueStore(Context context, String str, boolean z) {
        this.f6389k = m65866e(str);
        this.f6391m = str;
        this.f6385b = context;
        m65876a(z);
    }

    /* renamed from: a */
    public synchronized void m65876a(boolean z) {
        try {
            boolean z2 = this.f6390l;
            this.f6390l = z;
            if (z && !z2) {
                this.f6386c = this.f6385b.getSharedPreferences(this.f6391m, 0);
                Context context = this.f6385b;
                this.f6387d = context.getSharedPreferences(this.f6391m + f6375i, 0);
                m65869d();
                Log log = f6376j;
                log.mo65847c("Detected Android API Level = " + this.f6393w);
                Log log2 = f6376j;
                log2.mo65847c("Creating the AWSKeyValueStore with key for sharedPreferencesForData = " + this.f6391m);
                m65867e();
            } else if (!z) {
                f6376j.mo65847c("Persistence is disabled. Data will be accessed from memory.");
            }
            if (!z && z2) {
                this.f6386c.edit().clear().apply();
            }
        } catch (Exception e) {
            Log log3 = f6376j;
            log3.mo65840e("Error in enabling persistence for " + this.f6391m, e);
        }
    }

    /* renamed from: a */
    public synchronized boolean m65879a(String str) {
        if (this.f6390l) {
            return this.f6386c.contains(m65863h(str));
        }
        return this.f6389k.containsKey(str);
    }

    /* renamed from: b */
    public synchronized String m65873b(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f6390l) {
            return this.f6389k.get(str);
        }
        String h = m65863h(str);
        Key g = m65864g(m65871c());
        if (g == null) {
            Log log = f6376j;
            log.mo65841e("Error in retrieving the decryption key used to decrypt the data from the persistent store. Returning null for the requested dataKey = " + str);
            return null;
        } else if (!this.f6386c.contains(h)) {
            return null;
        } else {
            try {
                SharedPreferences sharedPreferences = this.f6386c;
                if (Integer.parseInt(sharedPreferences.getString(h + f6374h, null)) != 1) {
                    Log log2 = f6376j;
                    log2.mo65841e("The version of the data read from SharedPreferences for " + str + " does not match the version of the store.");
                    return null;
                }
                String b = m65872b(g, m65865f(h), this.f6386c.getString(h, null));
                this.f6389k.put(str, b);
                return b;
            } catch (Exception e) {
                Log log3 = f6376j;
                log3.mo65840e("Error in retrieving value for dataKey = " + str, e);
                m65870c(str);
                return null;
            }
        }
    }

    /* renamed from: a */
    public synchronized void m65878a(String str, String str2) {
        byte[] b;
        if (str == null) {
            f6376j.mo65841e("dataKey is null.");
            return;
        }
        this.f6389k.put(str, str2);
        if (this.f6390l) {
            if (str2 == null) {
                f6376j.mo65850b("Value is null. Removing the data, IV and version from SharedPreferences");
                this.f6389k.remove(str);
                m65870c(str);
                return;
            }
            String h = m65863h(str);
            String c = m65871c();
            Key g = m65864g(c);
            if (g == null) {
                Log log = f6376j;
                log.mo65844d("No encryption key found for encryptionKeyAlias: " + c);
                g = m65868d(c);
                if (g == null) {
                    Log log2 = f6376j;
                    log2.mo65841e("Error in generating the encryption key for encryptionKeyAlias: " + c + " used to encrypt the data before storing. Skipping persisting the data in the persistent store.");
                    return;
                }
            }
            try {
                b = m65874b();
            } catch (Exception e) {
                Log log3 = f6376j;
                log3.mo65840e("Error in storing value for dataKey = " + str + ". This data has not been stored in the persistent store.", e);
            }
            if (b != null) {
                String a = m65877a(g, m65875a(b), str2);
                String encodeAsString = Base64.encodeAsString(b);
                if (encodeAsString != null) {
                    SharedPreferences.Editor putString = this.f6386c.edit().putString(h, a);
                    SharedPreferences.Editor putString2 = putString.putString(h + f6373g, encodeAsString);
                    putString2.putString(h + f6374h, String.valueOf(1)).apply();
                    return;
                }
                throw new Exception("Error in Base64 encoding the IV for dataKey = " + str);
            }
            throw new Exception("The generated IV for dataKey = " + str + " is null.");
        }
    }

    /* renamed from: c */
    public synchronized void m65870c(String str) {
        this.f6389k.remove(str);
        if (this.f6390l) {
            String h = m65863h(str);
            SharedPreferences.Editor remove = this.f6386c.edit().remove(h);
            SharedPreferences.Editor remove2 = remove.remove(h + f6373g);
            remove2.remove(h + f6374h).apply();
        }
    }

    /* renamed from: a */
    public synchronized void m65880a() {
        this.f6389k.clear();
        if (this.f6390l) {
            this.f6386c.edit().clear().apply();
        }
    }

    /* renamed from: a */
    private String m65877a(Key key, AlgorithmParameterSpec algorithmParameterSpec, String str) {
        try {
            Cipher cipher = Cipher.getInstance(f6380r);
            cipher.init(1, key, algorithmParameterSpec);
            return Base64.encodeAsString(cipher.doFinal(str.getBytes("UTF-8")));
        } catch (Exception e) {
            f6376j.mo65840e("Error in encrypting data. ", e);
            return null;
        }
    }

    /* renamed from: b */
    private String m65872b(Key key, AlgorithmParameterSpec algorithmParameterSpec, String str) {
        try {
            byte[] decode = Base64.decode(str);
            Cipher cipher = Cipher.getInstance(f6380r);
            cipher.init(2, key, algorithmParameterSpec);
            return new String(cipher.doFinal(decode), "UTF-8");
        } catch (Exception e) {
            f6376j.mo65840e("Error in decrypting data. ", e);
            return null;
        }
    }

    /* renamed from: f */
    private AlgorithmParameterSpec m65865f(String str) throws Exception {
        String str2 = str + f6373g;
        if (this.f6386c.contains(str2)) {
            String string = this.f6386c.getString(str2, null);
            if (string != null) {
                byte[] decode = Base64.decode(string);
                if (decode != null && decode.length != 0) {
                    return m65875a(decode);
                }
                throw new Exception("Cannot base64 decode the initialization vector for " + str + " read from SharedPreferences.");
            }
            throw new Exception("Cannot read the initialization vector for " + str + " from SharedPreferences.");
        }
        throw new Exception("Initialization vector for " + str + " is missing from the SharedPreferences.");
    }

    /* renamed from: b */
    private byte[] m65874b() {
        byte[] bArr = new byte[12];
        this.f6392n.nextBytes(bArr);
        return bArr;
    }

    /* renamed from: a */
    private AlgorithmParameterSpec m65875a(byte[] bArr) {
        return this.f6393w >= 23 ? new GCMParameterSpec(128, bArr) : new IvParameterSpec(bArr);
    }

    /* renamed from: g */
    private synchronized Key m65864g(String str) {
        try {
        } catch (KeyNotFoundException e) {
            f6376j.mo65841e(e);
            Log log = f6376j;
            log.mo65847c("Deleting the encryption key identified by the keyAlias: " + str);
            this.f6388e.mo65858c(str);
            return null;
        }
        return this.f6388e.mo65859b(str);
    }

    /* renamed from: d */
    synchronized Key m65868d(String str) {
        try {
        } catch (KeyNotGeneratedException e) {
            f6376j.mo65840e("Encryption Key cannot be generated successfully.", e);
            return null;
        }
        return this.f6388e.mo65860a(str);
    }

    /* renamed from: h */
    private String m65863h(String str) {
        if (str == null) {
            return null;
        }
        return str + f6372f;
    }

    /* renamed from: c */
    private String m65871c() {
        int i = this.f6393w;
        if (i >= 23) {
            return this.f6391m + ".aesKeyStoreAlias";
        } else if (i >= 18) {
            return this.f6391m + ".rsaKeyStoreAlias";
        } else if (i >= 10) {
            return "AesGcmNoPaddingEncryption10-encryption-key";
        } else {
            Log log = f6376j;
            log.mo65841e("API Level " + String.valueOf(Build.VERSION.SDK_INT) + " not supported by the SDK. Setting persistence to false.");
            this.f6390l = false;
            return null;
        }
    }

    /* renamed from: d */
    private void m65869d() {
        int i = this.f6393w;
        if (i >= 23) {
            this.f6388e = new KeyProvider23();
        } else if (i >= 18) {
            this.f6388e = new KeyProvider18(this.f6385b, this.f6387d);
        } else if (i >= 10) {
            this.f6388e = new KeyProvider10(this.f6387d);
        } else {
            Log log = f6376j;
            log.mo65841e("API Level " + String.valueOf(Build.VERSION.SDK_INT) + " not supported by the SDK. Setting persistence to false.");
            this.f6390l = false;
        }
    }

    /* renamed from: e */
    private void m65867e() {
        Map<String, ?> all = this.f6386c.getAll();
        for (String str : all.keySet()) {
            if (!str.endsWith(f6372f) && !str.endsWith(f6373g) && !str.endsWith(f6374h)) {
                if (all.get(str) instanceof Long) {
                    m65878a(str, String.valueOf(Long.valueOf(this.f6386c.getLong(str, 0L))));
                } else if (all.get(str) instanceof String) {
                    m65878a(str, this.f6386c.getString(str, null));
                } else if (all.get(str) instanceof Float) {
                    m65878a(str, String.valueOf(Float.valueOf(this.f6386c.getFloat(str, 0.0f))));
                } else if (all.get(str) instanceof Boolean) {
                    m65878a(str, String.valueOf(Boolean.valueOf(this.f6386c.getBoolean(str, false))));
                } else if (all.get(str) instanceof Integer) {
                    m65878a(str, String.valueOf(Integer.valueOf(this.f6386c.getInt(str, 0))));
                } else if (all.get(str) instanceof Set) {
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = ((Set) all.get(str)).iterator();
                    while (it2.hasNext()) {
                        sb.append((String) it2.next());
                        if (it2.hasNext()) {
                            sb.append(C16737c.f52602r);
                        }
                    }
                    m65878a(str, sb.toString());
                }
                this.f6386c.edit().remove(str).apply();
            }
        }
    }
}
