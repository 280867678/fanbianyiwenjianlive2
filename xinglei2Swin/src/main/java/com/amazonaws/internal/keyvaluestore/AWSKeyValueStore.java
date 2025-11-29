package com.amazonaws.internal.keyvaluestore;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Build.VERSION;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.Base64;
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

public class AWSKeyValueStore {
    private static final int ANDROID_API_LEVEL_10 = 10;
    private static final int ANDROID_API_LEVEL_18 = 18;
    private static final int ANDROID_API_LEVEL_23 = 23;
    private static final int AWS_KEY_VALUE_STORE_VERSION = 1;
    private static final String CHARSET_NAME = "UTF-8";
    private static final String CIPHER_AES_GCM_NOPADDING = "AES/GCM/NoPadding";
    private static final int CIPHER_AES_GCM_NOPADDING_IV_LENGTH_IN_BYTES = 12;
    private static final int CIPHER_AES_GCM_NOPADDING_TAG_LENGTH_LENGTH_IN_BITS = 128;
    static final String SHARED_PREFERENCES_DATA_IDENTIFIER_SUFFIX = ".encrypted";
    static final String SHARED_PREFERENCES_ENCRYPTION_KEY_NAMESPACE_SUFFIX = ".encryptionkey";
    static final String SHARED_PREFERENCES_IV_SUFFIX = ".iv";
    static final String SHARED_PREFERENCES_STORE_VERSION_SUFFIX = ".keyvaluestoreversion";
    static Map<String, HashMap<String, String>> cacheFactory = new HashMap();
    private static final Log logger = LogFactory.getLog(AWSKeyValueStore.class);
    private int apiLevel;
    private Map<String, String> cache;
    Context context;
    private boolean isPersistenceEnabled;
    KeyProvider keyProvider;
    private SecureRandom secureRandom = new SecureRandom();
    SharedPreferences sharedPreferencesForData;
    SharedPreferences sharedPreferencesForEncryptionMaterials;
    private final String sharedPreferencesName;

    private static Map<String, String> getCacheForKey(String str) {
        if (cacheFactory.containsKey(str)) {
            return (Map) cacheFactory.get(str);
        }
        Map hashMap = new HashMap();
        cacheFactory.put(str, hashMap);
        return hashMap;
    }

    public AWSKeyValueStore(Context context, String str, boolean z) {
        this.cache = getCacheForKey(str);
        this.sharedPreferencesName = str;
        this.apiLevel = VERSION.SDK_INT;
        this.context = context;
        setPersistenceEnabled(z);
    }

    public synchronized void setPersistenceEnabled(boolean z) {
        try {
            boolean z2 = this.isPersistenceEnabled;
            this.isPersistenceEnabled = z;
            if (z && !z2) {
                this.sharedPreferencesForData = this.context.getSharedPreferences(this.sharedPreferencesName, 0);
                Context context = this.context;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.sharedPreferencesName);
                stringBuilder.append(SHARED_PREFERENCES_ENCRYPTION_KEY_NAMESPACE_SUFFIX);
                this.sharedPreferencesForEncryptionMaterials = context.getSharedPreferences(stringBuilder.toString(), 0);
                initKeyProviderBasedOnAPILevel();
                Log log = logger;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Detected Android API Level = ");
                stringBuilder.append(this.apiLevel);
                log.info(stringBuilder.toString());
                log = logger;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Creating the AWSKeyValueStore with key for sharedPreferencesForData = ");
                stringBuilder.append(this.sharedPreferencesName);
                log.info(stringBuilder.toString());
                onMigrateFromNoEncryption();
            } else if (!z) {
                logger.info("Persistence is disabled. Data will be accessed from memory.");
            }
            if (!z && z2) {
                this.sharedPreferencesForData.edit().clear().apply();
            }
        } catch (boolean z3) {
            Log log2 = logger;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Error in enabling persistence for ");
            stringBuilder2.append(this.sharedPreferencesName);
            log2.error(stringBuilder2.toString(), z3);
        }
        return;
    }

    public synchronized boolean contains(String str) {
        if (this.isPersistenceEnabled) {
            return this.sharedPreferencesForData.contains(getDataKeyUsedInPersistentStore(str));
        }
        return this.cache.containsKey(str);
    }

    public synchronized String get(String str) {
        if (str == null) {
            return null;
        }
        if (this.isPersistenceEnabled) {
            String dataKeyUsedInPersistentStore = getDataKeyUsedInPersistentStore(str);
            Key retrieveEncryptionKey = retrieveEncryptionKey(getEncryptionKeyAlias());
            Log log;
            StringBuilder stringBuilder;
            if (retrieveEncryptionKey == null) {
                log = logger;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Error in retrieving the decryption key used to decrypt the data from the persistent store. Returning null for the requested dataKey = ");
                stringBuilder.append(str);
                log.error(stringBuilder.toString());
                return null;
            } else if (!this.sharedPreferencesForData.contains(dataKeyUsedInPersistentStore)) {
                return null;
            } else {
                try {
                    SharedPreferences sharedPreferences = this.sharedPreferencesForData;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(dataKeyUsedInPersistentStore);
                    stringBuilder2.append(SHARED_PREFERENCES_STORE_VERSION_SUFFIX);
                    if (Integer.parseInt(sharedPreferences.getString(stringBuilder2.toString(), null)) != 1) {
                        log = logger;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The version of the data read from SharedPreferences for ");
                        stringBuilder.append(str);
                        stringBuilder.append(" does not match the version of the store.");
                        log.error(stringBuilder.toString());
                        return null;
                    }
                    dataKeyUsedInPersistentStore = decrypt(retrieveEncryptionKey, getInitializationVector(dataKeyUsedInPersistentStore), this.sharedPreferencesForData.getString(dataKeyUsedInPersistentStore, null));
                    this.cache.put(str, dataKeyUsedInPersistentStore);
                    return dataKeyUsedInPersistentStore;
                } catch (Throwable e) {
                    Log log2 = logger;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Error in retrieving value for dataKey = ");
                    stringBuilder3.append(str);
                    log2.error(stringBuilder3.toString(), e);
                    remove(str);
                    return null;
                }
            }
        }
        return (String) this.cache.get(str);
    }

    public synchronized void put(String str, String str2) {
        StringBuilder stringBuilder;
        if (str == null) {
            logger.error("dataKey is null.");
            return;
        }
        this.cache.put(str, str2);
        if (!this.isPersistenceEnabled) {
            return;
        }
        if (str2 == null) {
            logger.debug("Value is null. Removing the data, IV and version from SharedPreferences");
            this.cache.remove(str);
            remove(str);
            return;
        }
        String dataKeyUsedInPersistentStore = getDataKeyUsedInPersistentStore(str);
        String encryptionKeyAlias = getEncryptionKeyAlias();
        Key retrieveEncryptionKey = retrieveEncryptionKey(encryptionKeyAlias);
        if (retrieveEncryptionKey == null) {
            Log log = logger;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("No encryption key found for encryptionKeyAlias: ");
            stringBuilder2.append(encryptionKeyAlias);
            log.warn(stringBuilder2.toString());
            retrieveEncryptionKey = generateEncryptionKey(encryptionKeyAlias);
            if (retrieveEncryptionKey == null) {
                str = logger;
                str2 = new StringBuilder();
                str2.append("Error in generating the encryption key for encryptionKeyAlias: ");
                str2.append(encryptionKeyAlias);
                str2.append(" used to encrypt the data before storing. Skipping persisting the data in the persistent store.");
                str.error(str2.toString());
                return;
            }
        }
        try {
            byte[] generateInitializationVector = generateInitializationVector();
            StringBuilder stringBuilder3;
            if (generateInitializationVector != null) {
                str2 = encrypt(retrieveEncryptionKey, getAlgorithmParameterSpecForIV(generateInitializationVector), str2);
                encryptionKeyAlias = Base64.encodeAsString(generateInitializationVector);
                if (encryptionKeyAlias != null) {
                    str2 = this.sharedPreferencesForData.edit().putString(dataKeyUsedInPersistentStore, str2);
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(dataKeyUsedInPersistentStore);
                    stringBuilder4.append(SHARED_PREFERENCES_IV_SUFFIX);
                    str2 = str2.putString(stringBuilder4.toString(), encryptionKeyAlias);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(dataKeyUsedInPersistentStore);
                    stringBuilder.append(SHARED_PREFERENCES_STORE_VERSION_SUFFIX);
                    str2.putString(stringBuilder.toString(), String.valueOf(1)).apply();
                } else {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Error in Base64 encoding the IV for dataKey = ");
                    stringBuilder3.append(str);
                    throw new Exception(stringBuilder3.toString());
                }
            }
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("The generated IV for dataKey = ");
            stringBuilder3.append(str);
            stringBuilder3.append(" is null.");
            throw new Exception(stringBuilder3.toString());
        } catch (String str22) {
            Log log2 = logger;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error in storing value for dataKey = ");
            stringBuilder.append(str);
            stringBuilder.append(". This data has not been stored in the persistent store.");
            log2.error(stringBuilder.toString(), str22);
        }
        return;
    }

    public synchronized void remove(String str) {
        this.cache.remove(str);
        if (this.isPersistenceEnabled) {
            str = getDataKeyUsedInPersistentStore(str);
            Editor remove = this.sharedPreferencesForData.edit().remove(str);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(SHARED_PREFERENCES_IV_SUFFIX);
            remove = remove.remove(stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(SHARED_PREFERENCES_STORE_VERSION_SUFFIX);
            remove.remove(stringBuilder.toString()).apply();
        }
    }

    public synchronized void clear() {
        this.cache.clear();
        if (this.isPersistenceEnabled) {
            this.sharedPreferencesForData.edit().clear().apply();
        }
    }

    private String encrypt(Key key, AlgorithmParameterSpec algorithmParameterSpec, String str) {
        try {
            Cipher instance = Cipher.getInstance(CIPHER_AES_GCM_NOPADDING);
            instance.init(1, key, algorithmParameterSpec);
            return Base64.encodeAsString(instance.doFinal(str.getBytes("UTF-8")));
        } catch (Key key2) {
            logger.error("Error in encrypting data. ", key2);
            return null;
        }
    }

    private String decrypt(Key key, AlgorithmParameterSpec algorithmParameterSpec, String str) {
        try {
            str = Base64.decode(str);
            Cipher instance = Cipher.getInstance(CIPHER_AES_GCM_NOPADDING);
            instance.init(2, key, algorithmParameterSpec);
            return new String(instance.doFinal(str), "UTF-8");
        } catch (Key key2) {
            logger.error("Error in decrypting data. ", key2);
            return null;
        }
    }

    private AlgorithmParameterSpec getInitializationVector(String str) throws Exception {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(SHARED_PREFERENCES_IV_SUFFIX);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3;
        if (this.sharedPreferencesForData.contains(stringBuilder2)) {
            stringBuilder2 = this.sharedPreferencesForData.getString(stringBuilder2, null);
            if (stringBuilder2 != null) {
                byte[] decode = Base64.decode(stringBuilder2);
                if (decode != null && decode.length != 0) {
                    return getAlgorithmParameterSpecForIV(decode);
                }
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Cannot base64 decode the initialization vector for ");
                stringBuilder3.append(str);
                stringBuilder3.append(" read from SharedPreferences.");
                throw new Exception(stringBuilder3.toString());
            }
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Cannot read the initialization vector for ");
            stringBuilder3.append(str);
            stringBuilder3.append(" from SharedPreferences.");
            throw new Exception(stringBuilder3.toString());
        }
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Initialization vector for ");
        stringBuilder3.append(str);
        stringBuilder3.append(" is missing from the SharedPreferences.");
        throw new Exception(stringBuilder3.toString());
    }

    private byte[] generateInitializationVector() {
        byte[] bArr = new byte[12];
        this.secureRandom.nextBytes(bArr);
        return bArr;
    }

    private AlgorithmParameterSpec getAlgorithmParameterSpecForIV(byte[] bArr) {
        return this.apiLevel >= 23 ? new GCMParameterSpec(128, bArr) : new IvParameterSpec(bArr);
    }

    private synchronized Key retrieveEncryptionKey(String str) {
        try {
            str = this.keyProvider.retrieveKey(str);
        } catch (KeyNotFoundException e) {
            logger.error(e);
            Log log = logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Deleting the encryption key identified by the keyAlias: ");
            stringBuilder.append(str);
            log.info(stringBuilder.toString());
            this.keyProvider.deleteKey(str);
            return null;
        }
        return str;
    }

    synchronized Key generateEncryptionKey(String str) {
        try {
        } catch (String str2) {
            logger.error("Encryption Key cannot be generated successfully.", str2);
            return null;
        }
        return this.keyProvider.generateKey(str2);
    }

    private String getDataKeyUsedInPersistentStore(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(SHARED_PREFERENCES_DATA_IDENTIFIER_SUFFIX);
        return stringBuilder.toString();
    }

    private String getEncryptionKeyAlias() {
        int i = this.apiLevel;
        StringBuilder stringBuilder;
        if (i >= 23) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.sharedPreferencesName);
            stringBuilder.append(".aesKeyStoreAlias");
            return stringBuilder.toString();
        } else if (i >= 18) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.sharedPreferencesName);
            stringBuilder.append(".rsaKeyStoreAlias");
            return stringBuilder.toString();
        } else if (i >= 10) {
            return "AesGcmNoPaddingEncryption10-encryption-key";
        } else {
            Log log = logger;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("API Level ");
            stringBuilder2.append(String.valueOf(VERSION.SDK_INT));
            stringBuilder2.append(" not supported by the SDK. Setting persistence to false.");
            log.error(stringBuilder2.toString());
            this.isPersistenceEnabled = false;
            return null;
        }
    }

    private void initKeyProviderBasedOnAPILevel() {
        int i = this.apiLevel;
        if (i >= 23) {
            this.keyProvider = new KeyProvider23();
        } else if (i >= 18) {
            this.keyProvider = new KeyProvider18(this.context, this.sharedPreferencesForEncryptionMaterials);
        } else if (i >= 10) {
            this.keyProvider = new KeyProvider10(this.sharedPreferencesForEncryptionMaterials);
        } else {
            Log log = logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("API Level ");
            stringBuilder.append(String.valueOf(VERSION.SDK_INT));
            stringBuilder.append(" not supported by the SDK. Setting persistence to false.");
            log.error(stringBuilder.toString());
            this.isPersistenceEnabled = false;
        }
    }

    private void onMigrateFromNoEncryption() {
        Map all = this.sharedPreferencesForData.getAll();
        for (String str : all.keySet()) {
            if (!(str.endsWith(SHARED_PREFERENCES_DATA_IDENTIFIER_SUFFIX) || str.endsWith(SHARED_PREFERENCES_IV_SUFFIX) || str.endsWith(SHARED_PREFERENCES_STORE_VERSION_SUFFIX))) {
                if (all.get(str) instanceof Long) {
                    put(str, String.valueOf(Long.valueOf(this.sharedPreferencesForData.getLong(str, 0))));
                } else if (all.get(str) instanceof String) {
                    put(str, this.sharedPreferencesForData.getString(str, null));
                } else if (all.get(str) instanceof Float) {
                    put(str, String.valueOf(Float.valueOf(this.sharedPreferencesForData.getFloat(str, 0.0f))));
                } else if (all.get(str) instanceof Boolean) {
                    put(str, String.valueOf(Boolean.valueOf(this.sharedPreferencesForData.getBoolean(str, false))));
                } else if (all.get(str) instanceof Integer) {
                    put(str, String.valueOf(Integer.valueOf(this.sharedPreferencesForData.getInt(str, 0))));
                } else if (all.get(str) instanceof Set) {
                    Set set = (Set) all.get(str);
                    StringBuilder stringBuilder = new StringBuilder();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        stringBuilder.append((String) it.next());
                        if (it.hasNext()) {
                            stringBuilder.append(",");
                        }
                    }
                    put(str, stringBuilder.toString());
                }
                this.sharedPreferencesForData.edit().remove(str).apply();
            }
        }
    }
}
