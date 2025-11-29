package com.microsoft.appcenter.utils.crypto;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.util.Base64;
import com.microsoft.appcenter.Constants;
import com.microsoft.appcenter.utils.AppCenterLog;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;

public class CryptoUtils {
    @VisibleForTesting
    static final ICryptoFactory DEFAULT_CRYPTO_FACTORY = new ICryptoFactory() {
        /* class com.microsoft.appcenter.utils.crypto.CryptoUtils.AnonymousClass1 */

        @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICryptoFactory
        public IKeyGenerator getKeyGenerator(String str, String str2) throws Exception {
            final KeyGenerator instance = KeyGenerator.getInstance(str, str2);
            return new IKeyGenerator() {
                /* class com.microsoft.appcenter.utils.crypto.CryptoUtils.AnonymousClass1.AnonymousClass1 */

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.IKeyGenerator
                public void init(AlgorithmParameterSpec algorithmParameterSpec) throws Exception {
                    instance.init(algorithmParameterSpec);
                }

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.IKeyGenerator
                public void generateKey() {
                    instance.generateKey();
                }
            };
        }

        @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICryptoFactory
        public ICipher getCipher(String str, String str2) throws Exception {
            final Cipher instance = Cipher.getInstance(str, str2);
            return new ICipher() {
                /* class com.microsoft.appcenter.utils.crypto.CryptoUtils.AnonymousClass1.AnonymousClass2 */

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICipher
                public void init(int i, Key key) throws Exception {
                    instance.init(i, key);
                }

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICipher
                public void init(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec) throws Exception {
                    instance.init(i, key, algorithmParameterSpec);
                }

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICipher
                public byte[] doFinal(byte[] bArr) throws Exception {
                    return instance.doFinal(bArr);
                }

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICipher
                public byte[] doFinal(byte[] bArr, int i, int i2) throws Exception {
                    return instance.doFinal(bArr, i, i2);
                }

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICipher
                public byte[] getIV() {
                    return instance.getIV();
                }

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICipher
                public int getBlockSize() {
                    return instance.getBlockSize();
                }

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICipher
                public String getAlgorithm() {
                    return instance.getAlgorithm();
                }

                @Override // com.microsoft.appcenter.utils.crypto.CryptoUtils.ICipher
                public String getProvider() {
                    return instance.getProvider().getName();
                }
            };
        }
    };
    @SuppressLint({"StaticFieldLeak"})
    private static CryptoUtils sInstance;
    private final int mApiLevel;
    private final Context mContext;
    private final ICryptoFactory mCryptoFactory;
    @VisibleForTesting
    final Map<String, CryptoHandlerEntry> mCryptoHandlers;
    private final KeyStore mKeyStore;

    interface ICipher {
        byte[] doFinal(byte[] bArr) throws Exception;

        byte[] doFinal(byte[] bArr, int i, int i2) throws Exception;

        @VisibleForTesting
        String getAlgorithm();

        int getBlockSize();

        byte[] getIV();

        @VisibleForTesting
        String getProvider();

        void init(int i, Key key) throws Exception;

        void init(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec) throws Exception;
    }

    /* access modifiers changed from: package-private */
    public interface ICryptoFactory {
        ICipher getCipher(String str, String str2) throws Exception;

        IKeyGenerator getKeyGenerator(String str, String str2) throws Exception;
    }

    interface IKeyGenerator {
        void generateKey();

        void init(AlgorithmParameterSpec algorithmParameterSpec) throws Exception;
    }

    private CryptoUtils(@NonNull Context context) {
        this(context, DEFAULT_CRYPTO_FACTORY, Build.VERSION.SDK_INT);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044 A[SYNTHETIC, Splitter:B:21:0x0044] */
    @VisibleForTesting
    @TargetApi(23)
    CryptoUtils(@NonNull Context context, @NonNull ICryptoFactory iCryptoFactory, int i) {
        this.mCryptoHandlers = new LinkedHashMap();
        this.mContext = context.getApplicationContext();
        this.mCryptoFactory = iCryptoFactory;
        this.mApiLevel = i;
        KeyStore keyStore = null;
        if (i >= 19) {
            try {
                KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
                try {
                    instance.load(null);
                    keyStore = instance;
                } catch (Exception unused) {
                    keyStore = instance;
                    AppCenterLog.error("AppCenter", "Cannot use secure keystore on this device.");
                    this.mKeyStore = keyStore;
                    try {
                        registerHandler(new CryptoAesHandler());
                    } catch (Exception unused2) {
                        AppCenterLog.error("AppCenter", "Cannot use modern encryption on this device.");
                    }
                    if (keyStore != null) {
                    }
                    CryptoNoOpHandler cryptoNoOpHandler = new CryptoNoOpHandler();
                    this.mCryptoHandlers.put(cryptoNoOpHandler.getAlgorithm(), new CryptoHandlerEntry(0, 0, cryptoNoOpHandler));
                }
            } catch (Exception unused3) {
                AppCenterLog.error("AppCenter", "Cannot use secure keystore on this device.");
                this.mKeyStore = keyStore;
                registerHandler(new CryptoAesHandler());
                if (keyStore != null) {
                }
                CryptoNoOpHandler cryptoNoOpHandler2 = new CryptoNoOpHandler();
                this.mCryptoHandlers.put(cryptoNoOpHandler2.getAlgorithm(), new CryptoHandlerEntry(0, 0, cryptoNoOpHandler2));
            }
        }
        this.mKeyStore = keyStore;
        if (keyStore != null && i >= 23) {
            registerHandler(new CryptoAesHandler());
        }
        if (keyStore != null) {
            try {
                registerHandler(new CryptoRsaHandler());
            } catch (Exception unused4) {
                AppCenterLog.error("AppCenter", "Cannot use old encryption on this device.");
            }
        }
        CryptoNoOpHandler cryptoNoOpHandler22 = new CryptoNoOpHandler();
        this.mCryptoHandlers.put(cryptoNoOpHandler22.getAlgorithm(), new CryptoHandlerEntry(0, 0, cryptoNoOpHandler22));
    }

    public static CryptoUtils getInstance(@NonNull Context context) {
        if (sInstance == null) {
            sInstance = new CryptoUtils(context);
        }
        return sInstance;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public ICryptoFactory getCryptoFactory() {
        return this.mCryptoFactory;
    }

    private void registerHandler(@NonNull CryptoHandler cryptoHandler) throws Exception {
        int i;
        int i2 = 0;
        String alias = getAlias(cryptoHandler, 0, false);
        String alias2 = getAlias(cryptoHandler, 1, false);
        String alias3 = getAlias(cryptoHandler, 0, true);
        String alias4 = getAlias(cryptoHandler, 1, true);
        Date creationDate = this.mKeyStore.getCreationDate(alias);
        Date creationDate2 = this.mKeyStore.getCreationDate(alias2);
        Date creationDate3 = this.mKeyStore.getCreationDate(alias3);
        Date creationDate4 = this.mKeyStore.getCreationDate(alias4);
        if (creationDate2 == null || !creationDate2.after(creationDate)) {
            i = 0;
        } else {
            alias = alias2;
            i = 1;
        }
        if (creationDate4 != null && creationDate4.after(creationDate3)) {
            i2 = 1;
        }
        if (this.mCryptoHandlers.isEmpty() && !this.mKeyStore.containsAlias(alias)) {
            AppCenterLog.debug("AppCenter", "Creating alias: " + alias);
            cryptoHandler.generateKey(this.mCryptoFactory, alias, this.mContext);
        }
        AppCenterLog.debug("AppCenter", "Using " + alias);
        this.mCryptoHandlers.put(cryptoHandler.getAlgorithm(), new CryptoHandlerEntry(i, i2, cryptoHandler));
    }

    @NonNull
    private String getAlias(@NonNull CryptoHandler cryptoHandler, int i, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "mobile.center" : "appcenter");
        sb.append(".");
        sb.append(i);
        sb.append(".");
        sb.append(cryptoHandler.getAlgorithm());
        return sb.toString();
    }

    @Nullable
    private KeyStore.Entry getKeyStoreEntry(@NonNull CryptoHandlerEntry cryptoHandlerEntry, boolean z) throws Exception {
        if (this.mKeyStore == null) {
            return null;
        }
        return this.mKeyStore.getEntry(getAlias(cryptoHandlerEntry.mCryptoHandler, cryptoHandlerEntry.mAliasIndex, z), null);
    }

    @Nullable
    public String encrypt(@Nullable String str) {
        if (str == null) {
            return null;
        }
        try {
            CryptoHandlerEntry next = this.mCryptoHandlers.values().iterator().next();
            CryptoHandler cryptoHandler = next.mCryptoHandler;
            try {
                String encodeToString = Base64.encodeToString(cryptoHandler.encrypt(this.mCryptoFactory, this.mApiLevel, getKeyStoreEntry(next, false), str.getBytes("UTF-8")), 0);
                return cryptoHandler.getAlgorithm() + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + encodeToString;
            } catch (InvalidKeyException unused) {
                AppCenterLog.debug("AppCenter", "Alias expired: " + next.mAliasIndex);
                next.mAliasIndex = next.mAliasIndex ^ 1;
                String alias = getAlias(cryptoHandler, next.mAliasIndex, false);
                if (this.mKeyStore.containsAlias(alias)) {
                    AppCenterLog.debug("AppCenter", "Deleting alias: " + alias);
                    this.mKeyStore.deleteEntry(alias);
                }
                AppCenterLog.debug("AppCenter", "Creating alias: " + alias);
                cryptoHandler.generateKey(this.mCryptoFactory, alias, this.mContext);
                return encrypt(str);
            }
        } catch (Exception unused2) {
            AppCenterLog.error("AppCenter", "Failed to encrypt data.");
            return str;
        }
    }

    @NonNull
    public DecryptedData decrypt(@Nullable String str, boolean z) {
        CryptoHandler cryptoHandler;
        if (str == null) {
            return new DecryptedData(null, null);
        }
        String[] split = str.split(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR);
        CryptoHandlerEntry cryptoHandlerEntry = split.length == 2 ? this.mCryptoHandlers.get(split[0]) : null;
        if (cryptoHandlerEntry == null) {
            cryptoHandler = null;
        } else {
            cryptoHandler = cryptoHandlerEntry.mCryptoHandler;
        }
        if (cryptoHandler != null) {
            try {
                String str2 = new String(cryptoHandler.decrypt(this.mCryptoFactory, this.mApiLevel, getKeyStoreEntry(cryptoHandlerEntry, z), Base64.decode(split[1], 0)), "UTF-8");
                return new DecryptedData(str2, cryptoHandler != this.mCryptoHandlers.values().iterator().next().mCryptoHandler ? encrypt(str2) : null);
            } catch (Exception unused) {
                AppCenterLog.error("AppCenter", "Failed to decrypt data.");
                return new DecryptedData(str, null);
            }
        } else {
            throw new IllegalStateException("Could not find crypto handler that was used for the specified data.");
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public static class CryptoHandlerEntry {
        int mAliasIndex;
        final int mAliasIndexMC;
        final CryptoHandler mCryptoHandler;

        CryptoHandlerEntry(int i, int i2, CryptoHandler cryptoHandler) {
            this.mAliasIndex = i;
            this.mAliasIndexMC = i2;
            this.mCryptoHandler = cryptoHandler;
        }
    }

    public static class DecryptedData {
        final String mDecryptedData;
        final String mNewEncryptedData;

        @VisibleForTesting
        public DecryptedData(String str, String str2) {
            this.mDecryptedData = str;
            this.mNewEncryptedData = str2;
        }

        public String getDecryptedData() {
            return this.mDecryptedData;
        }

        public String getNewEncryptedData() {
            return this.mNewEncryptedData;
        }
    }
}
