package org.bouncycastle.operator.jcajce;

import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSAESOAEPparams;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import org.bouncycastle.operator.AsymmetricKeyWrapper;
import org.bouncycastle.pqc.crypto.sphincs.SPHINCSKeyParameters;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

public class JceAsymmetricKeyWrapper extends AsymmetricKeyWrapper {
    private static final Map digests = new HashMap();
    private static final Set gostAlgs = new HashSet();
    private Map extraMappings;
    private OperatorHelper helper;
    private PublicKey publicKey;
    private SecureRandom random;

    static {
        gostAlgs.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_ESDH);
        gostAlgs.add(CryptoProObjectIdentifiers.gostR3410_2001);
        gostAlgs.add(RosstandartObjectIdentifiers.id_tc26_agreement_gost_3410_12_256);
        gostAlgs.add(RosstandartObjectIdentifiers.id_tc26_agreement_gost_3410_12_512);
        gostAlgs.add(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256);
        gostAlgs.add(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512);
        digests.put("SHA1", new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE));
        digests.put(McElieceCCA2KeyGenParameterSpec.SHA1, new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE));
        digests.put("SHA224", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha224, DERNull.INSTANCE));
        digests.put(McElieceCCA2KeyGenParameterSpec.SHA224, new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha224, DERNull.INSTANCE));
        digests.put("SHA256", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256, DERNull.INSTANCE));
        digests.put("SHA-256", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256, DERNull.INSTANCE));
        digests.put("SHA384", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha384, DERNull.INSTANCE));
        digests.put(McElieceCCA2KeyGenParameterSpec.SHA384, new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha384, DERNull.INSTANCE));
        digests.put("SHA512", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512, DERNull.INSTANCE));
        digests.put("SHA-512", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512, DERNull.INSTANCE));
        digests.put("SHA512/224", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_224, DERNull.INSTANCE));
        digests.put("SHA-512/224", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_224, DERNull.INSTANCE));
        digests.put("SHA-512(224)", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_224, DERNull.INSTANCE));
        digests.put("SHA512/256", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_256, DERNull.INSTANCE));
        digests.put(SPHINCSKeyParameters.SHA512_256, new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_256, DERNull.INSTANCE));
        digests.put("SHA-512(256)", new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_256, DERNull.INSTANCE));
    }

    public JceAsymmetricKeyWrapper(AlgorithmParameters algorithmParameters, PublicKey publicKey) throws InvalidParameterSpecException {
        super(extractFromSpec(algorithmParameters.getParameterSpec(AlgorithmParameterSpec.class)));
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.extraMappings = new HashMap();
        this.publicKey = publicKey;
    }

    public JceAsymmetricKeyWrapper(PublicKey publicKey) {
        super(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded()).getAlgorithm());
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.extraMappings = new HashMap();
        this.publicKey = publicKey;
    }

    public JceAsymmetricKeyWrapper(X509Certificate x509Certificate) {
        this(x509Certificate.getPublicKey());
    }

    public JceAsymmetricKeyWrapper(AlgorithmParameterSpec algorithmParameterSpec, PublicKey publicKey) {
        super(extractFromSpec(algorithmParameterSpec));
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.extraMappings = new HashMap();
        this.publicKey = publicKey;
    }

    public JceAsymmetricKeyWrapper(AlgorithmIdentifier algorithmIdentifier, PublicKey publicKey) {
        super(algorithmIdentifier);
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.extraMappings = new HashMap();
        this.publicKey = publicKey;
    }

    private static AlgorithmIdentifier extractFromSpec(AlgorithmParameterSpec algorithmParameterSpec) {
        StringBuilder stringBuilder;
        if (algorithmParameterSpec instanceof OAEPParameterSpec) {
            OAEPParameterSpec oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
            if (!oAEPParameterSpec.getMGFAlgorithm().equals(OAEPParameterSpec.DEFAULT.getMGFAlgorithm())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("unknown MGF: ");
                stringBuilder.append(oAEPParameterSpec.getMGFAlgorithm());
                throw new IllegalArgumentException(stringBuilder.toString());
            } else if (oAEPParameterSpec.getPSource() instanceof PSpecified) {
                return new AlgorithmIdentifier(PKCSObjectIdentifiers.id_RSAES_OAEP, new RSAESOAEPparams(getDigest(oAEPParameterSpec.getDigestAlgorithm()), new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, getDigest(((MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters()).getDigestAlgorithm())), new AlgorithmIdentifier(PKCSObjectIdentifiers.id_pSpecified, new DEROctetString(((PSpecified) oAEPParameterSpec.getPSource()).getValue()))));
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("unknown PSource: ");
                stringBuilder.append(oAEPParameterSpec.getPSource().getAlgorithm());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("unknown spec: ");
        stringBuilder.append(algorithmParameterSpec.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private static AlgorithmIdentifier getDigest(String str) {
        AlgorithmIdentifier algorithmIdentifier = (AlgorithmIdentifier) digests.get(str);
        if (algorithmIdentifier != null) {
            return algorithmIdentifier;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknown digest name: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    static boolean isGOST(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return gostAlgs.contains(aSN1ObjectIdentifier);
    }

    public byte[] generateWrappedKey(org.bouncycastle.operator.GenericKey r8) throws org.bouncycastle.operator.OperatorException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = "unable to encrypt contents key";
        r1 = r7.getAlgorithmIdentifier();
        r1 = r1.getAlgorithm();
        r1 = isGOST(r1);
        r2 = 1;
        r3 = 3;
        if (r1 == 0) goto L_0x00fd;
    L_0x0012:
        r0 = r7.random;	 Catch:{ Exception -> 0x00e1 }
        r0 = org.bouncycastle.crypto.CryptoServicesRegistrar.getSecureRandom(r0);	 Catch:{ Exception -> 0x00e1 }
        r7.random = r0;	 Catch:{ Exception -> 0x00e1 }
        r0 = r7.helper;	 Catch:{ Exception -> 0x00e1 }
        r1 = r7.getAlgorithmIdentifier();	 Catch:{ Exception -> 0x00e1 }
        r1 = r1.getAlgorithm();	 Catch:{ Exception -> 0x00e1 }
        r0 = r0.createKeyPairGenerator(r1);	 Catch:{ Exception -> 0x00e1 }
        r1 = r7.publicKey;	 Catch:{ Exception -> 0x00e1 }
        r1 = (java.security.interfaces.ECPublicKey) r1;	 Catch:{ Exception -> 0x00e1 }
        r1 = r1.getParams();	 Catch:{ Exception -> 0x00e1 }
        r4 = r7.random;	 Catch:{ Exception -> 0x00e1 }
        r0.initialize(r1, r4);	 Catch:{ Exception -> 0x00e1 }
        r0 = r0.generateKeyPair();	 Catch:{ Exception -> 0x00e1 }
        r1 = 8;	 Catch:{ Exception -> 0x00e1 }
        r1 = new byte[r1];	 Catch:{ Exception -> 0x00e1 }
        r4 = r7.random;	 Catch:{ Exception -> 0x00e1 }
        r4.nextBytes(r1);	 Catch:{ Exception -> 0x00e1 }
        r4 = r0.getPublic();	 Catch:{ Exception -> 0x00e1 }
        r4 = r4.getEncoded();	 Catch:{ Exception -> 0x00e1 }
        r4 = org.bouncycastle.asn1.x509.SubjectPublicKeyInfo.getInstance(r4);	 Catch:{ Exception -> 0x00e1 }
        r5 = r4.getAlgorithm();	 Catch:{ Exception -> 0x00e1 }
        r5 = r5.getAlgorithm();	 Catch:{ Exception -> 0x00e1 }
        r6 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26;	 Catch:{ Exception -> 0x00e1 }
        r5 = r5.on(r6);	 Catch:{ Exception -> 0x00e1 }
        if (r5 == 0) goto L_0x0066;	 Catch:{ Exception -> 0x00e1 }
    L_0x005e:
        r5 = new org.bouncycastle.asn1.cryptopro.GostR3410TransportParameters;	 Catch:{ Exception -> 0x00e1 }
        r6 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_28147_param_Z;	 Catch:{ Exception -> 0x00e1 }
        r5.<init>(r6, r4, r1);	 Catch:{ Exception -> 0x00e1 }
        goto L_0x006d;	 Catch:{ Exception -> 0x00e1 }
    L_0x0066:
        r5 = new org.bouncycastle.asn1.cryptopro.GostR3410TransportParameters;	 Catch:{ Exception -> 0x00e1 }
        r6 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.id_Gost28147_89_CryptoPro_A_ParamSet;	 Catch:{ Exception -> 0x00e1 }
        r5.<init>(r6, r4, r1);	 Catch:{ Exception -> 0x00e1 }
    L_0x006d:
        r1 = r7.helper;	 Catch:{ Exception -> 0x00e1 }
        r4 = r7.getAlgorithmIdentifier();	 Catch:{ Exception -> 0x00e1 }
        r4 = r4.getAlgorithm();	 Catch:{ Exception -> 0x00e1 }
        r1 = r1.createKeyAgreement(r4);	 Catch:{ Exception -> 0x00e1 }
        r0 = r0.getPrivate();	 Catch:{ Exception -> 0x00e1 }
        r4 = new org.bouncycastle.jcajce.spec.UserKeyingMaterialSpec;	 Catch:{ Exception -> 0x00e1 }
        r6 = r5.getUkm();	 Catch:{ Exception -> 0x00e1 }
        r4.<init>(r6);	 Catch:{ Exception -> 0x00e1 }
        r1.init(r0, r4);	 Catch:{ Exception -> 0x00e1 }
        r0 = r7.publicKey;	 Catch:{ Exception -> 0x00e1 }
        r1.doPhase(r0, r2);	 Catch:{ Exception -> 0x00e1 }
        r0 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.id_Gost28147_89_CryptoPro_KeyWrap;	 Catch:{ Exception -> 0x00e1 }
        r0 = r0.getId();	 Catch:{ Exception -> 0x00e1 }
        r0 = r1.generateSecret(r0);	 Catch:{ Exception -> 0x00e1 }
        r8 = org.bouncycastle.operator.jcajce.OperatorUtils.getJceKey(r8);	 Catch:{ Exception -> 0x00e1 }
        r8 = r8.getEncoded();	 Catch:{ Exception -> 0x00e1 }
        r1 = r7.helper;	 Catch:{ Exception -> 0x00e1 }
        r2 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.id_Gost28147_89_CryptoPro_KeyWrap;	 Catch:{ Exception -> 0x00e1 }
        r1 = r1.createCipher(r2);	 Catch:{ Exception -> 0x00e1 }
        r2 = new org.bouncycastle.jcajce.spec.GOST28147WrapParameterSpec;	 Catch:{ Exception -> 0x00e1 }
        r4 = r5.getEncryptionParamSet();	 Catch:{ Exception -> 0x00e1 }
        r6 = r5.getUkm();	 Catch:{ Exception -> 0x00e1 }
        r2.<init>(r4, r6);	 Catch:{ Exception -> 0x00e1 }
        r1.init(r3, r0, r2);	 Catch:{ Exception -> 0x00e1 }
        r0 = new javax.crypto.spec.SecretKeySpec;	 Catch:{ Exception -> 0x00e1 }
        r2 = "GOST";	 Catch:{ Exception -> 0x00e1 }
        r0.<init>(r8, r2);	 Catch:{ Exception -> 0x00e1 }
        r8 = r1.wrap(r0);	 Catch:{ Exception -> 0x00e1 }
        r0 = new org.bouncycastle.asn1.cryptopro.GostR3410KeyTransport;	 Catch:{ Exception -> 0x00e1 }
        r1 = new org.bouncycastle.asn1.cryptopro.Gost2814789EncryptedKey;	 Catch:{ Exception -> 0x00e1 }
        r2 = 0;	 Catch:{ Exception -> 0x00e1 }
        r3 = 32;	 Catch:{ Exception -> 0x00e1 }
        r2 = org.bouncycastle.util.Arrays.copyOfRange(r8, r2, r3);	 Catch:{ Exception -> 0x00e1 }
        r4 = 36;	 Catch:{ Exception -> 0x00e1 }
        r8 = org.bouncycastle.util.Arrays.copyOfRange(r8, r3, r4);	 Catch:{ Exception -> 0x00e1 }
        r1.<init>(r2, r8);	 Catch:{ Exception -> 0x00e1 }
        r0.<init>(r1, r5);	 Catch:{ Exception -> 0x00e1 }
        r8 = r0.getEncoded();	 Catch:{ Exception -> 0x00e1 }
        return r8;
    L_0x00e1:
        r8 = move-exception;
        r0 = new org.bouncycastle.operator.OperatorException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "exception wrapping key: ";
        r1.append(r2);
        r2 = r8.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r8);
        throw r0;
    L_0x00fd:
        r1 = r7.helper;
        r4 = r7.getAlgorithmIdentifier();
        r4 = r4.getAlgorithm();
        r5 = r7.extraMappings;
        r1 = r1.createAsymmetricWrapper(r4, r5);
        r4 = r7.helper;	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        r5 = r7.getAlgorithmIdentifier();	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        r4 = r4.createAlgorithmParameters(r5);	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        if (r4 == 0) goto L_0x0121;	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
    L_0x0119:
        r5 = r7.publicKey;	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        r6 = r7.random;	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        r1.init(r3, r5, r4, r6);	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        goto L_0x0128;	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
    L_0x0121:
        r4 = r7.publicKey;	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        r5 = r7.random;	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        r1.init(r3, r4, r5);	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
    L_0x0128:
        r3 = org.bouncycastle.operator.jcajce.OperatorUtils.getJceKey(r8);	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        r3 = r1.wrap(r3);	 Catch:{ InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131, InvalidKeyException -> 0x0131 }
        goto L_0x0132;
    L_0x0131:
        r3 = 0;
    L_0x0132:
        if (r3 != 0) goto L_0x0156;
    L_0x0134:
        r3 = r7.publicKey;	 Catch:{ InvalidKeyException -> 0x014f, GeneralSecurityException -> 0x0148 }
        r4 = r7.random;	 Catch:{ InvalidKeyException -> 0x014f, GeneralSecurityException -> 0x0148 }
        r1.init(r2, r3, r4);	 Catch:{ InvalidKeyException -> 0x014f, GeneralSecurityException -> 0x0148 }
        r8 = org.bouncycastle.operator.jcajce.OperatorUtils.getJceKey(r8);	 Catch:{ InvalidKeyException -> 0x014f, GeneralSecurityException -> 0x0148 }
        r8 = r8.getEncoded();	 Catch:{ InvalidKeyException -> 0x014f, GeneralSecurityException -> 0x0148 }
        r3 = r1.doFinal(r8);	 Catch:{ InvalidKeyException -> 0x014f, GeneralSecurityException -> 0x0148 }
        goto L_0x0156;
    L_0x0148:
        r8 = move-exception;
        r1 = new org.bouncycastle.operator.OperatorException;
        r1.<init>(r0, r8);
        throw r1;
    L_0x014f:
        r8 = move-exception;
        r1 = new org.bouncycastle.operator.OperatorException;
        r1.<init>(r0, r8);
        throw r1;
    L_0x0156:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.operator.jcajce.JceAsymmetricKeyWrapper.generateWrappedKey(org.bouncycastle.operator.GenericKey):byte[]");
    }

    public JceAsymmetricKeyWrapper setAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        this.extraMappings.put(aSN1ObjectIdentifier, str);
        return this;
    }

    public JceAsymmetricKeyWrapper setProvider(String str) {
        this.helper = new OperatorHelper(new NamedJcaJceHelper(str));
        return this;
    }

    public JceAsymmetricKeyWrapper setProvider(Provider provider) {
        this.helper = new OperatorHelper(new ProviderJcaJceHelper(provider));
        return this;
    }

    public JceAsymmetricKeyWrapper setSecureRandom(SecureRandom secureRandom) {
        this.random = secureRandom;
        return this;
    }
}
