package org.bouncycastle.jcajce.provider.keystore.bcfks;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore.CallbackHandlerProtection;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.interfaces.DSAKey;
import java.security.interfaces.RSAKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.PasswordCallback;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.bc.EncryptedObjectStoreData;
import org.bouncycastle.asn1.bc.EncryptedPrivateKeyData;
import org.bouncycastle.asn1.bc.EncryptedSecretKeyData;
import org.bouncycastle.asn1.bc.ObjectData;
import org.bouncycastle.asn1.bc.ObjectDataSequence;
import org.bouncycastle.asn1.bc.ObjectStore;
import org.bouncycastle.asn1.bc.ObjectStoreData;
import org.bouncycastle.asn1.bc.ObjectStoreIntegrityCheck;
import org.bouncycastle.asn1.bc.PbkdMacIntegrityCheck;
import org.bouncycastle.asn1.bc.SecretKeyData;
import org.bouncycastle.asn1.bc.SignatureCheck;
import org.bouncycastle.asn1.cms.CCMParameters;
import org.bouncycastle.asn1.kisa.KISAObjectIdentifiers;
import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.asn1.misc.ScryptParams;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.nsri.NSRIObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.EncryptionScheme;
import org.bouncycastle.asn1.pkcs.KeyDerivationFunc;
import org.bouncycastle.asn1.pkcs.PBES2Parameters;
import org.bouncycastle.asn1.pkcs.PBKDF2Params;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.digests.SHA3Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.generators.PKCS5S2ParametersGenerator;
import org.bouncycastle.crypto.generators.SCrypt;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.util.PBKDF2Config;
import org.bouncycastle.crypto.util.PBKDFConfig;
import org.bouncycastle.crypto.util.ScryptConfig;
import org.bouncycastle.jcajce.BCFKSLoadStoreParameter;
import org.bouncycastle.jcajce.BCFKSLoadStoreParameter.CertChainValidator;
import org.bouncycastle.jcajce.BCFKSLoadStoreParameter.EncryptionAlgorithm;
import org.bouncycastle.jcajce.BCFKSLoadStoreParameter.MacAlgorithm;
import org.bouncycastle.jcajce.BCFKSLoadStoreParameter.SignatureAlgorithm;
import org.bouncycastle.jcajce.BCFKSStoreParameter;
import org.bouncycastle.jcajce.BCLoadStoreParameter;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.ECKey;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

class BcFKSKeyStoreSpi extends KeyStoreSpi {
    private static final BigInteger CERTIFICATE = BigInteger.valueOf(0);
    private static final BigInteger PRIVATE_KEY = BigInteger.valueOf(1);
    private static final BigInteger PROTECTED_PRIVATE_KEY = BigInteger.valueOf(3);
    private static final BigInteger PROTECTED_SECRET_KEY = BigInteger.valueOf(4);
    private static final BigInteger SECRET_KEY = BigInteger.valueOf(2);
    private static final Map<String, ASN1ObjectIdentifier> oidMap = new HashMap();
    private static final Map<ASN1ObjectIdentifier, String> publicAlgMap = new HashMap();
    private Date creationDate;
    private final Map<String, ObjectData> entries = new HashMap();
    private final JcaJceHelper helper;
    private AlgorithmIdentifier hmacAlgorithm;
    private KeyDerivationFunc hmacPkbdAlgorithm;
    private Date lastModifiedDate;
    private final Map<String, PrivateKey> privateKeyCache = new HashMap();
    private AlgorithmIdentifier signatureAlgorithm;
    private ASN1ObjectIdentifier storeEncryptionAlgorithm = NISTObjectIdentifiers.id_aes256_CCM;
    private CertChainValidator validator;
    private PublicKey verificationKey;

    public static class Def extends BcFKSKeyStoreSpi {
        public Def() {
            super(new DefaultJcaJceHelper());
        }

        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return super.engineAliases();
        }

        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return super.engineContainsAlias(str);
        }

        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            super.engineDeleteEntry(str);
        }

        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return super.engineGetCertificate(str);
        }

        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return super.engineGetCertificateAlias(certificate);
        }

        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return super.engineGetCertificateChain(str);
        }

        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return super.engineGetCreationDate(str);
        }

        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(str, cArr);
        }

        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return super.engineIsCertificateEntry(str);
        }

        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return super.engineIsKeyEntry(str);
        }

        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            super.engineLoad(inputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineLoad(LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            super.engineLoad(loadStoreParameter);
        }

        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            super.engineSetCertificateEntry(str, certificate);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ int engineSize() {
            return super.engineSize();
        }

        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            super.engineStore(outputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineStore(LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            super.engineStore(loadStoreParameter);
        }
    }

    private static class ExtKeyStoreException extends KeyStoreException {
        private final Throwable cause;

        ExtKeyStoreException(String str, Throwable th) {
            super(str);
            this.cause = th;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    private static class SharedKeyStoreSpi extends BcFKSKeyStoreSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
        private final Map<String, byte[]> cache;
        private final byte[] seedKey;

        public SharedKeyStoreSpi(JcaJceHelper jcaJceHelper) {
            super(jcaJceHelper);
            try {
                this.seedKey = new byte[32];
                jcaJceHelper.createSecureRandom("DEFAULT").nextBytes(this.seedKey);
                this.cache = new HashMap();
            } catch (GeneralSecurityException e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("can't create random - ");
                stringBuilder.append(e.toString());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }

        private byte[] calculateMac(String str, char[] cArr) throws NoSuchAlgorithmException, InvalidKeyException {
            return SCrypt.generate(cArr != null ? Arrays.concatenate(Strings.toUTF8ByteArray(cArr), Strings.toUTF8ByteArray(str)) : Arrays.concatenate(this.seedKey, Strings.toUTF8ByteArray(str)), this.seedKey, 16384, 8, 1, 32);
        }

        public void engineDeleteEntry(String str) throws KeyStoreException {
            throw new KeyStoreException("delete operation not supported in shared mode");
        }

        public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            String str2 = "unable to recover key (";
            try {
                Object calculateMac = calculateMac(str, cArr);
                if (this.cache.containsKey(str)) {
                    if (!Arrays.constantTimeAreEqual((byte[]) this.cache.get(str), calculateMac)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(str);
                        stringBuilder.append(")");
                        throw new UnrecoverableKeyException(stringBuilder.toString());
                    }
                }
                Key engineGetKey = super.engineGetKey(str, cArr);
                if (!(engineGetKey == null || this.cache.containsKey(str))) {
                    this.cache.put(str, calculateMac);
                }
                return engineGetKey;
            } catch (InvalidKeyException e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str2);
                stringBuilder2.append(str);
                stringBuilder2.append("): ");
                stringBuilder2.append(e.getMessage());
                throw new UnrecoverableKeyException(stringBuilder2.toString());
            }
        }

        public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }

        public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }

        public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }
    }

    public static class Std extends BcFKSKeyStoreSpi {
        public Std() {
            super(new BCJcaJceHelper());
        }

        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return super.engineAliases();
        }

        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return super.engineContainsAlias(str);
        }

        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            super.engineDeleteEntry(str);
        }

        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return super.engineGetCertificate(str);
        }

        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return super.engineGetCertificateAlias(certificate);
        }

        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return super.engineGetCertificateChain(str);
        }

        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return super.engineGetCreationDate(str);
        }

        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(str, cArr);
        }

        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return super.engineIsCertificateEntry(str);
        }

        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return super.engineIsKeyEntry(str);
        }

        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            super.engineLoad(inputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineLoad(LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            super.engineLoad(loadStoreParameter);
        }

        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            super.engineSetCertificateEntry(str, certificate);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        public /* bridge */ /* synthetic */ int engineSize() {
            return super.engineSize();
        }

        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
            super.engineStore(outputStream, cArr);
        }

        public /* bridge */ /* synthetic */ void engineStore(LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
            super.engineStore(loadStoreParameter);
        }
    }

    static {
        oidMap.put("DESEDE", OIWObjectIdentifiers.desEDE);
        oidMap.put("TRIPLEDES", OIWObjectIdentifiers.desEDE);
        oidMap.put("TDEA", OIWObjectIdentifiers.desEDE);
        oidMap.put("HMACSHA1", PKCSObjectIdentifiers.id_hmacWithSHA1);
        oidMap.put("HMACSHA224", PKCSObjectIdentifiers.id_hmacWithSHA224);
        oidMap.put("HMACSHA256", PKCSObjectIdentifiers.id_hmacWithSHA256);
        oidMap.put("HMACSHA384", PKCSObjectIdentifiers.id_hmacWithSHA384);
        oidMap.put("HMACSHA512", PKCSObjectIdentifiers.id_hmacWithSHA512);
        oidMap.put("SEED", KISAObjectIdentifiers.id_seedCBC);
        oidMap.put("CAMELLIA.128", NTTObjectIdentifiers.id_camellia128_cbc);
        oidMap.put("CAMELLIA.192", NTTObjectIdentifiers.id_camellia192_cbc);
        oidMap.put("CAMELLIA.256", NTTObjectIdentifiers.id_camellia256_cbc);
        oidMap.put("ARIA.128", NSRIObjectIdentifiers.id_aria128_cbc);
        oidMap.put("ARIA.192", NSRIObjectIdentifiers.id_aria192_cbc);
        oidMap.put("ARIA.256", NSRIObjectIdentifiers.id_aria256_cbc);
        publicAlgMap.put(PKCSObjectIdentifiers.rsaEncryption, "RSA");
        publicAlgMap.put(X9ObjectIdentifiers.id_ecPublicKey, "EC");
        String str = "DH";
        publicAlgMap.put(OIWObjectIdentifiers.elGamalAlgorithm, str);
        publicAlgMap.put(PKCSObjectIdentifiers.dhKeyAgreement, str);
        publicAlgMap.put(X9ObjectIdentifiers.id_dsa, "DSA");
    }

    BcFKSKeyStoreSpi(JcaJceHelper jcaJceHelper) {
        this.helper = jcaJceHelper;
    }

    private byte[] calculateMac(byte[] bArr, AlgorithmIdentifier algorithmIdentifier, KeyDerivationFunc keyDerivationFunc, char[] cArr) throws NoSuchAlgorithmException, IOException, NoSuchProviderException {
        String id = algorithmIdentifier.getAlgorithm().getId();
        Mac createMac = this.helper.createMac(id);
        try {
            String str = "INTEGRITY_CHECK";
            if (cArr == null) {
                cArr = new char[0];
            }
            createMac.init(new SecretKeySpec(generateKey(keyDerivationFunc, str, cArr, -1), id));
            return createMac.doFinal(bArr);
        } catch (InvalidKeyException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot set up MAC calculation: ");
            stringBuilder.append(e.getMessage());
            throw new IOException(stringBuilder.toString());
        }
    }

    private Cipher createCipher(String str, byte[] bArr) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, NoSuchProviderException {
        Cipher createCipher = this.helper.createCipher(str);
        createCipher.init(1, new SecretKeySpec(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM));
        return createCipher;
    }

    private EncryptedPrivateKeyData createPrivateKeySequence(EncryptedPrivateKeyInfo encryptedPrivateKeyInfo, Certificate[] certificateArr) throws CertificateEncodingException {
        org.bouncycastle.asn1.x509.Certificate[] certificateArr2 = new org.bouncycastle.asn1.x509.Certificate[certificateArr.length];
        for (int i = 0; i != certificateArr.length; i++) {
            certificateArr2[i] = org.bouncycastle.asn1.x509.Certificate.getInstance(certificateArr[i].getEncoded());
        }
        return new EncryptedPrivateKeyData(encryptedPrivateKeyInfo, certificateArr2);
    }

    private java.security.cert.Certificate decodeCertificate(java.lang.Object r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.helper;
        r1 = 0;
        r2 = "X.509";
        if (r0 == 0) goto L_0x001e;
    L_0x0007:
        r0 = r0.createCertificateFactory(r2);	 Catch:{ Exception -> 0x001d }
        r2 = new java.io.ByteArrayInputStream;	 Catch:{ Exception -> 0x001d }
        r4 = org.bouncycastle.asn1.x509.Certificate.getInstance(r4);	 Catch:{ Exception -> 0x001d }
        r4 = r4.getEncoded();	 Catch:{ Exception -> 0x001d }
        r2.<init>(r4);	 Catch:{ Exception -> 0x001d }
        r4 = r0.generateCertificate(r2);	 Catch:{ Exception -> 0x001d }
        return r4;
    L_0x001d:
        return r1;
    L_0x001e:
        r0 = java.security.cert.CertificateFactory.getInstance(r2);	 Catch:{ Exception -> 0x0034 }
        r2 = new java.io.ByteArrayInputStream;	 Catch:{ Exception -> 0x0034 }
        r4 = org.bouncycastle.asn1.x509.Certificate.getInstance(r4);	 Catch:{ Exception -> 0x0034 }
        r4 = r4.getEncoded();	 Catch:{ Exception -> 0x0034 }
        r2.<init>(r4);	 Catch:{ Exception -> 0x0034 }
        r4 = r0.generateCertificate(r2);	 Catch:{ Exception -> 0x0034 }
        return r4;
    L_0x0034:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.decodeCertificate(java.lang.Object):java.security.cert.Certificate");
    }

    private byte[] decryptData(String str, AlgorithmIdentifier algorithmIdentifier, char[] cArr, byte[] bArr) throws IOException {
        if (algorithmIdentifier.getAlgorithm().equals(PKCSObjectIdentifiers.id_PBES2)) {
            PBES2Parameters instance = PBES2Parameters.getInstance(algorithmIdentifier.getParameters());
            EncryptionScheme encryptionScheme = instance.getEncryptionScheme();
            try {
                Cipher createCipher;
                AlgorithmParameters createAlgorithmParameters;
                if (encryptionScheme.getAlgorithm().equals(NISTObjectIdentifiers.id_aes256_CCM)) {
                    createCipher = this.helper.createCipher("AES/CCM/NoPadding");
                    createAlgorithmParameters = this.helper.createAlgorithmParameters("CCM");
                    createAlgorithmParameters.init(CCMParameters.getInstance(encryptionScheme.getParameters()).getEncoded());
                } else if (encryptionScheme.getAlgorithm().equals(NISTObjectIdentifiers.id_aes256_wrap_pad)) {
                    createCipher = this.helper.createCipher("AESKWP");
                    createAlgorithmParameters = null;
                } else {
                    throw new IOException("BCFKS KeyStore cannot recognize protection encryption algorithm.");
                }
                KeyDerivationFunc keyDerivationFunc = instance.getKeyDerivationFunc();
                if (cArr == null) {
                    cArr = new char[0];
                }
                createCipher.init(2, new SecretKeySpec(generateKey(keyDerivationFunc, str, cArr, 32), JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM), createAlgorithmParameters);
                return createCipher.doFinal(bArr);
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                throw new IOException(e2.toString());
            }
        }
        throw new IOException("BCFKS KeyStore cannot recognize protection algorithm.");
    }

    private java.util.Date extractCreationDate(org.bouncycastle.asn1.bc.ObjectData r1, java.util.Date r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r1.getCreationDate();	 Catch:{ ParseException -> 0x0008 }
        r2 = r1.getDate();	 Catch:{ ParseException -> 0x0008 }
    L_0x0008:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.extractCreationDate(org.bouncycastle.asn1.bc.ObjectData, java.util.Date):java.util.Date");
    }

    private char[] extractPassword(LoadStoreParameter loadStoreParameter) throws IOException {
        ProtectionParameter protectionParameter = loadStoreParameter.getProtectionParameter();
        if (protectionParameter == null) {
            return null;
        }
        if (protectionParameter instanceof PasswordProtection) {
            return ((PasswordProtection) protectionParameter).getPassword();
        }
        if (protectionParameter instanceof CallbackHandlerProtection) {
            try {
                ((CallbackHandlerProtection) protectionParameter).getCallbackHandler().handle(new Callback[]{new PasswordCallback("password: ", false)});
                return new PasswordCallback("password: ", false).getPassword();
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PasswordCallback not recognised: ");
                stringBuilder.append(e.getMessage());
                throw new IllegalArgumentException(stringBuilder.toString(), e);
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("no support for protection parameter of type ");
        stringBuilder.append(protectionParameter.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private byte[] generateKey(KeyDerivationFunc keyDerivationFunc, String str, char[] cArr, int i) throws IOException {
        byte[] PKCS12PasswordToBytes = PBEParametersGenerator.PKCS12PasswordToBytes(cArr);
        byte[] PKCS12PasswordToBytes2 = PBEParametersGenerator.PKCS12PasswordToBytes(str.toCharArray());
        if (MiscObjectIdentifiers.id_scrypt.equals(keyDerivationFunc.getAlgorithm())) {
            ScryptParams instance = ScryptParams.getInstance(keyDerivationFunc.getParameters());
            if (instance.getKeyLength() != null) {
                i = instance.getKeyLength().intValue();
            } else if (i == -1) {
                throw new IOException("no keyLength found in ScryptParams");
            }
            return SCrypt.generate(Arrays.concatenate(PKCS12PasswordToBytes, PKCS12PasswordToBytes2), instance.getSalt(), instance.getCostParameter().intValue(), instance.getBlockSize().intValue(), instance.getBlockSize().intValue(), i);
        } else if (keyDerivationFunc.getAlgorithm().equals(PKCSObjectIdentifiers.id_PBKDF2)) {
            PBKDF2Params instance2 = PBKDF2Params.getInstance(keyDerivationFunc.getParameters());
            if (instance2.getKeyLength() != null) {
                i = instance2.getKeyLength().intValue();
            } else if (i == -1) {
                throw new IOException("no keyLength found in PBKDF2Params");
            }
            PBEParametersGenerator pKCS5S2ParametersGenerator;
            if (instance2.getPrf().getAlgorithm().equals(PKCSObjectIdentifiers.id_hmacWithSHA512)) {
                pKCS5S2ParametersGenerator = new PKCS5S2ParametersGenerator(new SHA512Digest());
                pKCS5S2ParametersGenerator.init(Arrays.concatenate(PKCS12PasswordToBytes, PKCS12PasswordToBytes2), instance2.getSalt(), instance2.getIterationCount().intValue());
                return ((KeyParameter) pKCS5S2ParametersGenerator.generateDerivedParameters(i * 8)).getKey();
            } else if (instance2.getPrf().getAlgorithm().equals(NISTObjectIdentifiers.id_hmacWithSHA3_512)) {
                pKCS5S2ParametersGenerator = new PKCS5S2ParametersGenerator(new SHA3Digest(512));
                pKCS5S2ParametersGenerator.init(Arrays.concatenate(PKCS12PasswordToBytes, PKCS12PasswordToBytes2), instance2.getSalt(), instance2.getIterationCount().intValue());
                return ((KeyParameter) pKCS5S2ParametersGenerator.generateDerivedParameters(i * 8)).getKey();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("BCFKS KeyStore: unrecognized MAC PBKD PRF: ");
                stringBuilder.append(instance2.getPrf().getAlgorithm());
                throw new IOException(stringBuilder.toString());
            }
        } else {
            throw new IOException("BCFKS KeyStore: unrecognized MAC PBKD.");
        }
    }

    private KeyDerivationFunc generatePkbdAlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier, int i) {
        byte[] bArr = new byte[64];
        getDefaultSecureRandom().nextBytes(bArr);
        if (PKCSObjectIdentifiers.id_PBKDF2.equals((ASN1Primitive) aSN1ObjectIdentifier)) {
            return new KeyDerivationFunc(PKCSObjectIdentifiers.id_PBKDF2, new PBKDF2Params(bArr, 51200, i, new AlgorithmIdentifier(PKCSObjectIdentifiers.id_hmacWithSHA512, DERNull.INSTANCE)));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknown derivation algorithm: ");
        stringBuilder.append(aSN1ObjectIdentifier);
        throw new IllegalStateException(stringBuilder.toString());
    }

    private KeyDerivationFunc generatePkbdAlgorithmIdentifier(KeyDerivationFunc keyDerivationFunc, int i) {
        boolean equals = MiscObjectIdentifiers.id_scrypt.equals(keyDerivationFunc.getAlgorithm());
        ASN1Encodable parameters = keyDerivationFunc.getParameters();
        if (equals) {
            ScryptParams instance = ScryptParams.getInstance(parameters);
            byte[] bArr = new byte[instance.getSalt().length];
            getDefaultSecureRandom().nextBytes(bArr);
            return new KeyDerivationFunc(MiscObjectIdentifiers.id_scrypt, new ScryptParams(bArr, instance.getCostParameter(), instance.getBlockSize(), instance.getParallelizationParameter(), BigInteger.valueOf((long) i)));
        }
        PBKDF2Params instance2 = PBKDF2Params.getInstance(parameters);
        byte[] bArr2 = new byte[instance2.getSalt().length];
        getDefaultSecureRandom().nextBytes(bArr2);
        return new KeyDerivationFunc(PKCSObjectIdentifiers.id_PBKDF2, new PBKDF2Params(bArr2, instance2.getIterationCount().intValue(), i, instance2.getPrf()));
    }

    private KeyDerivationFunc generatePkbdAlgorithmIdentifier(PBKDFConfig pBKDFConfig, int i) {
        if (MiscObjectIdentifiers.id_scrypt.equals(pBKDFConfig.getAlgorithm())) {
            ScryptConfig scryptConfig = (ScryptConfig) pBKDFConfig;
            byte[] bArr = new byte[scryptConfig.getSaltLength()];
            getDefaultSecureRandom().nextBytes(bArr);
            return new KeyDerivationFunc(MiscObjectIdentifiers.id_scrypt, new ScryptParams(bArr, scryptConfig.getCostParameter(), scryptConfig.getBlockSize(), scryptConfig.getParallelizationParameter(), i));
        }
        PBKDF2Config pBKDF2Config = (PBKDF2Config) pBKDFConfig;
        byte[] bArr2 = new byte[pBKDF2Config.getSaltLength()];
        getDefaultSecureRandom().nextBytes(bArr2);
        return new KeyDerivationFunc(PKCSObjectIdentifiers.id_PBKDF2, new PBKDF2Params(bArr2, pBKDF2Config.getIterationCount(), i, pBKDF2Config.getPRF()));
    }

    private AlgorithmIdentifier generateSignatureAlgId(Key key, SignatureAlgorithm signatureAlgorithm) throws IOException {
        if (key == null) {
            return null;
        }
        if (key instanceof ECKey) {
            if (signatureAlgorithm == SignatureAlgorithm.SHA512withECDSA) {
                return new AlgorithmIdentifier(X9ObjectIdentifiers.ecdsa_with_SHA512);
            }
            if (signatureAlgorithm == SignatureAlgorithm.SHA3_512withECDSA) {
                return new AlgorithmIdentifier(NISTObjectIdentifiers.id_ecdsa_with_sha3_512);
            }
        }
        if (key instanceof DSAKey) {
            if (signatureAlgorithm == SignatureAlgorithm.SHA512withDSA) {
                return new AlgorithmIdentifier(NISTObjectIdentifiers.dsa_with_sha512);
            }
            if (signatureAlgorithm == SignatureAlgorithm.SHA3_512withDSA) {
                return new AlgorithmIdentifier(NISTObjectIdentifiers.id_dsa_with_sha3_512);
            }
        }
        if (key instanceof RSAKey) {
            if (signatureAlgorithm == SignatureAlgorithm.SHA512withRSA) {
                return new AlgorithmIdentifier(PKCSObjectIdentifiers.sha512WithRSAEncryption, DERNull.INSTANCE);
            }
            if (signatureAlgorithm == SignatureAlgorithm.SHA3_512withRSA) {
                return new AlgorithmIdentifier(NISTObjectIdentifiers.id_rsassa_pkcs1_v1_5_with_sha3_512, DERNull.INSTANCE);
            }
        }
        throw new IOException("unknown signature algorithm");
    }

    private SecureRandom getDefaultSecureRandom() {
        return CryptoServicesRegistrar.getSecureRandom();
    }

    private EncryptedObjectStoreData getEncryptedObjectStoreData(AlgorithmIdentifier algorithmIdentifier, char[] cArr) throws IOException, NoSuchAlgorithmException {
        ObjectData[] objectDataArr = (ObjectData[]) this.entries.values().toArray(new ObjectData[this.entries.size()]);
        KeyDerivationFunc generatePkbdAlgorithmIdentifier = generatePkbdAlgorithmIdentifier(this.hmacPkbdAlgorithm, 32);
        if (cArr == null) {
            cArr = new char[0];
        }
        byte[] generateKey = generateKey(generatePkbdAlgorithmIdentifier, "STORE_ENCRYPTION", cArr, 32);
        ASN1Object objectStoreData = new ObjectStoreData(algorithmIdentifier, this.creationDate, this.lastModifiedDate, new ObjectDataSequence(objectDataArr), null);
        try {
            if (this.storeEncryptionAlgorithm.equals(NISTObjectIdentifiers.id_aes256_CCM)) {
                Cipher createCipher = createCipher("AES/CCM/NoPadding", generateKey);
                return new EncryptedObjectStoreData(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_PBES2, new PBES2Parameters(generatePkbdAlgorithmIdentifier, new EncryptionScheme(NISTObjectIdentifiers.id_aes256_CCM, CCMParameters.getInstance(createCipher.getParameters().getEncoded())))), createCipher.doFinal(objectStoreData.getEncoded()));
            }
            return new EncryptedObjectStoreData(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_PBES2, new PBES2Parameters(generatePkbdAlgorithmIdentifier, new EncryptionScheme(NISTObjectIdentifiers.id_aes256_wrap_pad))), createCipher("AESKWP", generateKey).doFinal(objectStoreData.getEncoded()));
        } catch (NoSuchPaddingException e) {
            throw new NoSuchAlgorithmException(e.toString());
        } catch (BadPaddingException e2) {
            throw new IOException(e2.toString());
        } catch (IllegalBlockSizeException e3) {
            throw new IOException(e3.toString());
        } catch (InvalidKeyException e4) {
            throw new IOException(e4.toString());
        } catch (NoSuchProviderException e5) {
            throw new IOException(e5.toString());
        }
    }

    private static String getPublicKeyAlg(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String str = (String) publicAlgMap.get(aSN1ObjectIdentifier);
        return str != null ? str : aSN1ObjectIdentifier.getId();
    }

    private boolean isSimilarHmacPbkd(PBKDFConfig pBKDFConfig, KeyDerivationFunc keyDerivationFunc) {
        if (!pBKDFConfig.getAlgorithm().equals(keyDerivationFunc.getAlgorithm())) {
            return false;
        }
        if (MiscObjectIdentifiers.id_scrypt.equals(keyDerivationFunc.getAlgorithm())) {
            if (!(pBKDFConfig instanceof ScryptConfig)) {
                return false;
            }
            ScryptConfig scryptConfig = (ScryptConfig) pBKDFConfig;
            ScryptParams instance = ScryptParams.getInstance(keyDerivationFunc.getParameters());
            if (!(scryptConfig.getSaltLength() == instance.getSalt().length && scryptConfig.getBlockSize() == instance.getBlockSize().intValue() && scryptConfig.getCostParameter() == instance.getCostParameter().intValue() && scryptConfig.getParallelizationParameter() == instance.getParallelizationParameter().intValue())) {
                return false;
            }
        } else if (!(pBKDFConfig instanceof PBKDF2Config)) {
            return false;
        } else {
            PBKDF2Config pBKDF2Config = (PBKDF2Config) pBKDFConfig;
            PBKDF2Params instance2 = PBKDF2Params.getInstance(keyDerivationFunc.getParameters());
            if (pBKDF2Config.getSaltLength() == instance2.getSalt().length) {
                if (pBKDF2Config.getIterationCount() != instance2.getIterationCount().intValue()) {
                }
            }
            return false;
        }
        return true;
    }

    private void verifyMac(byte[] bArr, PbkdMacIntegrityCheck pbkdMacIntegrityCheck, char[] cArr) throws NoSuchAlgorithmException, IOException, NoSuchProviderException {
        if (!Arrays.constantTimeAreEqual(calculateMac(bArr, pbkdMacIntegrityCheck.getMacAlgorithm(), pbkdMacIntegrityCheck.getPbkdAlgorithm(), cArr), pbkdMacIntegrityCheck.getMac())) {
            throw new IOException("BCFKS KeyStore corrupted: MAC calculation failed");
        }
    }

    private void verifySig(ASN1Encodable aSN1Encodable, SignatureCheck signatureCheck, PublicKey publicKey) throws GeneralSecurityException, IOException {
        Signature createSignature = this.helper.createSignature(signatureCheck.getSignatureAlgorithm().getAlgorithm().getId());
        createSignature.initVerify(publicKey);
        createSignature.update(aSN1Encodable.toASN1Primitive().getEncoded(ASN1Encoding.DER));
        if (!createSignature.verify(signatureCheck.getSignature().getOctets())) {
            throw new IOException("BCFKS KeyStore corrupted: signature calculation failed");
        }
    }

    public Enumeration<String> engineAliases() {
        final Iterator it = new HashSet(this.entries.keySet()).iterator();
        return new Enumeration() {
            public boolean hasMoreElements() {
                return it.hasNext();
            }

            public Object nextElement() {
                return it.next();
            }
        };
    }

    public boolean engineContainsAlias(String str) {
        if (str != null) {
            return this.entries.containsKey(str);
        }
        throw new NullPointerException("alias value is null");
    }

    public void engineDeleteEntry(String str) throws KeyStoreException {
        if (((ObjectData) this.entries.get(str)) != null) {
            this.privateKeyCache.remove(str);
            this.entries.remove(str);
            this.lastModifiedDate = new Date();
        }
    }

    public Certificate engineGetCertificate(String str) {
        ObjectData objectData = (ObjectData) this.entries.get(str);
        if (objectData != null) {
            if (!objectData.getType().equals(PRIVATE_KEY)) {
                if (!objectData.getType().equals(PROTECTED_PRIVATE_KEY)) {
                    if (objectData.getType().equals(CERTIFICATE)) {
                        return decodeCertificate(objectData.getData());
                    }
                }
            }
            return decodeCertificate(EncryptedPrivateKeyData.getInstance(objectData.getData()).getCertificateChain()[0]);
        }
        return null;
    }

    public java.lang.String engineGetCertificateAlias(java.security.cert.Certificate r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.engineGetCertificateAlias(java.security.cert.Certificate):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = 0;
        if (r7 != 0) goto L_0x0004;
        return r0;
        r7 = r7.getEncoded();
        r1 = r6.entries;
        r1 = r1.keySet();
        r1 = r1.iterator();
        r2 = r1.hasNext();
        if (r2 == 0) goto L_0x0075;
        r2 = r1.next();
        r2 = (java.lang.String) r2;
        r3 = r6.entries;
        r3 = r3.get(r2);
        r3 = (org.bouncycastle.asn1.bc.ObjectData) r3;
        r4 = r3.getType();
        r5 = CERTIFICATE;
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x003d;
        r3 = r3.getData();
        r3 = org.bouncycastle.util.Arrays.areEqual(r3, r7);
        if (r3 == 0) goto L_0x0012;
        return r2;
        r4 = r3.getType();
        r5 = PRIVATE_KEY;
        r4 = r4.equals(r5);
        if (r4 != 0) goto L_0x0055;
        r4 = r3.getType();
        r5 = PROTECTED_PRIVATE_KEY;
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x0012;
        r3 = r3.getData();
        r3 = org.bouncycastle.asn1.bc.EncryptedPrivateKeyData.getInstance(r3);
        r3 = r3.getCertificateChain();
        r4 = 0;
        r3 = r3[r4];
        r3 = r3.toASN1Primitive();
        r3 = r3.getEncoded();
        r3 = org.bouncycastle.util.Arrays.areEqual(r3, r7);
        if (r3 == 0) goto L_0x0012;
        return r2;
        goto L_0x0012;
    L_0x0075:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.engineGetCertificateAlias(java.security.cert.Certificate):java.lang.String");
    }

    public Certificate[] engineGetCertificateChain(String str) {
        ObjectData objectData = (ObjectData) this.entries.get(str);
        if (objectData == null || (!objectData.getType().equals(PRIVATE_KEY) && !objectData.getType().equals(PROTECTED_PRIVATE_KEY))) {
            return null;
        }
        org.bouncycastle.asn1.x509.Certificate[] certificateChain = EncryptedPrivateKeyData.getInstance(objectData.getData()).getCertificateChain();
        Certificate[] certificateArr = new X509Certificate[certificateChain.length];
        for (int i = 0; i != certificateArr.length; i++) {
            certificateArr[i] = decodeCertificate(certificateChain[i]);
        }
        return certificateArr;
    }

    public java.util.Date engineGetCreationDate(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.entries;
        r2 = r0.get(r2);
        r2 = (org.bouncycastle.asn1.bc.ObjectData) r2;
        if (r2 == 0) goto L_0x0019;
    L_0x000a:
        r2 = r2.getLastModifiedDate();	 Catch:{ ParseException -> 0x0013 }
        r2 = r2.getDate();	 Catch:{ ParseException -> 0x0013 }
        return r2;
    L_0x0013:
        r2 = new java.util.Date;
        r2.<init>();
        return r2;
    L_0x0019:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.engineGetCreationDate(java.lang.String):java.util.Date");
    }

    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        ObjectData objectData = (ObjectData) this.entries.get(str);
        if (objectData == null) {
            return null;
        }
        String str2 = "): ";
        if (!objectData.getType().equals(PRIVATE_KEY)) {
            if (!objectData.getType().equals(PROTECTED_PRIVATE_KEY)) {
                String str3 = "BCFKS KeyStore unable to recover secret key (";
                if (!objectData.getType().equals(SECRET_KEY)) {
                    if (!objectData.getType().equals(PROTECTED_SECRET_KEY)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str3);
                        stringBuilder.append(str);
                        stringBuilder.append("): type not recognized");
                        throw new UnrecoverableKeyException(stringBuilder.toString());
                    }
                }
                EncryptedSecretKeyData instance = EncryptedSecretKeyData.getInstance(objectData.getData());
                try {
                    SecretKeyData instance2 = SecretKeyData.getInstance(decryptData("SECRET_KEY_ENCRYPTION", instance.getKeyEncryptionAlgorithm(), cArr, instance.getEncryptedKeyData()));
                    str = this.helper.createSecretKeyFactory(instance2.getKeyAlgorithm().getId()).generateSecret(new SecretKeySpec(instance2.getKeyBytes(), instance2.getKeyAlgorithm().getId()));
                    return str;
                } catch (Exception e) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str3);
                    stringBuilder2.append(str);
                    stringBuilder2.append(str2);
                    stringBuilder2.append(e.getMessage());
                    throw new UnrecoverableKeyException(stringBuilder2.toString());
                }
            }
        }
        PrivateKey privateKey = (PrivateKey) this.privateKeyCache.get(str);
        if (privateKey != null) {
            return privateKey;
        }
        EncryptedPrivateKeyInfo instance3 = EncryptedPrivateKeyInfo.getInstance(EncryptedPrivateKeyData.getInstance(objectData.getData()).getEncryptedPrivateKeyInfo());
        try {
            ASN1Object instance4 = PrivateKeyInfo.getInstance(decryptData("PRIVATE_KEY_ENCRYPTION", instance3.getEncryptionAlgorithm(), cArr, instance3.getEncryptedData()));
            Key generatePrivate = this.helper.createKeyFactory(getPublicKeyAlg(instance4.getPrivateKeyAlgorithm().getAlgorithm())).generatePrivate(new PKCS8EncodedKeySpec(instance4.getEncoded()));
            this.privateKeyCache.put(str, generatePrivate);
            return generatePrivate;
        } catch (Exception e2) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("BCFKS KeyStore unable to recover private key (");
            stringBuilder2.append(str);
            stringBuilder2.append(str2);
            stringBuilder2.append(e2.getMessage());
            throw new UnrecoverableKeyException(stringBuilder2.toString());
        }
    }

    public boolean engineIsCertificateEntry(String str) {
        ObjectData objectData = (ObjectData) this.entries.get(str);
        return objectData != null ? objectData.getType().equals(CERTIFICATE) : false;
    }

    public boolean engineIsKeyEntry(String str) {
        ObjectData objectData = (ObjectData) this.entries.get(str);
        if (objectData == null) {
            return false;
        }
        BigInteger type = objectData.getType();
        return type.equals(PRIVATE_KEY) || type.equals(SECRET_KEY) || type.equals(PROTECTED_PRIVATE_KEY) || type.equals(PROTECTED_SECRET_KEY);
    }

    public void engineLoad(java.io.InputStream r10, char[] r11) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.entries;
        r0.clear();
        r0 = r9.privateKeyCache;
        r0.clear();
        r0 = 0;
        r9.creationDate = r0;
        r9.lastModifiedDate = r0;
        r9.hmacAlgorithm = r0;
        if (r10 != 0) goto L_0x0036;
    L_0x0013:
        r10 = new java.util.Date;
        r10.<init>();
        r9.creationDate = r10;
        r9.lastModifiedDate = r10;
        r9.verificationKey = r0;
        r9.validator = r0;
        r10 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r11 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.id_hmacWithSHA512;
        r0 = org.bouncycastle.asn1.DERNull.INSTANCE;
        r10.<init>(r11, r0);
        r9.hmacAlgorithm = r10;
        r10 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.id_PBKDF2;
        r11 = 64;
        r10 = r9.generatePkbdAlgorithmIdentifier(r10, r11);
        r9.hmacPkbdAlgorithm = r10;
        return;
    L_0x0036:
        r0 = new org.bouncycastle.asn1.ASN1InputStream;
        r0.<init>(r10);
        r10 = r0.readObject();	 Catch:{ Exception -> 0x0187 }
        r10 = org.bouncycastle.asn1.bc.ObjectStore.getInstance(r10);	 Catch:{ Exception -> 0x0187 }
        r0 = r10.getIntegrityCheck();
        r1 = r0.getType();
        if (r1 != 0) goto L_0x007f;
    L_0x004d:
        r0 = r0.getIntegrityCheck();
        r0 = org.bouncycastle.asn1.bc.PbkdMacIntegrityCheck.getInstance(r0);
        r1 = r0.getMacAlgorithm();
        r9.hmacAlgorithm = r1;
        r1 = r0.getPbkdAlgorithm();
        r9.hmacPkbdAlgorithm = r1;
        r1 = r9.hmacAlgorithm;
        r2 = r10.getStoreData();	 Catch:{ NoSuchProviderException -> 0x0074 }
        r2 = r2.toASN1Primitive();	 Catch:{ NoSuchProviderException -> 0x0074 }
        r2 = r2.getEncoded();	 Catch:{ NoSuchProviderException -> 0x0074 }
        r9.verifyMac(r2, r0, r11);	 Catch:{ NoSuchProviderException -> 0x0074 }
        goto L_0x00ef;
    L_0x0074:
        r10 = move-exception;
        r11 = new java.io.IOException;
        r10 = r10.getMessage();
        r11.<init>(r10);
        throw r11;
    L_0x007f:
        r1 = r0.getType();
        r2 = 1;
        if (r1 != r2) goto L_0x017f;
    L_0x0086:
        r0 = r0.getIntegrityCheck();
        r0 = org.bouncycastle.asn1.bc.SignatureCheck.getInstance(r0);
        r1 = r0.getSignatureAlgorithm();
        r2 = r0.getCertificates();	 Catch:{ GeneralSecurityException -> 0x0163 }
        r3 = r9.validator;	 Catch:{ GeneralSecurityException -> 0x0163 }
        if (r3 == 0) goto L_0x00e8;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x009a:
        if (r2 == 0) goto L_0x00e0;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x009c:
        r3 = r9.helper;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r4 = "X.509";	 Catch:{ GeneralSecurityException -> 0x0163 }
        r3 = r3.createCertificateFactory(r4);	 Catch:{ GeneralSecurityException -> 0x0163 }
        r4 = r2.length;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r4 = new java.security.cert.X509Certificate[r4];	 Catch:{ GeneralSecurityException -> 0x0163 }
        r5 = 0;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r6 = 0;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x00a9:
        r7 = r4.length;	 Catch:{ GeneralSecurityException -> 0x0163 }
        if (r6 == r7) goto L_0x00c2;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x00ac:
        r7 = new java.io.ByteArrayInputStream;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r8 = r2[r6];	 Catch:{ GeneralSecurityException -> 0x0163 }
        r8 = r8.getEncoded();	 Catch:{ GeneralSecurityException -> 0x0163 }
        r7.<init>(r8);	 Catch:{ GeneralSecurityException -> 0x0163 }
        r7 = r3.generateCertificate(r7);	 Catch:{ GeneralSecurityException -> 0x0163 }
        r7 = (java.security.cert.X509Certificate) r7;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r4[r6] = r7;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r6 = r6 + 1;	 Catch:{ GeneralSecurityException -> 0x0163 }
        goto L_0x00a9;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x00c2:
        r2 = r9.validator;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r2 = r2.isValid(r4);	 Catch:{ GeneralSecurityException -> 0x0163 }
        if (r2 == 0) goto L_0x00d8;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x00ca:
        r2 = r10.getStoreData();	 Catch:{ GeneralSecurityException -> 0x0163 }
        r3 = r4[r5];	 Catch:{ GeneralSecurityException -> 0x0163 }
        r3 = r3.getPublicKey();	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x00d4:
        r9.verifySig(r2, r0, r3);	 Catch:{ GeneralSecurityException -> 0x0163 }
        goto L_0x00ef;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x00d8:
        r10 = new java.io.IOException;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r11 = "certificate chain in key store signature not valid";	 Catch:{ GeneralSecurityException -> 0x0163 }
        r10.<init>(r11);	 Catch:{ GeneralSecurityException -> 0x0163 }
        throw r10;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x00e0:
        r10 = new java.io.IOException;	 Catch:{ GeneralSecurityException -> 0x0163 }
        r11 = "validator specified but no certifcates in store";	 Catch:{ GeneralSecurityException -> 0x0163 }
        r10.<init>(r11);	 Catch:{ GeneralSecurityException -> 0x0163 }
        throw r10;	 Catch:{ GeneralSecurityException -> 0x0163 }
    L_0x00e8:
        r2 = r10.getStoreData();	 Catch:{ GeneralSecurityException -> 0x0163 }
        r3 = r9.verificationKey;	 Catch:{ GeneralSecurityException -> 0x0163 }
        goto L_0x00d4;
    L_0x00ef:
        r10 = r10.getStoreData();
        r0 = r10 instanceof org.bouncycastle.asn1.bc.EncryptedObjectStoreData;
        if (r0 == 0) goto L_0x0110;
    L_0x00f7:
        r10 = (org.bouncycastle.asn1.bc.EncryptedObjectStoreData) r10;
        r0 = r10.getEncryptionAlgorithm();
        r10 = r10.getEncryptedContent();
        r10 = r10.getOctets();
        r2 = "STORE_ENCRYPTION";
        r10 = r9.decryptData(r2, r0, r11, r10);
        r10 = org.bouncycastle.asn1.bc.ObjectStoreData.getInstance(r10);
        goto L_0x0114;
    L_0x0110:
        r10 = org.bouncycastle.asn1.bc.ObjectStoreData.getInstance(r10);
    L_0x0114:
        r11 = r10.getCreationDate();	 Catch:{ ParseException -> 0x015b }
        r11 = r11.getDate();	 Catch:{ ParseException -> 0x015b }
        r9.creationDate = r11;	 Catch:{ ParseException -> 0x015b }
        r11 = r10.getLastModifiedDate();	 Catch:{ ParseException -> 0x015b }
        r11 = r11.getDate();	 Catch:{ ParseException -> 0x015b }
        r9.lastModifiedDate = r11;	 Catch:{ ParseException -> 0x015b }
        r11 = r10.getIntegrityAlgorithm();
        r11 = r11.equals(r1);
        if (r11 == 0) goto L_0x0153;
    L_0x0132:
        r10 = r10.getObjectDataSequence();
        r10 = r10.iterator();
    L_0x013a:
        r11 = r10.hasNext();
        if (r11 == 0) goto L_0x0152;
    L_0x0140:
        r11 = r10.next();
        r11 = org.bouncycastle.asn1.bc.ObjectData.getInstance(r11);
        r0 = r9.entries;
        r1 = r11.getIdentifier();
        r0.put(r1, r11);
        goto L_0x013a;
    L_0x0152:
        return;
    L_0x0153:
        r10 = new java.io.IOException;
        r11 = "BCFKS KeyStore storeData integrity algorithm does not match store integrity algorithm.";
        r10.<init>(r11);
        throw r10;
    L_0x015b:
        r10 = new java.io.IOException;
        r11 = "BCFKS KeyStore unable to parse store data information.";
        r10.<init>(r11);
        throw r10;
    L_0x0163:
        r10 = move-exception;
        r11 = new java.io.IOException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "error verifying signature: ";
        r0.append(r1);
        r1 = r10.getMessage();
        r0.append(r1);
        r0 = r0.toString();
        r11.<init>(r0, r10);
        throw r11;
    L_0x017f:
        r10 = new java.io.IOException;
        r11 = "BCFKS KeyStore unable to recognize integrity check.";
        r10.<init>(r11);
        throw r10;
    L_0x0187:
        r10 = move-exception;
        r11 = new java.io.IOException;
        r10 = r10.getMessage();
        r11.<init>(r10);
        goto L_0x0193;
    L_0x0192:
        throw r11;
    L_0x0193:
        goto L_0x0192;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.engineLoad(java.io.InputStream, char[]):void");
    }

    public void engineLoad(LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'parameter' arg cannot be null");
        } else if (loadStoreParameter instanceof BCFKSLoadStoreParameter) {
            BCFKSLoadStoreParameter bCFKSLoadStoreParameter = (BCFKSLoadStoreParameter) loadStoreParameter;
            char[] extractPassword = extractPassword(bCFKSLoadStoreParameter);
            this.hmacPkbdAlgorithm = generatePkbdAlgorithmIdentifier(bCFKSLoadStoreParameter.getStorePBKDFConfig(), 64);
            this.storeEncryptionAlgorithm = bCFKSLoadStoreParameter.getStoreEncryptionAlgorithm() == EncryptionAlgorithm.AES256_CCM ? NISTObjectIdentifiers.id_aes256_CCM : NISTObjectIdentifiers.id_aes256_wrap_pad;
            this.hmacAlgorithm = bCFKSLoadStoreParameter.getStoreMacAlgorithm() == MacAlgorithm.HmacSHA512 ? new AlgorithmIdentifier(PKCSObjectIdentifiers.id_hmacWithSHA512, DERNull.INSTANCE) : new AlgorithmIdentifier(NISTObjectIdentifiers.id_hmacWithSHA3_512, DERNull.INSTANCE);
            this.verificationKey = (PublicKey) bCFKSLoadStoreParameter.getStoreSignatureKey();
            this.validator = bCFKSLoadStoreParameter.getCertChainValidator();
            this.signatureAlgorithm = generateSignatureAlgId(this.verificationKey, bCFKSLoadStoreParameter.getStoreSignatureAlgorithm());
            ASN1Primitive aSN1Primitive = this.storeEncryptionAlgorithm;
            InputStream inputStream = bCFKSLoadStoreParameter.getInputStream();
            engineLoad(inputStream, extractPassword);
            if (inputStream == null) {
                return;
            }
            if (!isSimilarHmacPbkd(bCFKSLoadStoreParameter.getStorePBKDFConfig(), this.hmacPkbdAlgorithm) || !aSN1Primitive.equals(this.storeEncryptionAlgorithm)) {
                throw new IOException("configuration parameters do not match existing store");
            }
        } else if (loadStoreParameter instanceof BCLoadStoreParameter) {
            engineLoad(((BCLoadStoreParameter) loadStoreParameter).getInputStream(), extractPassword(loadStoreParameter));
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("no support for 'parameter' of type ");
            stringBuilder.append(loadStoreParameter.getClass().getName());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        Date date;
        ObjectData objectData = (ObjectData) this.entries.get(str);
        Date date2 = new Date();
        if (objectData == null) {
            date = date2;
        } else if (objectData.getType().equals(CERTIFICATE)) {
            date = extractCreationDate(objectData, date2);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("BCFKS KeyStore already has a key entry with alias ");
            stringBuilder.append(str);
            throw new KeyStoreException(stringBuilder.toString());
        }
        try {
            this.entries.put(str, new ObjectData(CERTIFICATE, str, date, date2, certificate.getEncoded(), null));
            this.lastModifiedDate = date2;
        } catch (Throwable e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("BCFKS KeyStore unable to handle certificate: ");
            stringBuilder.append(e.getMessage());
            throw new ExtKeyStoreException(stringBuilder.toString(), e);
        }
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        Date date = new Date();
        ObjectData objectData = (ObjectData) this.entries.get(str);
        Date extractCreationDate = objectData != null ? extractCreationDate(objectData, date) : date;
        this.privateKeyCache.remove(str);
        String str2 = "AES/CCM/NoPadding";
        String str3 = "AESKWP";
        String str4 = "BCFKS KeyStore exception storing private key: ";
        KeyDerivationFunc generatePkbdAlgorithmIdentifier;
        String str5;
        byte[] generateKey;
        Cipher createCipher;
        StringBuilder stringBuilder;
        if (key instanceof PrivateKey) {
            if (certificateArr != null) {
                try {
                    EncryptedPrivateKeyInfo encryptedPrivateKeyInfo;
                    byte[] encoded = key.getEncoded();
                    generatePkbdAlgorithmIdentifier = generatePkbdAlgorithmIdentifier(PKCSObjectIdentifiers.id_PBKDF2, 32);
                    str5 = "PRIVATE_KEY_ENCRYPTION";
                    if (cArr == null) {
                        cArr = new char[0];
                    }
                    generateKey = generateKey(generatePkbdAlgorithmIdentifier, str5, cArr, 32);
                    if (this.storeEncryptionAlgorithm.equals(NISTObjectIdentifiers.id_aes256_CCM)) {
                        createCipher = createCipher(str2, generateKey);
                        encryptedPrivateKeyInfo = new EncryptedPrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_PBES2, new PBES2Parameters(generatePkbdAlgorithmIdentifier, new EncryptionScheme(NISTObjectIdentifiers.id_aes256_CCM, CCMParameters.getInstance(createCipher.getParameters().getEncoded())))), createCipher.doFinal(encoded));
                    } else {
                        encryptedPrivateKeyInfo = new EncryptedPrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_PBES2, new PBES2Parameters(generatePkbdAlgorithmIdentifier, new EncryptionScheme(NISTObjectIdentifiers.id_aes256_wrap_pad))), createCipher(str3, generateKey).doFinal(encoded));
                    }
                    this.entries.put(str, new ObjectData(PRIVATE_KEY, str, extractCreationDate, date, createPrivateKeySequence(encryptedPrivateKeyInfo, certificateArr).getEncoded(), null));
                } catch (Throwable e) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str4);
                    stringBuilder.append(e.toString());
                    throw new ExtKeyStoreException(stringBuilder.toString(), e);
                }
            }
            throw new KeyStoreException("BCFKS KeyStore requires a certificate chain for private key storage.");
        } else if (!(key instanceof SecretKey)) {
            throw new KeyStoreException("BCFKS KeyStore unable to recognize key.");
        } else if (certificateArr == null) {
            try {
                ASN1Object secretKeyData;
                ASN1Object encryptedSecretKeyData;
                byte[] encoded2 = key.getEncoded();
                generatePkbdAlgorithmIdentifier = generatePkbdAlgorithmIdentifier(PKCSObjectIdentifiers.id_PBKDF2, 32);
                str5 = "SECRET_KEY_ENCRYPTION";
                if (cArr == null) {
                    cArr = new char[0];
                }
                generateKey = generateKey(generatePkbdAlgorithmIdentifier, str5, cArr, 32);
                String toUpperCase = Strings.toUpperCase(key.getAlgorithm());
                if (toUpperCase.indexOf(JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM) > -1) {
                    secretKeyData = new SecretKeyData(NISTObjectIdentifiers.aes, encoded2);
                } else {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) oidMap.get(toUpperCase);
                    if (aSN1ObjectIdentifier != null) {
                        secretKeyData = new SecretKeyData(aSN1ObjectIdentifier, encoded2);
                    } else {
                        Map map = oidMap;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(toUpperCase);
                        stringBuilder2.append(".");
                        stringBuilder2.append(encoded2.length * 8);
                        aSN1ObjectIdentifier = (ASN1ObjectIdentifier) map.get(stringBuilder2.toString());
                        if (aSN1ObjectIdentifier != null) {
                            secretKeyData = new SecretKeyData(aSN1ObjectIdentifier, encoded2);
                        } else {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("BCFKS KeyStore cannot recognize secret key (");
                            stringBuilder.append(toUpperCase);
                            stringBuilder.append(") for storage.");
                            throw new KeyStoreException(stringBuilder.toString());
                        }
                    }
                }
                if (this.storeEncryptionAlgorithm.equals(NISTObjectIdentifiers.id_aes256_CCM)) {
                    createCipher = createCipher(str2, generateKey);
                    encryptedSecretKeyData = new EncryptedSecretKeyData(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_PBES2, new PBES2Parameters(generatePkbdAlgorithmIdentifier, new EncryptionScheme(NISTObjectIdentifiers.id_aes256_CCM, CCMParameters.getInstance(createCipher.getParameters().getEncoded())))), createCipher.doFinal(secretKeyData.getEncoded()));
                } else {
                    encryptedSecretKeyData = new EncryptedSecretKeyData(new AlgorithmIdentifier(PKCSObjectIdentifiers.id_PBES2, new PBES2Parameters(generatePkbdAlgorithmIdentifier, new EncryptionScheme(NISTObjectIdentifiers.id_aes256_wrap_pad))), createCipher(str3, generateKey).doFinal(secretKeyData.getEncoded()));
                }
                this.entries.put(str, new ObjectData(SECRET_KEY, str, extractCreationDate, date, encryptedSecretKeyData.getEncoded(), null));
            } catch (Throwable e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str4);
                stringBuilder.append(e2.toString());
                throw new ExtKeyStoreException(stringBuilder.toString(), e2);
            }
        } else {
            throw new KeyStoreException("BCFKS KeyStore cannot store certificate chain with secret key.");
        }
        this.lastModifiedDate = date;
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        Date date = new Date();
        ObjectData objectData = (ObjectData) this.entries.get(str);
        Date extractCreationDate = objectData != null ? extractCreationDate(objectData, date) : date;
        String str2 = "BCFKS KeyStore exception storing protected private key: ";
        if (certificateArr != null) {
            try {
                EncryptedPrivateKeyInfo instance = EncryptedPrivateKeyInfo.getInstance(bArr);
                try {
                    this.privateKeyCache.remove(str);
                    this.entries.put(str, new ObjectData(PROTECTED_PRIVATE_KEY, str, extractCreationDate, date, createPrivateKeySequence(instance, certificateArr).getEncoded(), null));
                } catch (Throwable e) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append(e.toString());
                    throw new ExtKeyStoreException(stringBuilder.toString(), e);
                }
            } catch (Throwable e2) {
                throw new ExtKeyStoreException("BCFKS KeyStore private key encoding must be an EncryptedPrivateKeyInfo.", e2);
            }
        }
        try {
            this.entries.put(str, new ObjectData(PROTECTED_SECRET_KEY, str, extractCreationDate, date, bArr, null));
        } catch (Throwable e22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(e22.toString());
            throw new ExtKeyStoreException(stringBuilder.toString(), e22);
        }
        this.lastModifiedDate = date;
    }

    public int engineSize() {
        return this.entries.size();
    }

    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        if (this.creationDate != null) {
            KeyDerivationFunc keyDerivationFunc;
            BigInteger keyLength;
            EncryptedObjectStoreData encryptedObjectStoreData = getEncryptedObjectStoreData(this.hmacAlgorithm, cArr);
            if (MiscObjectIdentifiers.id_scrypt.equals(this.hmacPkbdAlgorithm.getAlgorithm())) {
                ScryptParams instance = ScryptParams.getInstance(this.hmacPkbdAlgorithm.getParameters());
                keyDerivationFunc = this.hmacPkbdAlgorithm;
                keyLength = instance.getKeyLength();
            } else {
                PBKDF2Params instance2 = PBKDF2Params.getInstance(this.hmacPkbdAlgorithm.getParameters());
                keyDerivationFunc = this.hmacPkbdAlgorithm;
                keyLength = instance2.getKeyLength();
            }
            this.hmacPkbdAlgorithm = generatePkbdAlgorithmIdentifier(keyDerivationFunc, keyLength.intValue());
            try {
                outputStream.write(new ObjectStore(encryptedObjectStoreData, new ObjectStoreIntegrityCheck(new PbkdMacIntegrityCheck(this.hmacAlgorithm, this.hmacPkbdAlgorithm, calculateMac(encryptedObjectStoreData.getEncoded(), this.hmacAlgorithm, this.hmacPkbdAlgorithm, cArr)))).getEncoded());
                outputStream.flush();
                return;
            } catch (NoSuchProviderException e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cannot calculate mac: ");
                stringBuilder.append(e.getMessage());
                throw new IOException(stringBuilder.toString());
            }
        }
        throw new IOException("KeyStore not initialized");
    }

    public void engineStore(LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'parameter' arg cannot be null");
        } else if (loadStoreParameter instanceof BCFKSStoreParameter) {
            BCFKSStoreParameter bCFKSStoreParameter = (BCFKSStoreParameter) loadStoreParameter;
            char[] extractPassword = extractPassword(loadStoreParameter);
            this.hmacPkbdAlgorithm = generatePkbdAlgorithmIdentifier(bCFKSStoreParameter.getStorePBKDFConfig(), 64);
            engineStore(bCFKSStoreParameter.getOutputStream(), extractPassword);
        } else if (loadStoreParameter instanceof BCFKSLoadStoreParameter) {
            BCFKSLoadStoreParameter bCFKSLoadStoreParameter = (BCFKSLoadStoreParameter) loadStoreParameter;
            if (bCFKSLoadStoreParameter.getStoreSignatureKey() != null) {
                this.signatureAlgorithm = generateSignatureAlgId(bCFKSLoadStoreParameter.getStoreSignatureKey(), bCFKSLoadStoreParameter.getStoreSignatureAlgorithm());
                this.hmacPkbdAlgorithm = generatePkbdAlgorithmIdentifier(bCFKSLoadStoreParameter.getStorePBKDFConfig(), 64);
                this.storeEncryptionAlgorithm = bCFKSLoadStoreParameter.getStoreEncryptionAlgorithm() == EncryptionAlgorithm.AES256_CCM ? NISTObjectIdentifiers.id_aes256_CCM : NISTObjectIdentifiers.id_aes256_wrap_pad;
                this.hmacAlgorithm = bCFKSLoadStoreParameter.getStoreMacAlgorithm() == MacAlgorithm.HmacSHA512 ? new AlgorithmIdentifier(PKCSObjectIdentifiers.id_hmacWithSHA512, DERNull.INSTANCE) : new AlgorithmIdentifier(NISTObjectIdentifiers.id_hmacWithSHA3_512, DERNull.INSTANCE);
                EncryptedObjectStoreData encryptedObjectStoreData = getEncryptedObjectStoreData(this.signatureAlgorithm, extractPassword(bCFKSLoadStoreParameter));
                try {
                    SignatureCheck signatureCheck;
                    Signature createSignature = this.helper.createSignature(this.signatureAlgorithm.getAlgorithm().getId());
                    createSignature.initSign((PrivateKey) bCFKSLoadStoreParameter.getStoreSignatureKey());
                    createSignature.update(encryptedObjectStoreData.getEncoded());
                    X509Certificate[] storeCertificates = bCFKSLoadStoreParameter.getStoreCertificates();
                    if (storeCertificates != null) {
                        org.bouncycastle.asn1.x509.Certificate[] certificateArr = new org.bouncycastle.asn1.x509.Certificate[storeCertificates.length];
                        for (int i = 0; i != certificateArr.length; i++) {
                            certificateArr[i] = org.bouncycastle.asn1.x509.Certificate.getInstance(storeCertificates[i].getEncoded());
                        }
                        signatureCheck = new SignatureCheck(this.signatureAlgorithm, certificateArr, createSignature.sign());
                    } else {
                        signatureCheck = new SignatureCheck(this.signatureAlgorithm, createSignature.sign());
                    }
                    bCFKSLoadStoreParameter.getOutputStream().write(new ObjectStore(encryptedObjectStoreData, new ObjectStoreIntegrityCheck(signatureCheck)).getEncoded());
                    bCFKSLoadStoreParameter.getOutputStream().flush();
                    return;
                } catch (Throwable e) {
                    r1 = new StringBuilder();
                    r1.append("error creating signature: ");
                    r1.append(e.getMessage());
                    throw new IOException(r1.toString(), e);
                }
            }
            char[] extractPassword2 = extractPassword(bCFKSLoadStoreParameter);
            this.hmacPkbdAlgorithm = generatePkbdAlgorithmIdentifier(bCFKSLoadStoreParameter.getStorePBKDFConfig(), 64);
            this.storeEncryptionAlgorithm = bCFKSLoadStoreParameter.getStoreEncryptionAlgorithm() == EncryptionAlgorithm.AES256_CCM ? NISTObjectIdentifiers.id_aes256_CCM : NISTObjectIdentifiers.id_aes256_wrap_pad;
            this.hmacAlgorithm = bCFKSLoadStoreParameter.getStoreMacAlgorithm() == MacAlgorithm.HmacSHA512 ? new AlgorithmIdentifier(PKCSObjectIdentifiers.id_hmacWithSHA512, DERNull.INSTANCE) : new AlgorithmIdentifier(NISTObjectIdentifiers.id_hmacWithSHA3_512, DERNull.INSTANCE);
            engineStore(bCFKSLoadStoreParameter.getOutputStream(), extractPassword2);
        } else if (loadStoreParameter instanceof BCLoadStoreParameter) {
            engineStore(((BCLoadStoreParameter) loadStoreParameter).getOutputStream(), extractPassword(loadStoreParameter));
        } else {
            r1 = new StringBuilder();
            r1.append("no support for 'parameter' of type ");
            r1.append(loadStoreParameter.getClass().getName());
            throw new IllegalArgumentException(r1.toString());
        }
    }
}
