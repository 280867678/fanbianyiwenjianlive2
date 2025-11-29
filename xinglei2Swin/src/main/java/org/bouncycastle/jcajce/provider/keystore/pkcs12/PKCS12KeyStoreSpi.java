package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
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
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.BEROctetString;
import org.bouncycastle.asn1.BERSequence;
import org.bouncycastle.asn1.DERBMPString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.GOST28147Parameters;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.AuthenticatedSafe;
import org.bouncycastle.asn1.pkcs.CertBag;
import org.bouncycastle.asn1.pkcs.ContentInfo;
import org.bouncycastle.asn1.pkcs.EncryptedData;
import org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.MacData;
import org.bouncycastle.asn1.pkcs.PBES2Parameters;
import org.bouncycastle.asn1.pkcs.PBKDF2Params;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.Pfx;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.SafeBag;
import org.bouncycastle.asn1.util.ASN1Dump;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.cms.CMSEnvelopedGenerator;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.PKCS12StoreParameter;
import org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;
import org.bouncycastle.jcajce.spec.PBKDF2KeySpec;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.BCKeyStore;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.JDKPKCS12StoreParameter;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Properties;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

public class PKCS12KeyStoreSpi extends KeyStoreSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers, BCKeyStore {
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    static final int KEY_SECRET = 2;
    private static final int MIN_ITERATIONS = 51200;
    static final int NULL = 0;
    static final String PKCS12_MAX_IT_COUNT_PROPERTY = "org.bouncycastle.pkcs12.max_it_count";
    private static final int SALT_SIZE = 20;
    static final int SEALED = 4;
    static final int SECRET = 3;
    private static final DefaultSecretKeyProvider keySizeProvider = new DefaultSecretKeyProvider();
    private ASN1ObjectIdentifier certAlgorithm;
    private CertificateFactory certFact;
    private IgnoresCaseHashtable certs = new IgnoresCaseHashtable();
    private Hashtable chainCerts = new Hashtable();
    private final JcaJceHelper helper = new BCJcaJceHelper();
    private int itCount = ShareConstants.MD5_FILE_BUF_LENGTH;
    private ASN1ObjectIdentifier keyAlgorithm;
    private Hashtable keyCerts = new Hashtable();
    private IgnoresCaseHashtable keys = new IgnoresCaseHashtable();
    private Hashtable localIds = new Hashtable();
    private AlgorithmIdentifier macAlgorithm = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE);
    protected SecureRandom random = CryptoServicesRegistrar.getSecureRandom();
    private int saltLength = 20;

    private class CertId {
        byte[] id;

        CertId(PublicKey publicKey) {
            this.id = PKCS12KeyStoreSpi.this.createSubjectKeyId(publicKey).getKeyIdentifier();
        }

        CertId(byte[] bArr) {
            this.id = bArr;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CertId)) {
                return false;
            }
            return Arrays.areEqual(this.id, ((CertId) obj).id);
        }

        public int hashCode() {
            return Arrays.hashCode(this.id);
        }
    }

    private static class DefaultSecretKeyProvider {
        private final Map KEY_SIZES;

        DefaultSecretKeyProvider() {
            Map hashMap = new HashMap();
            hashMap.put(new ASN1ObjectIdentifier(CMSEnvelopedGenerator.CAST5_CBC), Integers.valueOf(128));
            hashMap.put(PKCSObjectIdentifiers.des_EDE3_CBC, Integers.valueOf(192));
            hashMap.put(NISTObjectIdentifiers.id_aes128_CBC, Integers.valueOf(128));
            hashMap.put(NISTObjectIdentifiers.id_aes192_CBC, Integers.valueOf(192));
            hashMap.put(NISTObjectIdentifiers.id_aes256_CBC, Integers.valueOf(256));
            hashMap.put(NTTObjectIdentifiers.id_camellia128_cbc, Integers.valueOf(128));
            hashMap.put(NTTObjectIdentifiers.id_camellia192_cbc, Integers.valueOf(192));
            hashMap.put(NTTObjectIdentifiers.id_camellia256_cbc, Integers.valueOf(256));
            hashMap.put(CryptoProObjectIdentifiers.gostR28147_gcfb, Integers.valueOf(256));
            this.KEY_SIZES = Collections.unmodifiableMap(hashMap);
        }

        public int getKeySize(AlgorithmIdentifier algorithmIdentifier) {
            Integer num = (Integer) this.KEY_SIZES.get(algorithmIdentifier.getAlgorithm());
            return num != null ? num.intValue() : -1;
        }
    }

    private static class IgnoresCaseHashtable {
        private Hashtable keys;
        private Hashtable orig;

        private IgnoresCaseHashtable() {
            this.orig = new Hashtable();
            this.keys = new Hashtable();
        }

        public Enumeration elements() {
            return this.orig.elements();
        }

        public Object get(String str) {
            str = (String) this.keys.get(str == null ? null : Strings.toLowerCase(str));
            return str == null ? null : this.orig.get(str);
        }

        public Enumeration keys() {
            return this.orig.keys();
        }

        public void put(String str, Object obj) {
            Object toLowerCase = str == null ? null : Strings.toLowerCase(str);
            String str2 = (String) this.keys.get(toLowerCase);
            if (str2 != null) {
                this.orig.remove(str2);
            }
            this.keys.put(toLowerCase, str);
            this.orig.put(str, obj);
        }

        public Object remove(String str) {
            str = (String) this.keys.remove(str == null ? null : Strings.toLowerCase(str));
            return str == null ? null : this.orig.remove(str);
        }

        public int size() {
            return this.orig.size();
        }
    }

    public PKCS12KeyStoreSpi(JcaJceHelper jcaJceHelper, ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1ObjectIdentifier aSN1ObjectIdentifier2) {
        this.keyAlgorithm = aSN1ObjectIdentifier;
        this.certAlgorithm = aSN1ObjectIdentifier2;
        try {
            this.certFact = jcaJceHelper.createCertificateFactory("X.509");
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("can't create cert factory - ");
            stringBuilder.append(e.toString());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    private byte[] calculatePbeMac(ASN1ObjectIdentifier aSN1ObjectIdentifier, byte[] bArr, int i, char[] cArr, boolean z, byte[] bArr2) throws Exception {
        AlgorithmParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i);
        Mac createMac = this.helper.createMac(aSN1ObjectIdentifier.getId());
        createMac.init(new PKCS12Key(cArr, z), pBEParameterSpec);
        createMac.update(bArr2);
        return createMac.doFinal();
    }

    private Cipher createCipher(int i, char[] cArr, AlgorithmIdentifier algorithmIdentifier) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, NoSuchProviderException {
        Key generateSecret;
        AlgorithmParameterSpec ivParameterSpec;
        PBES2Parameters instance = PBES2Parameters.getInstance(algorithmIdentifier.getParameters());
        PBKDF2Params instance2 = PBKDF2Params.getInstance(instance.getKeyDerivationFunc().getParameters());
        AlgorithmIdentifier instance3 = AlgorithmIdentifier.getInstance(instance.getEncryptionScheme());
        SecretKeyFactory createSecretKeyFactory = this.helper.createSecretKeyFactory(instance.getKeyDerivationFunc().getAlgorithm().getId());
        if (instance2.isDefaultPrf()) {
            generateSecret = createSecretKeyFactory.generateSecret(new PBEKeySpec(cArr, instance2.getSalt(), validateIterationCount(instance2.getIterationCount()), keySizeProvider.getKeySize(instance3)));
        } else {
            generateSecret = createSecretKeyFactory.generateSecret(new PBKDF2KeySpec(cArr, instance2.getSalt(), validateIterationCount(instance2.getIterationCount()), keySizeProvider.getKeySize(instance3), instance2.getPrf()));
        }
        Cipher instance4 = Cipher.getInstance(instance.getEncryptionScheme().getAlgorithm().getId());
        ASN1Encodable parameters = instance.getEncryptionScheme().getParameters();
        if (parameters instanceof ASN1OctetString) {
            ivParameterSpec = new IvParameterSpec(ASN1OctetString.getInstance(parameters).getOctets());
        } else {
            GOST28147Parameters instance5 = GOST28147Parameters.getInstance(parameters);
            ivParameterSpec = new GOST28147ParameterSpec(instance5.getEncryptionParamSet(), instance5.getIV());
        }
        instance4.init(i, generateSecret, ivParameterSpec);
        return instance4;
    }

    private SafeBag createSafeBag(String str, Certificate certificate) throws CertificateEncodingException {
        CertBag certBag = new CertBag(PKCSObjectIdentifiers.x509Certificate, new DEROctetString(certificate.getEncoded()));
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        Object obj = null;
        if (certificate instanceof PKCS12BagAttributeCarrier) {
            PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) certificate;
            DERBMPString dERBMPString = (DERBMPString) pKCS12BagAttributeCarrier.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
            if ((dERBMPString == null || !dERBMPString.getString().equals(str)) && str != null) {
                pKCS12BagAttributeCarrier.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName, new DERBMPString(str));
            }
            Enumeration bagAttributeKeys = pKCS12BagAttributeCarrier.getBagAttributeKeys();
            while (bagAttributeKeys.hasMoreElements()) {
                ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) bagAttributeKeys.nextElement();
                if (!aSN1ObjectIdentifier.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                    ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                    aSN1EncodableVector2.add(aSN1ObjectIdentifier);
                    aSN1EncodableVector2.add(new DERSet(pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier)));
                    aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector2));
                    obj = 1;
                }
            }
        }
        if (obj == null) {
            ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector();
            aSN1EncodableVector3.add(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
            aSN1EncodableVector3.add(new DERSet(new DERBMPString(str)));
            aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector3));
        }
        return new SafeBag(PKCSObjectIdentifiers.certBag, certBag.toASN1Primitive(), new DERSet(aSN1EncodableVector));
    }

    private org.bouncycastle.asn1.x509.SubjectKeyIdentifier createSubjectKeyId(java.security.PublicKey r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r2 = r2.getEncoded();	 Catch:{ Exception -> 0x0012 }
        r2 = org.bouncycastle.asn1.x509.SubjectPublicKeyInfo.getInstance(r2);	 Catch:{ Exception -> 0x0012 }
        r0 = new org.bouncycastle.asn1.x509.SubjectKeyIdentifier;	 Catch:{ Exception -> 0x0012 }
        r2 = getDigest(r2);	 Catch:{ Exception -> 0x0012 }
        r0.<init>(r2);	 Catch:{ Exception -> 0x0012 }
        return r0;
    L_0x0012:
        r2 = new java.lang.RuntimeException;
        r0 = "error creating key";
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.createSubjectKeyId(java.security.PublicKey):org.bouncycastle.asn1.x509.SubjectKeyIdentifier");
    }

    private void doStore(OutputStream outputStream, char[] cArr, boolean z) throws IOException {
        ASN1EncodableVector aSN1EncodableVector;
        Enumeration bagAttributeKeys;
        String str;
        Certificate engineGetCertificate;
        String str2;
        OutputStream outputStream2 = outputStream;
        char[] cArr2 = cArr;
        int size = this.keys.size();
        String str3 = ASN1Encoding.BER;
        String str4 = "Error encoding certificate: ";
        String str5 = ASN1Encoding.DER;
        if (size == 0) {
            if (cArr2 == null) {
                Enumeration keys = r8.certs.keys();
                aSN1EncodableVector = new ASN1EncodableVector();
                while (keys.hasMoreElements()) {
                    try {
                        String str6 = (String) keys.nextElement();
                        aSN1EncodableVector.add(createSafeBag(str6, (Certificate) r8.certs.get(str6)));
                    } catch (CertificateEncodingException e) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str4);
                        stringBuilder.append(e.toString());
                        throw new IOException(stringBuilder.toString());
                    }
                }
                ASN1ObjectIdentifier aSN1ObjectIdentifier = PKCSObjectIdentifiers.data;
                ASN1Encodable contentInfo;
                if (z) {
                    ASN1Encodable dEROctetString = new DEROctetString(new DERSequence(aSN1EncodableVector).getEncoded());
                    contentInfo = new ContentInfo(aSN1ObjectIdentifier, dEROctetString);
                    new Pfx(new ContentInfo(PKCSObjectIdentifiers.data, new DEROctetString(new DERSequence(contentInfo).getEncoded())), null).encodeTo(outputStream2, str5);
                } else {
                    contentInfo = new ContentInfo(aSN1ObjectIdentifier, new BEROctetString(new BERSequence(aSN1EncodableVector).getEncoded()));
                    new Pfx(new ContentInfo(PKCSObjectIdentifiers.data, new BEROctetString(new BERSequence(contentInfo).getEncoded())), null).encodeTo(outputStream2, str3);
                }
                return;
            }
        } else if (cArr2 == null) {
            throw new NullPointerException("no password supplied for PKCS#12 KeyStore");
        }
        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
        Enumeration keys2 = r8.keys.keys();
        while (keys2.hasMoreElements()) {
            Object obj;
            byte[] bArr = new byte[20];
            r8.random.nextBytes(bArr);
            String str7 = (String) keys2.nextElement();
            PrivateKey privateKey = (PrivateKey) r8.keys.get(str7);
            PKCS12PBEParams pKCS12PBEParams = new PKCS12PBEParams(bArr, MIN_ITERATIONS);
            EncryptedPrivateKeyInfo encryptedPrivateKeyInfo = new EncryptedPrivateKeyInfo(new AlgorithmIdentifier(r8.keyAlgorithm, pKCS12PBEParams.toASN1Primitive()), wrapKey(r8.keyAlgorithm.getId(), privateKey, pKCS12PBEParams, cArr2));
            ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector();
            if (privateKey instanceof PKCS12BagAttributeCarrier) {
                PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) privateKey;
                DERBMPString dERBMPString = (DERBMPString) pKCS12BagAttributeCarrier.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                if (dERBMPString == null || !dERBMPString.getString().equals(str7)) {
                    pKCS12BagAttributeCarrier.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName, new DERBMPString(str7));
                }
                if (pKCS12BagAttributeCarrier.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_localKeyId) == null) {
                    pKCS12BagAttributeCarrier.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_localKeyId, createSubjectKeyId(engineGetCertificate(str7).getPublicKey()));
                }
                bagAttributeKeys = pKCS12BagAttributeCarrier.getBagAttributeKeys();
                obj = null;
                while (bagAttributeKeys.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) bagAttributeKeys.nextElement();
                    ASN1EncodableVector aSN1EncodableVector4 = new ASN1EncodableVector();
                    aSN1EncodableVector4.add(aSN1ObjectIdentifier2);
                    aSN1EncodableVector4.add(new DERSet(pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier2)));
                    aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector4));
                    obj = 1;
                }
            } else {
                obj = null;
            }
            if (obj == null) {
                ASN1EncodableVector aSN1EncodableVector5 = new ASN1EncodableVector();
                Certificate engineGetCertificate2 = engineGetCertificate(str7);
                aSN1EncodableVector5.add(PKCSObjectIdentifiers.pkcs_9_at_localKeyId);
                aSN1EncodableVector5.add(new DERSet(createSubjectKeyId(engineGetCertificate2.getPublicKey())));
                aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector5));
                aSN1EncodableVector5 = new ASN1EncodableVector();
                aSN1EncodableVector5.add(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                aSN1EncodableVector5.add(new DERSet(new DERBMPString(str7)));
                aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector5));
            }
            aSN1EncodableVector2.add(new SafeBag(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag, encryptedPrivateKeyInfo.toASN1Primitive(), new DERSet(aSN1EncodableVector3)));
        }
        ASN1Encodable bEROctetString = new BEROctetString(new DERSequence(aSN1EncodableVector2).getEncoded(str5));
        byte[] bArr2 = new byte[20];
        r8.random.nextBytes(bArr2);
        aSN1EncodableVector = new ASN1EncodableVector();
        AlgorithmIdentifier algorithmIdentifier = new AlgorithmIdentifier(r8.certAlgorithm, new PKCS12PBEParams(bArr2, MIN_ITERATIONS).toASN1Primitive());
        Hashtable hashtable = new Hashtable();
        Enumeration keys3 = r8.keys.keys();
        while (keys3.hasMoreElements()) {
            try {
                Object obj2;
                ASN1EncodableVector aSN1EncodableVector6;
                str = (String) keys3.nextElement();
                engineGetCertificate = engineGetCertificate(str);
                Enumeration enumeration = keys3;
                CertBag certBag = new CertBag(PKCSObjectIdentifiers.x509Certificate, new DEROctetString(engineGetCertificate.getEncoded()));
                aSN1EncodableVector3 = new ASN1EncodableVector();
                if (engineGetCertificate instanceof PKCS12BagAttributeCarrier) {
                    PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) engineGetCertificate;
                    DERBMPString dERBMPString2 = (DERBMPString) pKCS12BagAttributeCarrier2.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                    if (dERBMPString2 == null || !dERBMPString2.getString().equals(str)) {
                        pKCS12BagAttributeCarrier2.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_friendlyName, new DERBMPString(str));
                    }
                    if (pKCS12BagAttributeCarrier2.getBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_localKeyId) == null) {
                        pKCS12BagAttributeCarrier2.setBagAttribute(PKCSObjectIdentifiers.pkcs_9_at_localKeyId, createSubjectKeyId(engineGetCertificate.getPublicKey()));
                    }
                    Enumeration bagAttributeKeys2 = pKCS12BagAttributeCarrier2.getBagAttributeKeys();
                    obj2 = null;
                    while (bagAttributeKeys2.hasMoreElements()) {
                        ASN1ObjectIdentifier aSN1ObjectIdentifier3 = (ASN1ObjectIdentifier) bagAttributeKeys2.nextElement();
                        Enumeration enumeration2 = bagAttributeKeys2;
                        aSN1EncodableVector6 = new ASN1EncodableVector();
                        aSN1EncodableVector6.add(aSN1ObjectIdentifier3);
                        str2 = str3;
                        aSN1EncodableVector6.add(new DERSet(pKCS12BagAttributeCarrier2.getBagAttribute(aSN1ObjectIdentifier3)));
                        aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector6));
                        bagAttributeKeys2 = enumeration2;
                        str3 = str2;
                        obj2 = 1;
                    }
                    str2 = str3;
                } else {
                    str2 = str3;
                    obj2 = null;
                }
                if (obj2 == null) {
                    aSN1EncodableVector6 = new ASN1EncodableVector();
                    aSN1EncodableVector6.add(PKCSObjectIdentifiers.pkcs_9_at_localKeyId);
                    aSN1EncodableVector6.add(new DERSet(createSubjectKeyId(engineGetCertificate.getPublicKey())));
                    aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector6));
                    aSN1EncodableVector6 = new ASN1EncodableVector();
                    aSN1EncodableVector6.add(PKCSObjectIdentifiers.pkcs_9_at_friendlyName);
                    aSN1EncodableVector6.add(new DERSet(new DERBMPString(str)));
                    aSN1EncodableVector3.add(new DERSequence(aSN1EncodableVector6));
                }
                aSN1EncodableVector.add(new SafeBag(PKCSObjectIdentifiers.certBag, certBag.toASN1Primitive(), new DERSet(aSN1EncodableVector3)));
                hashtable.put(engineGetCertificate, engineGetCertificate);
                cArr2 = cArr;
                keys3 = enumeration;
                str3 = str2;
            } catch (CertificateEncodingException e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str4);
                stringBuilder.append(e2.toString());
                throw new IOException(stringBuilder.toString());
            }
        }
        str2 = str3;
        keys3 = r8.certs.keys();
        while (keys3.hasMoreElements()) {
            try {
                str = (String) keys3.nextElement();
                engineGetCertificate = (Certificate) r8.certs.get(str);
                if (r8.keys.get(str) == null) {
                    aSN1EncodableVector.add(createSafeBag(str, engineGetCertificate));
                    hashtable.put(engineGetCertificate, engineGetCertificate);
                }
            } catch (CertificateEncodingException e22) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str4);
                stringBuilder.append(e22.toString());
                throw new IOException(stringBuilder.toString());
            }
        }
        Set usedCertificateSet = getUsedCertificateSet();
        bagAttributeKeys = r8.chainCerts.keys();
        while (bagAttributeKeys.hasMoreElements()) {
            try {
                engineGetCertificate = (Certificate) r8.chainCerts.get((CertId) bagAttributeKeys.nextElement());
                if (usedCertificateSet.contains(engineGetCertificate)) {
                    if (hashtable.get(engineGetCertificate) == null) {
                        Hashtable hashtable2;
                        CertBag certBag2 = new CertBag(PKCSObjectIdentifiers.x509Certificate, new DEROctetString(engineGetCertificate.getEncoded()));
                        ASN1EncodableVector aSN1EncodableVector7 = new ASN1EncodableVector();
                        if (engineGetCertificate instanceof PKCS12BagAttributeCarrier) {
                            PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) engineGetCertificate;
                            Enumeration bagAttributeKeys3 = pKCS12BagAttributeCarrier3.getBagAttributeKeys();
                            while (bagAttributeKeys3.hasMoreElements()) {
                                ASN1ObjectIdentifier aSN1ObjectIdentifier4 = (ASN1ObjectIdentifier) bagAttributeKeys3.nextElement();
                                if (!aSN1ObjectIdentifier4.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                    aSN1EncodableVector4 = new ASN1EncodableVector();
                                    aSN1EncodableVector4.add(aSN1ObjectIdentifier4);
                                    hashtable2 = hashtable;
                                    aSN1EncodableVector4.add(new DERSet(pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier4)));
                                    aSN1EncodableVector7.add(new DERSequence(aSN1EncodableVector4));
                                    hashtable = hashtable2;
                                }
                            }
                        }
                        hashtable2 = hashtable;
                        aSN1EncodableVector.add(new SafeBag(PKCSObjectIdentifiers.certBag, certBag2.toASN1Primitive(), new DERSet(aSN1EncodableVector7)));
                        hashtable = hashtable2;
                    }
                }
            } catch (CertificateEncodingException e222) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str4);
                stringBuilder.append(e222.toString());
                throw new IOException(stringBuilder.toString());
            }
        }
        EncryptedData encryptedData = new EncryptedData(PKCSObjectIdentifiers.data, algorithmIdentifier, new BEROctetString(cryptData(true, algorithmIdentifier, cArr, false, new DERSequence(aSN1EncodableVector).getEncoded(str5))));
        ContentInfo contentInfo2 = new ContentInfo(PKCSObjectIdentifiers.data, new BEROctetString(new AuthenticatedSafe(new ContentInfo[]{new ContentInfo(PKCSObjectIdentifiers.data, bEROctetString), new ContentInfo(PKCSObjectIdentifiers.encryptedData, encryptedData.toASN1Primitive())}).getEncoded(z ? str5 : str2)));
        byte[] bArr3 = new byte[r8.saltLength];
        r8.random.nextBytes(bArr3);
        try {
            ASN1Object pfx = new Pfx(contentInfo2, new MacData(new DigestInfo(r8.macAlgorithm, calculatePbeMac(r8.macAlgorithm.getAlgorithm(), bArr3, r8.itCount, cArr, false, ((ASN1OctetString) contentInfo2.getContent()).getOctets())), bArr3, r8.itCount));
            if (!z) {
                str5 = str2;
            }
            pfx.encodeTo(outputStream2, str5);
        } catch (Exception e3) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("error constructing MAC: ");
            stringBuilder2.append(e3.toString());
            throw new IOException(stringBuilder2.toString());
        }
    }

    private static byte[] getDigest(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        Digest createSHA1 = DigestFactory.createSHA1();
        byte[] bArr = new byte[createSHA1.getDigestSize()];
        byte[] bytes = subjectPublicKeyInfo.getPublicKeyData().getBytes();
        createSHA1.update(bytes, 0, bytes.length);
        createSHA1.doFinal(bArr, 0);
        return bArr;
    }

    private Set getUsedCertificateSet() {
        Set hashSet = new HashSet();
        Enumeration keys = this.keys.keys();
        while (keys.hasMoreElements()) {
            Certificate[] engineGetCertificateChain = engineGetCertificateChain((String) keys.nextElement());
            for (int i = 0; i != engineGetCertificateChain.length; i++) {
                hashSet.add(engineGetCertificateChain[i]);
            }
        }
        keys = this.certs.keys();
        while (keys.hasMoreElements()) {
            hashSet.add(engineGetCertificate((String) keys.nextElement()));
        }
        return hashSet;
    }

    private int validateIterationCount(BigInteger bigInteger) {
        int intValue = bigInteger.intValue();
        if (intValue >= 0) {
            BigInteger asBigInteger = Properties.asBigInteger(PKCS12_MAX_IT_COUNT_PROPERTY);
            if (asBigInteger != null) {
                if (asBigInteger.intValue() < intValue) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("iteration count ");
                    stringBuilder.append(intValue);
                    stringBuilder.append(" greater than ");
                    stringBuilder.append(asBigInteger.intValue());
                    throw new IllegalStateException(stringBuilder.toString());
                }
            }
            return intValue;
        }
        throw new IllegalStateException("negative iteration count found");
    }

    protected byte[] cryptData(boolean z, AlgorithmIdentifier algorithmIdentifier, char[] cArr, boolean z2, byte[] bArr) throws IOException {
        StringBuilder stringBuilder;
        ASN1Primitive algorithm = algorithmIdentifier.getAlgorithm();
        int i = z ? 1 : 2;
        String str = "exception decrypting data - ";
        if (algorithm.on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
            PKCS12PBEParams instance = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
            try {
                AlgorithmParameterSpec pBEParameterSpec = new PBEParameterSpec(instance.getIV(), instance.getIterations().intValue());
                Key pKCS12Key = new PKCS12Key(cArr, z2);
                Cipher createCipher = this.helper.createCipher(algorithm.getId());
                createCipher.init(i, pKCS12Key, pBEParameterSpec);
                return createCipher.doFinal(bArr);
            } catch (Exception e) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(e.toString());
                throw new IOException(stringBuilder.toString());
            }
        } else if (algorithm.equals(PKCSObjectIdentifiers.id_PBES2)) {
            try {
                return createCipher(i, cArr, algorithmIdentifier).doFinal(bArr);
            } catch (Exception e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(e2.toString());
                throw new IOException(stringBuilder.toString());
            }
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("unknown PBE algorithm: ");
            stringBuilder2.append(algorithm);
            throw new IOException(stringBuilder2.toString());
        }
    }

    public Enumeration engineAliases() {
        Hashtable hashtable = new Hashtable();
        Enumeration keys = this.certs.keys();
        while (keys.hasMoreElements()) {
            hashtable.put(keys.nextElement(), "cert");
        }
        keys = this.keys.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.keys();
    }

    public boolean engineContainsAlias(String str) {
        if (this.certs.get(str) == null) {
            if (this.keys.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    public void engineDeleteEntry(String str) throws KeyStoreException {
        Key key = (Key) this.keys.remove(str);
        Certificate certificate = (Certificate) this.certs.remove(str);
        if (certificate != null) {
            this.chainCerts.remove(new CertId(certificate.getPublicKey()));
        }
        if (key != null) {
            str = (String) this.localIds.remove(str);
            if (str != null) {
                certificate = (Certificate) this.keyCerts.remove(str);
            }
            if (certificate != null) {
                this.chainCerts.remove(new CertId(certificate.getPublicKey()));
            }
        }
    }

    public Certificate engineGetCertificate(String str) {
        if (str != null) {
            Certificate certificate = (Certificate) this.certs.get(str);
            if (certificate != null) {
                return certificate;
            }
            String str2 = (String) this.localIds.get(str);
            return (Certificate) (str2 != null ? this.keyCerts.get(str2) : this.keyCerts.get(str));
        }
        throw new IllegalArgumentException("null alias passed to getCertificate.");
    }

    public String engineGetCertificateAlias(Certificate certificate) {
        Enumeration elements = this.certs.elements();
        Enumeration keys = this.certs.keys();
        while (elements.hasMoreElements()) {
            String str = (String) keys.nextElement();
            if (((Certificate) elements.nextElement()).equals(certificate)) {
                return str;
            }
        }
        elements = this.keyCerts.elements();
        keys = this.keyCerts.keys();
        while (elements.hasMoreElements()) {
            str = (String) keys.nextElement();
            if (((Certificate) elements.nextElement()).equals(certificate)) {
                return str;
            }
        }
        return null;
    }

    public java.security.cert.Certificate[] engineGetCertificateChain(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.engineGetCertificateChain(java.lang.String):java.security.cert.Certificate[]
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
        if (r9 == 0) goto L_0x00aa;
        r0 = r8.engineIsKeyEntry(r9);
        r1 = 0;
        if (r0 != 0) goto L_0x000a;
        return r1;
        r9 = r8.engineGetCertificate(r9);
        if (r9 == 0) goto L_0x00a9;
        r0 = new java.util.Vector;
        r0.<init>();
        if (r9 == 0) goto L_0x0093;
        r2 = r9;
        r2 = (java.security.cert.X509Certificate) r2;
        r3 = org.bouncycastle.asn1.x509.Extension.authorityKeyIdentifier;
        r3 = r3.getId();
        r3 = r2.getExtensionValue(r3);
        if (r3 == 0) goto L_0x0046;
        r3 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r3);
        r3 = r3.getOctets();
        r3 = org.bouncycastle.asn1.x509.AuthorityKeyIdentifier.getInstance(r3);
        r3 = r3.getKeyIdentifier();
        if (r3 == 0) goto L_0x0046;
        r4 = r8.chainCerts;
        r5 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId;
        r5.<init>(r3);
        r3 = r4.get(r5);
        r3 = (java.security.cert.Certificate) r3;
        goto L_0x0047;
        r3 = r1;
        if (r3 != 0) goto L_0x0084;
        r4 = r2.getIssuerDN();
        r5 = r2.getSubjectDN();
        r5 = r4.equals(r5);
        if (r5 != 0) goto L_0x0084;
        r5 = r8.chainCerts;
        r5 = r5.keys();
        r6 = r5.hasMoreElements();
        if (r6 == 0) goto L_0x0084;
        r6 = r8.chainCerts;
        r7 = r5.nextElement();
        r6 = r6.get(r7);
        r6 = (java.security.cert.X509Certificate) r6;
        r7 = r6.getSubjectDN();
        r7 = r7.equals(r4);
        if (r7 == 0) goto L_0x005d;
        r7 = r6.getPublicKey();
        r2.verify(r7);
        r3 = r6;
        goto L_0x0084;
        goto L_0x005d;
        r2 = r0.contains(r9);
        if (r2 == 0) goto L_0x008c;
        r9 = r1;
        goto L_0x0015;
        r0.addElement(r9);
        if (r3 == r9) goto L_0x008a;
        r9 = r3;
        goto L_0x0015;
        r9 = r0.size();
        r9 = new java.security.cert.Certificate[r9];
        r1 = 0;
        r2 = r9.length;
        if (r1 == r2) goto L_0x00a8;
        r2 = r0.elementAt(r1);
        r2 = (java.security.cert.Certificate) r2;
        r9[r1] = r2;
        r1 = r1 + 1;
        goto L_0x009a;
        return r9;
        return r1;
        r9 = new java.lang.IllegalArgumentException;
        r0 = "null alias passed to getCertificateChain.";
        r9.<init>(r0);
        goto L_0x00b3;
        throw r9;
        goto L_0x00b2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.engineGetCertificateChain(java.lang.String):java.security.cert.Certificate[]");
    }

    public Date engineGetCreationDate(String str) {
        if (str != null) {
            return (this.keys.get(str) == null && this.certs.get(str) == null) ? null : new Date();
        } else {
            throw new NullPointerException("alias == null");
        }
    }

    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        if (str != null) {
            return (Key) this.keys.get(str);
        }
        throw new IllegalArgumentException("null alias passed to getKey.");
    }

    public boolean engineIsCertificateEntry(String str) {
        return this.certs.get(str) != null && this.keys.get(str) == null;
    }

    public boolean engineIsKeyEntry(String str) {
        return this.keys.get(str) != null;
    }

    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        PKCS12KeyStoreSpi pKCS12KeyStoreSpi = this;
        InputStream inputStream2 = inputStream;
        char[] cArr2 = cArr;
        if (inputStream2 != null) {
            InputStream bufferedInputStream = new BufferedInputStream(inputStream2);
            bufferedInputStream.mark(10);
            if (bufferedInputStream.read() == 48) {
                bufferedInputStream.reset();
                try {
                    String str;
                    String str2;
                    boolean z;
                    AnonymousClass1 anonymousClass1;
                    String str3;
                    Object obj;
                    ContentInfo[] contentInfo;
                    int i;
                    ASN1Sequence instance;
                    int i2;
                    SafeBag instance2;
                    EncryptedPrivateKeyInfo instance3;
                    PrivateKey unwrapKey;
                    Enumeration objects;
                    Object obj2;
                    ASN1OctetString aSN1OctetString;
                    ASN1Sequence aSN1Sequence;
                    ASN1ObjectIdentifier aSN1ObjectIdentifier;
                    ASN1Set aSN1Set;
                    ASN1Encodable aSN1Encodable;
                    PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier;
                    ASN1Encodable bagAttribute;
                    String str4;
                    PrintStream printStream;
                    StringBuilder stringBuilder;
                    boolean z2;
                    PrintStream printStream2;
                    StringBuilder stringBuilder2;
                    String str5;
                    EncryptedData instance4;
                    ASN1Sequence aSN1Sequence2;
                    PrivateKey privateKey;
                    PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier2;
                    ASN1OctetString aSN1OctetString2;
                    ASN1Sequence instance5;
                    ASN1Primitive instance6;
                    ASN1Set instance7;
                    ASN1Primitive aSN1Primitive;
                    String str6;
                    PKCS12BagAttributeCarrier pKCS12BagAttributeCarrier3;
                    ASN1OctetString aSN1OctetString3;
                    Object obj3;
                    ASN1Sequence aSN1Sequence3;
                    ASN1ObjectIdentifier aSN1ObjectIdentifier2;
                    ASN1Set aSN1Set2;
                    ASN1Encodable aSN1Encodable2;
                    ASN1Encodable bagAttribute2;
                    String string;
                    int i3;
                    SafeBag safeBag;
                    CertBag instance8;
                    Certificate generateCertificate;
                    Enumeration objects2;
                    ASN1Sequence instance9;
                    ASN1Primitive instance10;
                    ASN1Set instance11;
                    ASN1Primitive aSN1Primitive2;
                    ASN1Encodable bagAttribute3;
                    IgnoresCaseHashtable ignoresCaseHashtable;
                    Pfx instance12 = Pfx.getInstance(new ASN1InputStream(bufferedInputStream).readObject());
                    ContentInfo authSafe = instance12.getAuthSafe();
                    Vector vector = new Vector();
                    int i4 = 1;
                    int i5 = 0;
                    if (instance12.getMacData() != null) {
                        if (cArr2 != null) {
                            MacData macData = instance12.getMacData();
                            DigestInfo mac = macData.getMac();
                            pKCS12KeyStoreSpi.macAlgorithm = mac.getAlgorithmId();
                            byte[] salt = macData.getSalt();
                            pKCS12KeyStoreSpi.itCount = validateIterationCount(macData.getIterationCount());
                            pKCS12KeyStoreSpi.saltLength = salt.length;
                            byte[] octets = ((ASN1OctetString) authSafe.getContent()).getOctets();
                            try {
                                byte[] calculatePbeMac = calculatePbeMac(pKCS12KeyStoreSpi.macAlgorithm.getAlgorithm(), salt, pKCS12KeyStoreSpi.itCount, cArr, false, octets);
                                byte[] digest = mac.getDigest();
                                if (!Arrays.constantTimeAreEqual(calculatePbeMac, digest)) {
                                    str = "PKCS12 key store mac invalid - wrong password or corrupted file.";
                                    if (cArr2.length <= 0) {
                                        byte[] bArr = salt;
                                        str2 = str;
                                        if (Arrays.constantTimeAreEqual(calculatePbeMac(pKCS12KeyStoreSpi.macAlgorithm.getAlgorithm(), bArr, pKCS12KeyStoreSpi.itCount, cArr, true, octets), digest)) {
                                            z = true;
                                            anonymousClass1 = null;
                                            pKCS12KeyStoreSpi.keys = new IgnoresCaseHashtable();
                                            pKCS12KeyStoreSpi.localIds = new Hashtable();
                                            str3 = "unmarked";
                                            str2 = "attempt to add existing attribute with different value";
                                            if (authSafe.getContentType().equals(PKCSObjectIdentifiers.data)) {
                                                obj = null;
                                            } else {
                                                contentInfo = AuthenticatedSafe.getInstance(ASN1OctetString.getInstance(authSafe.getContent()).getOctets()).getContentInfo();
                                                i = 0;
                                                obj = null;
                                                while (i != contentInfo.length) {
                                                    if (contentInfo[i].getContentType().equals(PKCSObjectIdentifiers.data)) {
                                                        instance = ASN1Sequence.getInstance(ASN1OctetString.getInstance(contentInfo[i].getContent()).getOctets());
                                                        i2 = 0;
                                                        while (i2 != instance.size()) {
                                                            instance2 = SafeBag.getInstance(instance.getObjectAt(i2));
                                                            if (instance2.getBagId().equals(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag)) {
                                                                instance3 = EncryptedPrivateKeyInfo.getInstance(instance2.getBagValue());
                                                                unwrapKey = unwrapKey(instance3.getEncryptionAlgorithm(), instance3.getEncryptedData(), cArr2, z);
                                                                if (instance2.getBagAttributes() == null) {
                                                                    objects = instance2.getBagAttributes().getObjects();
                                                                    obj2 = anonymousClass1;
                                                                    aSN1OctetString = obj2;
                                                                    while (objects.hasMoreElements()) {
                                                                        aSN1Sequence = (ASN1Sequence) objects.nextElement();
                                                                        aSN1ObjectIdentifier = (ASN1ObjectIdentifier) aSN1Sequence.getObjectAt(i5);
                                                                        aSN1Set = (ASN1Set) aSN1Sequence.getObjectAt(i4);
                                                                        if (aSN1Set.size() <= 0) {
                                                                            aSN1Encodable = (ASN1Primitive) aSN1Set.getObjectAt(0);
                                                                            if (unwrapKey instanceof PKCS12BagAttributeCarrier) {
                                                                                pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) unwrapKey;
                                                                                bagAttribute = pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier);
                                                                                if (bagAttribute != null) {
                                                                                    pKCS12BagAttributeCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Encodable);
                                                                                } else if (bagAttribute.toASN1Primitive().equals((ASN1Primitive) aSN1Encodable)) {
                                                                                    throw new IOException(str2);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            aSN1Encodable = null;
                                                                        }
                                                                        if (aSN1ObjectIdentifier.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName)) {
                                                                            obj2 = ((DERBMPString) aSN1Encodable).getString();
                                                                            pKCS12KeyStoreSpi.keys.put(obj2, unwrapKey);
                                                                        } else if (aSN1ObjectIdentifier.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                                                            aSN1OctetString = (ASN1OctetString) aSN1Encodable;
                                                                        }
                                                                        i4 = 1;
                                                                        i5 = 0;
                                                                    }
                                                                } else {
                                                                    obj2 = null;
                                                                    aSN1OctetString = null;
                                                                }
                                                                if (aSN1OctetString == null) {
                                                                    str4 = new String(Hex.encode(aSN1OctetString.getOctets()));
                                                                    if (obj2 != null) {
                                                                        pKCS12KeyStoreSpi.keys.put(str4, unwrapKey);
                                                                    } else {
                                                                        pKCS12KeyStoreSpi.localIds.put(obj2, str4);
                                                                    }
                                                                } else {
                                                                    pKCS12KeyStoreSpi.keys.put(str3, unwrapKey);
                                                                    obj = 1;
                                                                }
                                                            } else if (instance2.getBagId().equals(PKCSObjectIdentifiers.certBag)) {
                                                                printStream = System.out;
                                                                stringBuilder = new StringBuilder();
                                                                stringBuilder.append("extra in data ");
                                                                stringBuilder.append(instance2.getBagId());
                                                                printStream.println(stringBuilder.toString());
                                                                System.out.println(ASN1Dump.dumpAsString(instance2));
                                                            } else {
                                                                vector.addElement(instance2);
                                                            }
                                                            i2++;
                                                            anonymousClass1 = null;
                                                            i4 = 1;
                                                            i5 = 0;
                                                        }
                                                        z2 = z;
                                                        i5 = i;
                                                    } else if (contentInfo[i].getContentType().equals(PKCSObjectIdentifiers.encryptedData)) {
                                                        z2 = z;
                                                        i5 = i;
                                                        printStream2 = System.out;
                                                        stringBuilder2 = new StringBuilder();
                                                        str5 = "extra ";
                                                        stringBuilder2.append(str5);
                                                        stringBuilder2.append(contentInfo[i5].getContentType().getId());
                                                        printStream2.println(stringBuilder2.toString());
                                                        printStream2 = System.out;
                                                        stringBuilder2 = new StringBuilder();
                                                        stringBuilder2.append(str5);
                                                        stringBuilder2.append(ASN1Dump.dumpAsString(contentInfo[i5].getContent()));
                                                        printStream2.println(stringBuilder2.toString());
                                                    } else {
                                                        instance4 = EncryptedData.getInstance(contentInfo[i].getContent());
                                                        i5 = i;
                                                        instance = ASN1Sequence.getInstance(cryptData(false, instance4.getEncryptionAlgorithm(), cArr, z, instance4.getContent().getOctets()));
                                                        i2 = 0;
                                                        while (i2 != instance.size()) {
                                                            instance2 = SafeBag.getInstance(instance.getObjectAt(i2));
                                                            if (instance2.getBagId().equals(PKCSObjectIdentifiers.certBag)) {
                                                                vector.addElement(instance2);
                                                                z2 = z;
                                                                aSN1Sequence2 = instance;
                                                            } else if (instance2.getBagId().equals(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag)) {
                                                                z2 = z;
                                                                aSN1Sequence2 = instance;
                                                                if (instance2.getBagId().equals(PKCSObjectIdentifiers.keyBag)) {
                                                                    printStream2 = System.out;
                                                                    stringBuilder2 = new StringBuilder();
                                                                    stringBuilder2.append("extra in encryptedData ");
                                                                    stringBuilder2.append(instance2.getBagId());
                                                                    printStream2.println(stringBuilder2.toString());
                                                                    System.out.println(ASN1Dump.dumpAsString(instance2));
                                                                } else {
                                                                    privateKey = BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(instance2.getBagValue()));
                                                                    pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) privateKey;
                                                                    objects = instance2.getBagAttributes().getObjects();
                                                                    aSN1OctetString2 = null;
                                                                    obj2 = null;
                                                                    while (objects.hasMoreElements()) {
                                                                        instance5 = ASN1Sequence.getInstance(objects.nextElement());
                                                                        instance6 = ASN1ObjectIdentifier.getInstance(instance5.getObjectAt(0));
                                                                        instance7 = ASN1Set.getInstance(instance5.getObjectAt(1));
                                                                        if (instance7.size() > 0) {
                                                                            aSN1Primitive = (ASN1Primitive) instance7.getObjectAt(0);
                                                                            aSN1Encodable = pKCS12BagAttributeCarrier2.getBagAttribute(instance6);
                                                                            if (aSN1Encodable != null) {
                                                                                pKCS12BagAttributeCarrier2.setBagAttribute(instance6, aSN1Primitive);
                                                                            } else if (aSN1Encodable.toASN1Primitive().equals(aSN1Primitive)) {
                                                                                throw new IOException(str2);
                                                                            }
                                                                            if (instance6.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName)) {
                                                                                obj2 = ((DERBMPString) aSN1Primitive).getString();
                                                                                pKCS12KeyStoreSpi.keys.put(obj2, privateKey);
                                                                            } else if (instance6.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                                                                aSN1OctetString2 = (ASN1OctetString) aSN1Primitive;
                                                                            }
                                                                        }
                                                                    }
                                                                    str6 = new String(Hex.encode(aSN1OctetString2.getOctets()));
                                                                    if (obj2 != null) {
                                                                        pKCS12KeyStoreSpi.keys.put(str6, privateKey);
                                                                    } else {
                                                                        pKCS12KeyStoreSpi.localIds.put(obj2, str6);
                                                                    }
                                                                }
                                                            } else {
                                                                instance3 = EncryptedPrivateKeyInfo.getInstance(instance2.getBagValue());
                                                                unwrapKey = unwrapKey(instance3.getEncryptionAlgorithm(), instance3.getEncryptedData(), cArr2, z);
                                                                pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) unwrapKey;
                                                                objects = instance2.getBagAttributes().getObjects();
                                                                aSN1OctetString3 = null;
                                                                obj3 = null;
                                                                while (objects.hasMoreElements()) {
                                                                    aSN1Sequence3 = (ASN1Sequence) objects.nextElement();
                                                                    z2 = z;
                                                                    aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) aSN1Sequence3.getObjectAt(0);
                                                                    aSN1Sequence2 = instance;
                                                                    aSN1Set2 = (ASN1Set) aSN1Sequence3.getObjectAt(1);
                                                                    if (aSN1Set2.size() <= 0) {
                                                                        aSN1Encodable2 = (ASN1Primitive) aSN1Set2.getObjectAt(0);
                                                                        bagAttribute2 = pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier2);
                                                                        if (bagAttribute2 != null) {
                                                                            pKCS12BagAttributeCarrier3.setBagAttribute(aSN1ObjectIdentifier2, aSN1Encodable2);
                                                                        } else if (bagAttribute2.toASN1Primitive().equals((ASN1Primitive) aSN1Encodable2)) {
                                                                            throw new IOException(str2);
                                                                        }
                                                                    } else {
                                                                        aSN1Encodable2 = null;
                                                                    }
                                                                    if (aSN1ObjectIdentifier2.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName)) {
                                                                        string = ((DERBMPString) aSN1Encodable2).getString();
                                                                        pKCS12KeyStoreSpi.keys.put(string, unwrapKey);
                                                                        obj3 = string;
                                                                    } else if (aSN1ObjectIdentifier2.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                                                        aSN1OctetString3 = (ASN1OctetString) aSN1Encodable2;
                                                                    }
                                                                    z = z2;
                                                                    instance = aSN1Sequence2;
                                                                }
                                                                z2 = z;
                                                                aSN1Sequence2 = instance;
                                                                string = new String(Hex.encode(aSN1OctetString3.getOctets()));
                                                                if (obj3 != null) {
                                                                    pKCS12KeyStoreSpi.keys.put(string, unwrapKey);
                                                                } else {
                                                                    pKCS12KeyStoreSpi.localIds.put(obj3, string);
                                                                }
                                                            }
                                                            i2++;
                                                            z = z2;
                                                            instance = aSN1Sequence2;
                                                        }
                                                        z2 = z;
                                                    }
                                                    i = i5 + 1;
                                                    z = z2;
                                                    anonymousClass1 = null;
                                                    i4 = 1;
                                                    i5 = 0;
                                                }
                                            }
                                            pKCS12KeyStoreSpi.certs = new IgnoresCaseHashtable();
                                            pKCS12KeyStoreSpi.chainCerts = new Hashtable();
                                            pKCS12KeyStoreSpi.keyCerts = new Hashtable();
                                            while (i3 != vector.size()) {
                                                safeBag = (SafeBag) vector.elementAt(i3);
                                                instance8 = CertBag.getInstance(safeBag.getBagValue());
                                                if (instance8.getCertId().equals(PKCSObjectIdentifiers.x509Certificate)) {
                                                    stringBuilder2 = new StringBuilder();
                                                    stringBuilder2.append("Unsupported certificate type: ");
                                                    stringBuilder2.append(instance8.getCertId());
                                                    throw new RuntimeException(stringBuilder2.toString());
                                                }
                                                try {
                                                    generateCertificate = pKCS12KeyStoreSpi.certFact.generateCertificate(new ByteArrayInputStream(((ASN1OctetString) instance8.getCertValue()).getOctets()));
                                                    if (safeBag.getBagAttributes() == null) {
                                                        objects2 = safeBag.getBagAttributes().getObjects();
                                                        aSN1OctetString2 = null;
                                                        str = aSN1OctetString2;
                                                        while (objects2.hasMoreElements()) {
                                                            instance9 = ASN1Sequence.getInstance(objects2.nextElement());
                                                            instance10 = ASN1ObjectIdentifier.getInstance(instance9.getObjectAt(0));
                                                            instance11 = ASN1Set.getInstance(instance9.getObjectAt(1));
                                                            if (instance11.size() > 0) {
                                                                aSN1Primitive2 = (ASN1Primitive) instance11.getObjectAt(0);
                                                                if (generateCertificate instanceof PKCS12BagAttributeCarrier) {
                                                                    pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) generateCertificate;
                                                                    bagAttribute3 = pKCS12BagAttributeCarrier.getBagAttribute(instance10);
                                                                    if (bagAttribute3 != null) {
                                                                        pKCS12BagAttributeCarrier.setBagAttribute(instance10, aSN1Primitive2);
                                                                    } else if (bagAttribute3.toASN1Primitive().equals(aSN1Primitive2)) {
                                                                        throw new IOException(str2);
                                                                    }
                                                                }
                                                                if (instance10.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName)) {
                                                                    str = ((DERBMPString) aSN1Primitive2).getString();
                                                                } else if (instance10.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                                                    aSN1OctetString2 = (ASN1OctetString) aSN1Primitive2;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        aSN1OctetString2 = null;
                                                        str = aSN1OctetString2;
                                                    }
                                                    pKCS12KeyStoreSpi.chainCerts.put(new CertId(generateCertificate.getPublicKey()), generateCertificate);
                                                    if (obj != null) {
                                                        if (aSN1OctetString2 != null) {
                                                            pKCS12KeyStoreSpi.keyCerts.put(new String(Hex.encode(aSN1OctetString2.getOctets())), generateCertificate);
                                                        }
                                                        if (str != null) {
                                                            pKCS12KeyStoreSpi.certs.put(str, generateCertificate);
                                                        }
                                                    } else if (pKCS12KeyStoreSpi.keyCerts.isEmpty()) {
                                                        str5 = new String(Hex.encode(createSubjectKeyId(generateCertificate.getPublicKey()).getKeyIdentifier()));
                                                        pKCS12KeyStoreSpi.keyCerts.put(str5, generateCertificate);
                                                        ignoresCaseHashtable = pKCS12KeyStoreSpi.keys;
                                                        ignoresCaseHashtable.put(str5, ignoresCaseHashtable.remove(str3));
                                                    }
                                                } catch (Exception e) {
                                                    throw new RuntimeException(e.toString());
                                                }
                                            }
                                            return;
                                        }
                                        throw new IOException(str2);
                                    }
                                    throw new IOException(str);
                                }
                            } catch (IOException e2) {
                                throw e2;
                            } catch (Exception e3) {
                                StringBuilder stringBuilder3 = new StringBuilder();
                                stringBuilder3.append("error constructing MAC: ");
                                stringBuilder3.append(e3.toString());
                                throw new IOException(stringBuilder3.toString());
                            }
                        }
                        throw new NullPointerException("no password supplied when one expected");
                    } else if (cArr2 != null) {
                        if (!Properties.isOverrideSet("org.bouncycastle.pkcs12.ignore_useless_passwd")) {
                            throw new IOException("password supplied for keystore that does not require one");
                        }
                    }
                    z = false;
                    anonymousClass1 = null;
                    pKCS12KeyStoreSpi.keys = new IgnoresCaseHashtable();
                    pKCS12KeyStoreSpi.localIds = new Hashtable();
                    str3 = "unmarked";
                    str2 = "attempt to add existing attribute with different value";
                    if (authSafe.getContentType().equals(PKCSObjectIdentifiers.data)) {
                        obj = null;
                    } else {
                        contentInfo = AuthenticatedSafe.getInstance(ASN1OctetString.getInstance(authSafe.getContent()).getOctets()).getContentInfo();
                        i = 0;
                        obj = null;
                        while (i != contentInfo.length) {
                            if (contentInfo[i].getContentType().equals(PKCSObjectIdentifiers.data)) {
                                instance = ASN1Sequence.getInstance(ASN1OctetString.getInstance(contentInfo[i].getContent()).getOctets());
                                i2 = 0;
                                while (i2 != instance.size()) {
                                    instance2 = SafeBag.getInstance(instance.getObjectAt(i2));
                                    if (instance2.getBagId().equals(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag)) {
                                        instance3 = EncryptedPrivateKeyInfo.getInstance(instance2.getBagValue());
                                        unwrapKey = unwrapKey(instance3.getEncryptionAlgorithm(), instance3.getEncryptedData(), cArr2, z);
                                        if (instance2.getBagAttributes() == null) {
                                            obj2 = null;
                                            aSN1OctetString = null;
                                        } else {
                                            objects = instance2.getBagAttributes().getObjects();
                                            obj2 = anonymousClass1;
                                            aSN1OctetString = obj2;
                                            while (objects.hasMoreElements()) {
                                                aSN1Sequence = (ASN1Sequence) objects.nextElement();
                                                aSN1ObjectIdentifier = (ASN1ObjectIdentifier) aSN1Sequence.getObjectAt(i5);
                                                aSN1Set = (ASN1Set) aSN1Sequence.getObjectAt(i4);
                                                if (aSN1Set.size() <= 0) {
                                                    aSN1Encodable = null;
                                                } else {
                                                    aSN1Encodable = (ASN1Primitive) aSN1Set.getObjectAt(0);
                                                    if (unwrapKey instanceof PKCS12BagAttributeCarrier) {
                                                        pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) unwrapKey;
                                                        bagAttribute = pKCS12BagAttributeCarrier.getBagAttribute(aSN1ObjectIdentifier);
                                                        if (bagAttribute != null) {
                                                            pKCS12BagAttributeCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Encodable);
                                                        } else if (bagAttribute.toASN1Primitive().equals((ASN1Primitive) aSN1Encodable)) {
                                                            throw new IOException(str2);
                                                        }
                                                    }
                                                }
                                                if (aSN1ObjectIdentifier.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName)) {
                                                    obj2 = ((DERBMPString) aSN1Encodable).getString();
                                                    pKCS12KeyStoreSpi.keys.put(obj2, unwrapKey);
                                                } else if (aSN1ObjectIdentifier.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                                    aSN1OctetString = (ASN1OctetString) aSN1Encodable;
                                                }
                                                i4 = 1;
                                                i5 = 0;
                                            }
                                        }
                                        if (aSN1OctetString == null) {
                                            pKCS12KeyStoreSpi.keys.put(str3, unwrapKey);
                                            obj = 1;
                                        } else {
                                            str4 = new String(Hex.encode(aSN1OctetString.getOctets()));
                                            if (obj2 != null) {
                                                pKCS12KeyStoreSpi.localIds.put(obj2, str4);
                                            } else {
                                                pKCS12KeyStoreSpi.keys.put(str4, unwrapKey);
                                            }
                                        }
                                    } else if (instance2.getBagId().equals(PKCSObjectIdentifiers.certBag)) {
                                        printStream = System.out;
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("extra in data ");
                                        stringBuilder.append(instance2.getBagId());
                                        printStream.println(stringBuilder.toString());
                                        System.out.println(ASN1Dump.dumpAsString(instance2));
                                    } else {
                                        vector.addElement(instance2);
                                    }
                                    i2++;
                                    anonymousClass1 = null;
                                    i4 = 1;
                                    i5 = 0;
                                }
                                z2 = z;
                                i5 = i;
                            } else if (contentInfo[i].getContentType().equals(PKCSObjectIdentifiers.encryptedData)) {
                                z2 = z;
                                i5 = i;
                                printStream2 = System.out;
                                stringBuilder2 = new StringBuilder();
                                str5 = "extra ";
                                stringBuilder2.append(str5);
                                stringBuilder2.append(contentInfo[i5].getContentType().getId());
                                printStream2.println(stringBuilder2.toString());
                                printStream2 = System.out;
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(str5);
                                stringBuilder2.append(ASN1Dump.dumpAsString(contentInfo[i5].getContent()));
                                printStream2.println(stringBuilder2.toString());
                            } else {
                                instance4 = EncryptedData.getInstance(contentInfo[i].getContent());
                                i5 = i;
                                instance = ASN1Sequence.getInstance(cryptData(false, instance4.getEncryptionAlgorithm(), cArr, z, instance4.getContent().getOctets()));
                                i2 = 0;
                                while (i2 != instance.size()) {
                                    instance2 = SafeBag.getInstance(instance.getObjectAt(i2));
                                    if (instance2.getBagId().equals(PKCSObjectIdentifiers.certBag)) {
                                        vector.addElement(instance2);
                                        z2 = z;
                                        aSN1Sequence2 = instance;
                                    } else if (instance2.getBagId().equals(PKCSObjectIdentifiers.pkcs8ShroudedKeyBag)) {
                                        z2 = z;
                                        aSN1Sequence2 = instance;
                                        if (instance2.getBagId().equals(PKCSObjectIdentifiers.keyBag)) {
                                            printStream2 = System.out;
                                            stringBuilder2 = new StringBuilder();
                                            stringBuilder2.append("extra in encryptedData ");
                                            stringBuilder2.append(instance2.getBagId());
                                            printStream2.println(stringBuilder2.toString());
                                            System.out.println(ASN1Dump.dumpAsString(instance2));
                                        } else {
                                            privateKey = BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(instance2.getBagValue()));
                                            pKCS12BagAttributeCarrier2 = (PKCS12BagAttributeCarrier) privateKey;
                                            objects = instance2.getBagAttributes().getObjects();
                                            aSN1OctetString2 = null;
                                            obj2 = null;
                                            while (objects.hasMoreElements()) {
                                                instance5 = ASN1Sequence.getInstance(objects.nextElement());
                                                instance6 = ASN1ObjectIdentifier.getInstance(instance5.getObjectAt(0));
                                                instance7 = ASN1Set.getInstance(instance5.getObjectAt(1));
                                                if (instance7.size() > 0) {
                                                    aSN1Primitive = (ASN1Primitive) instance7.getObjectAt(0);
                                                    aSN1Encodable = pKCS12BagAttributeCarrier2.getBagAttribute(instance6);
                                                    if (aSN1Encodable != null) {
                                                        pKCS12BagAttributeCarrier2.setBagAttribute(instance6, aSN1Primitive);
                                                    } else if (aSN1Encodable.toASN1Primitive().equals(aSN1Primitive)) {
                                                        throw new IOException(str2);
                                                    }
                                                    if (instance6.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName)) {
                                                        obj2 = ((DERBMPString) aSN1Primitive).getString();
                                                        pKCS12KeyStoreSpi.keys.put(obj2, privateKey);
                                                    } else if (instance6.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                                        aSN1OctetString2 = (ASN1OctetString) aSN1Primitive;
                                                    }
                                                }
                                            }
                                            str6 = new String(Hex.encode(aSN1OctetString2.getOctets()));
                                            if (obj2 != null) {
                                                pKCS12KeyStoreSpi.localIds.put(obj2, str6);
                                            } else {
                                                pKCS12KeyStoreSpi.keys.put(str6, privateKey);
                                            }
                                        }
                                    } else {
                                        instance3 = EncryptedPrivateKeyInfo.getInstance(instance2.getBagValue());
                                        unwrapKey = unwrapKey(instance3.getEncryptionAlgorithm(), instance3.getEncryptedData(), cArr2, z);
                                        pKCS12BagAttributeCarrier3 = (PKCS12BagAttributeCarrier) unwrapKey;
                                        objects = instance2.getBagAttributes().getObjects();
                                        aSN1OctetString3 = null;
                                        obj3 = null;
                                        while (objects.hasMoreElements()) {
                                            aSN1Sequence3 = (ASN1Sequence) objects.nextElement();
                                            z2 = z;
                                            aSN1ObjectIdentifier2 = (ASN1ObjectIdentifier) aSN1Sequence3.getObjectAt(0);
                                            aSN1Sequence2 = instance;
                                            aSN1Set2 = (ASN1Set) aSN1Sequence3.getObjectAt(1);
                                            if (aSN1Set2.size() <= 0) {
                                                aSN1Encodable2 = null;
                                            } else {
                                                aSN1Encodable2 = (ASN1Primitive) aSN1Set2.getObjectAt(0);
                                                bagAttribute2 = pKCS12BagAttributeCarrier3.getBagAttribute(aSN1ObjectIdentifier2);
                                                if (bagAttribute2 != null) {
                                                    pKCS12BagAttributeCarrier3.setBagAttribute(aSN1ObjectIdentifier2, aSN1Encodable2);
                                                } else if (bagAttribute2.toASN1Primitive().equals((ASN1Primitive) aSN1Encodable2)) {
                                                    throw new IOException(str2);
                                                }
                                            }
                                            if (aSN1ObjectIdentifier2.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName)) {
                                                string = ((DERBMPString) aSN1Encodable2).getString();
                                                pKCS12KeyStoreSpi.keys.put(string, unwrapKey);
                                                obj3 = string;
                                            } else if (aSN1ObjectIdentifier2.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                                aSN1OctetString3 = (ASN1OctetString) aSN1Encodable2;
                                            }
                                            z = z2;
                                            instance = aSN1Sequence2;
                                        }
                                        z2 = z;
                                        aSN1Sequence2 = instance;
                                        string = new String(Hex.encode(aSN1OctetString3.getOctets()));
                                        if (obj3 != null) {
                                            pKCS12KeyStoreSpi.localIds.put(obj3, string);
                                        } else {
                                            pKCS12KeyStoreSpi.keys.put(string, unwrapKey);
                                        }
                                    }
                                    i2++;
                                    z = z2;
                                    instance = aSN1Sequence2;
                                }
                                z2 = z;
                            }
                            i = i5 + 1;
                            z = z2;
                            anonymousClass1 = null;
                            i4 = 1;
                            i5 = 0;
                        }
                    }
                    pKCS12KeyStoreSpi.certs = new IgnoresCaseHashtable();
                    pKCS12KeyStoreSpi.chainCerts = new Hashtable();
                    pKCS12KeyStoreSpi.keyCerts = new Hashtable();
                    for (i3 = 0; i3 != vector.size(); i3++) {
                        safeBag = (SafeBag) vector.elementAt(i3);
                        instance8 = CertBag.getInstance(safeBag.getBagValue());
                        if (instance8.getCertId().equals(PKCSObjectIdentifiers.x509Certificate)) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("Unsupported certificate type: ");
                            stringBuilder2.append(instance8.getCertId());
                            throw new RuntimeException(stringBuilder2.toString());
                        }
                        generateCertificate = pKCS12KeyStoreSpi.certFact.generateCertificate(new ByteArrayInputStream(((ASN1OctetString) instance8.getCertValue()).getOctets()));
                        if (safeBag.getBagAttributes() == null) {
                            aSN1OctetString2 = null;
                            str = aSN1OctetString2;
                        } else {
                            objects2 = safeBag.getBagAttributes().getObjects();
                            aSN1OctetString2 = null;
                            str = aSN1OctetString2;
                            while (objects2.hasMoreElements()) {
                                instance9 = ASN1Sequence.getInstance(objects2.nextElement());
                                instance10 = ASN1ObjectIdentifier.getInstance(instance9.getObjectAt(0));
                                instance11 = ASN1Set.getInstance(instance9.getObjectAt(1));
                                if (instance11.size() > 0) {
                                    aSN1Primitive2 = (ASN1Primitive) instance11.getObjectAt(0);
                                    if (generateCertificate instanceof PKCS12BagAttributeCarrier) {
                                        pKCS12BagAttributeCarrier = (PKCS12BagAttributeCarrier) generateCertificate;
                                        bagAttribute3 = pKCS12BagAttributeCarrier.getBagAttribute(instance10);
                                        if (bagAttribute3 != null) {
                                            pKCS12BagAttributeCarrier.setBagAttribute(instance10, aSN1Primitive2);
                                        } else if (bagAttribute3.toASN1Primitive().equals(aSN1Primitive2)) {
                                            throw new IOException(str2);
                                        }
                                    }
                                    if (instance10.equals(PKCSObjectIdentifiers.pkcs_9_at_friendlyName)) {
                                        str = ((DERBMPString) aSN1Primitive2).getString();
                                    } else if (instance10.equals(PKCSObjectIdentifiers.pkcs_9_at_localKeyId)) {
                                        aSN1OctetString2 = (ASN1OctetString) aSN1Primitive2;
                                    }
                                }
                            }
                        }
                        pKCS12KeyStoreSpi.chainCerts.put(new CertId(generateCertificate.getPublicKey()), generateCertificate);
                        if (obj != null) {
                            if (aSN1OctetString2 != null) {
                                pKCS12KeyStoreSpi.keyCerts.put(new String(Hex.encode(aSN1OctetString2.getOctets())), generateCertificate);
                            }
                            if (str != null) {
                                pKCS12KeyStoreSpi.certs.put(str, generateCertificate);
                            }
                        } else if (pKCS12KeyStoreSpi.keyCerts.isEmpty()) {
                            str5 = new String(Hex.encode(createSubjectKeyId(generateCertificate.getPublicKey()).getKeyIdentifier()));
                            pKCS12KeyStoreSpi.keyCerts.put(str5, generateCertificate);
                            ignoresCaseHashtable = pKCS12KeyStoreSpi.keys;
                            ignoresCaseHashtable.put(str5, ignoresCaseHashtable.remove(str3));
                        }
                    }
                    return;
                } catch (Exception e32) {
                    throw new IOException(e32.getMessage());
                }
            }
            throw new IOException("stream does not represent a PKCS12 key store");
        }
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        if (this.keys.get(str) == null) {
            this.certs.put(str, certificate);
            this.chainCerts.put(new CertId(certificate.getPublicKey()), certificate);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("There is a key entry with the name ");
        stringBuilder.append(str);
        stringBuilder.append(".");
        throw new KeyStoreException(stringBuilder.toString());
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        boolean z = key instanceof PrivateKey;
        if (z) {
            if (z) {
                if (certificateArr == null) {
                    throw new KeyStoreException("no certificate chain for private key");
                }
            }
            if (this.keys.get(str) != null) {
                engineDeleteEntry(str);
            }
            this.keys.put(str, key);
            if (certificateArr != null) {
                int i = 0;
                this.certs.put(str, certificateArr[0]);
                while (i != certificateArr.length) {
                    this.chainCerts.put(new CertId(certificateArr[i].getPublicKey()), certificateArr[i]);
                    i++;
                }
                return;
            }
            return;
        }
        throw new KeyStoreException("PKCS12 does not support non-PrivateKeys");
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new RuntimeException("operation not supported");
    }

    public int engineSize() {
        Hashtable hashtable = new Hashtable();
        Enumeration keys = this.certs.keys();
        while (keys.hasMoreElements()) {
            hashtable.put(keys.nextElement(), "cert");
        }
        keys = this.keys.keys();
        while (keys.hasMoreElements()) {
            String str = (String) keys.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.size();
    }

    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        doStore(outputStream, cArr, false);
    }

    public void engineStore(LoadStoreParameter loadStoreParameter) throws IOException, NoSuchAlgorithmException, CertificateException {
        if (loadStoreParameter != null) {
            StringBuilder stringBuilder;
            PKCS12StoreParameter pKCS12StoreParameter;
            char[] cArr;
            boolean z = loadStoreParameter instanceof PKCS12StoreParameter;
            if (!z) {
                if (!(loadStoreParameter instanceof JDKPKCS12StoreParameter)) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("No support for 'param' of type ");
                    stringBuilder.append(loadStoreParameter.getClass().getName());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            if (z) {
                pKCS12StoreParameter = (PKCS12StoreParameter) loadStoreParameter;
            } else {
                JDKPKCS12StoreParameter jDKPKCS12StoreParameter = (JDKPKCS12StoreParameter) loadStoreParameter;
                pKCS12StoreParameter = new PKCS12StoreParameter(jDKPKCS12StoreParameter.getOutputStream(), loadStoreParameter.getProtectionParameter(), jDKPKCS12StoreParameter.isUseDEREncoding());
            }
            ProtectionParameter protectionParameter = loadStoreParameter.getProtectionParameter();
            if (protectionParameter == null) {
                cArr = null;
            } else if (protectionParameter instanceof PasswordProtection) {
                cArr = ((PasswordProtection) protectionParameter).getPassword();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("No support for protection parameter of type ");
                stringBuilder.append(protectionParameter.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            doStore(pKCS12StoreParameter.getOutputStream(), cArr, pKCS12StoreParameter.isForDEREncoding());
            return;
        }
        throw new IllegalArgumentException("'param' arg cannot be null");
    }

    public void setRandom(SecureRandom secureRandom) {
        this.random = secureRandom;
    }

    protected PrivateKey unwrapKey(AlgorithmIdentifier algorithmIdentifier, byte[] bArr, char[] cArr, boolean z) throws IOException {
        ASN1Primitive algorithm = algorithmIdentifier.getAlgorithm();
        try {
            String str = "";
            if (algorithm.on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
                PKCS12PBEParams instance = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
                AlgorithmParameterSpec pBEParameterSpec = new PBEParameterSpec(instance.getIV(), validateIterationCount(instance.getIterations()));
                Cipher createCipher = this.helper.createCipher(algorithm.getId());
                createCipher.init(4, new PKCS12Key(cArr, z), pBEParameterSpec);
                return (PrivateKey) createCipher.unwrap(bArr, str, 2);
            } else if (algorithm.equals(PKCSObjectIdentifiers.id_PBES2)) {
                return (PrivateKey) createCipher(4, cArr, algorithmIdentifier).unwrap(bArr, str, 2);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("exception unwrapping private key - cannot recognise: ");
                stringBuilder.append(algorithm);
                throw new IOException(stringBuilder.toString());
            }
        } catch (Exception e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("exception unwrapping private key - ");
            stringBuilder2.append(e.toString());
            throw new IOException(stringBuilder2.toString());
        }
    }

    protected byte[] wrapKey(String str, Key key, PKCS12PBEParams pKCS12PBEParams, char[] cArr) throws IOException {
        KeySpec pBEKeySpec = new PBEKeySpec(cArr);
        try {
            SecretKeyFactory createSecretKeyFactory = this.helper.createSecretKeyFactory(str);
            AlgorithmParameterSpec pBEParameterSpec = new PBEParameterSpec(pKCS12PBEParams.getIV(), pKCS12PBEParams.getIterations().intValue());
            Cipher createCipher = this.helper.createCipher(str);
            createCipher.init(3, createSecretKeyFactory.generateSecret(pBEKeySpec), pBEParameterSpec);
            return createCipher.wrap(key);
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("exception encrypting data - ");
            stringBuilder.append(e.toString());
            throw new IOException(stringBuilder.toString());
        }
    }
}
