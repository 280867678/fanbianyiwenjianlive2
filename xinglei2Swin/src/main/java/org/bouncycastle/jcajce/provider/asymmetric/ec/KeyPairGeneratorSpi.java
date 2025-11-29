package org.bouncycastle.jcajce.provider.asymmetric.ec;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.util.Hashtable;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECNamedCurveGenParameterSpec;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.jce.spec.ECParameterSpec;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.util.Integers;

public abstract class KeyPairGeneratorSpi extends KeyPairGenerator {

    public static class EC extends KeyPairGeneratorSpi {
        private static Hashtable ecParameters = new Hashtable();
        String algorithm;
        ProviderConfiguration configuration;
        Object ecParams = null;
        ECKeyPairGenerator engine = new ECKeyPairGenerator();
        boolean initialised = false;
        ECKeyGenerationParameters param;
        SecureRandom random = CryptoServicesRegistrar.getSecureRandom();
        int strength = ErrorCode.DECOUPLE_TPATCH_FAIL;

        static {
            ecParameters.put(Integers.valueOf(192), new ECGenParameterSpec("prime192v1"));
            ecParameters.put(Integers.valueOf(ErrorCode.DECOUPLE_TPATCH_FAIL), new ECGenParameterSpec("prime239v1"));
            ecParameters.put(Integers.valueOf(256), new ECGenParameterSpec("prime256v1"));
            ecParameters.put(Integers.valueOf(224), new ECGenParameterSpec("P-224"));
            ecParameters.put(Integers.valueOf(BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT), new ECGenParameterSpec("P-384"));
            ecParameters.put(Integers.valueOf(521), new ECGenParameterSpec("P-521"));
        }

        public EC() {
            String str = "EC";
            super(str);
            this.algorithm = str;
            this.configuration = BouncyCastleProvider.CONFIGURATION;
        }

        public EC(String str, ProviderConfiguration providerConfiguration) {
            super(str);
            this.algorithm = str;
            this.configuration = providerConfiguration;
        }

        protected ECKeyGenerationParameters createKeyGenParamsBC(ECParameterSpec eCParameterSpec, SecureRandom secureRandom) {
            return new ECKeyGenerationParameters(new ECDomainParameters(eCParameterSpec.getCurve(), eCParameterSpec.getG(), eCParameterSpec.getN(), eCParameterSpec.getH()), secureRandom);
        }

        protected ECKeyGenerationParameters createKeyGenParamsJCE(java.security.spec.ECParameterSpec eCParameterSpec, SecureRandom secureRandom) {
            if (eCParameterSpec instanceof ECNamedCurveSpec) {
                X9ECParameters domainParametersFromName = ECUtils.getDomainParametersFromName(((ECNamedCurveSpec) eCParameterSpec).getName());
                if (domainParametersFromName != null) {
                    return new ECKeyGenerationParameters(new ECDomainParameters(domainParametersFromName.getCurve(), domainParametersFromName.getG(), domainParametersFromName.getN(), domainParametersFromName.getH()), secureRandom);
                }
            }
            ECCurve convertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            return new ECKeyGenerationParameters(new ECDomainParameters(convertCurve, EC5Util.convertPoint(convertCurve, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf((long) eCParameterSpec.getCofactor())), secureRandom);
        }

        protected org.bouncycastle.jce.spec.ECNamedCurveSpec createNamedCurveSpec(java.lang.String r10) throws java.security.InvalidAlgorithmParameterException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r9 = this;
            r0 = org.bouncycastle.jcajce.provider.asymmetric.ec.ECUtils.getDomainParametersFromName(r10);
            if (r0 != 0) goto L_0x0053;
        L_0x0006:
            r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IllegalArgumentException -> 0x003c }
            r0.<init>(r10);	 Catch:{ IllegalArgumentException -> 0x003c }
            r0 = org.bouncycastle.asn1.x9.ECNamedCurveTable.getByOID(r0);	 Catch:{ IllegalArgumentException -> 0x003c }
            if (r0 != 0) goto L_0x0053;	 Catch:{ IllegalArgumentException -> 0x003c }
        L_0x0011:
            r0 = r9.configuration;	 Catch:{ IllegalArgumentException -> 0x003c }
            r0 = r0.getAdditionalECParameters();	 Catch:{ IllegalArgumentException -> 0x003c }
            r1 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IllegalArgumentException -> 0x003c }
            r1.<init>(r10);	 Catch:{ IllegalArgumentException -> 0x003c }
            r0 = r0.get(r1);	 Catch:{ IllegalArgumentException -> 0x003c }
            r0 = (org.bouncycastle.asn1.x9.X9ECParameters) r0;	 Catch:{ IllegalArgumentException -> 0x003c }
            if (r0 == 0) goto L_0x0025;	 Catch:{ IllegalArgumentException -> 0x003c }
        L_0x0024:
            goto L_0x0053;	 Catch:{ IllegalArgumentException -> 0x003c }
        L_0x0025:
            r0 = new java.security.InvalidAlgorithmParameterException;	 Catch:{ IllegalArgumentException -> 0x003c }
            r1 = new java.lang.StringBuilder;	 Catch:{ IllegalArgumentException -> 0x003c }
            r1.<init>();	 Catch:{ IllegalArgumentException -> 0x003c }
            r2 = "unknown curve OID: ";	 Catch:{ IllegalArgumentException -> 0x003c }
            r1.append(r2);	 Catch:{ IllegalArgumentException -> 0x003c }
            r1.append(r10);	 Catch:{ IllegalArgumentException -> 0x003c }
            r1 = r1.toString();	 Catch:{ IllegalArgumentException -> 0x003c }
            r0.<init>(r1);	 Catch:{ IllegalArgumentException -> 0x003c }
            throw r0;	 Catch:{ IllegalArgumentException -> 0x003c }
        L_0x003c:
            r0 = new java.security.InvalidAlgorithmParameterException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "unknown curve name: ";
            r1.append(r2);
            r1.append(r10);
            r10 = r1.toString();
            r0.<init>(r10);
            throw r0;
        L_0x0053:
            r7 = 0;
            r8 = new org.bouncycastle.jce.spec.ECNamedCurveSpec;
            r3 = r0.getCurve();
            r4 = r0.getG();
            r5 = r0.getN();
            r6 = r0.getH();
            r1 = r8;
            r2 = r10;
            r1.<init>(r2, r3, r4, r5, r6, r7);
            return r8;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi.EC.createNamedCurveSpec(java.lang.String):org.bouncycastle.jce.spec.ECNamedCurveSpec");
        }

        public KeyPair generateKeyPair() {
            if (!this.initialised) {
                initialize(this.strength, new SecureRandom());
            }
            AsymmetricCipherKeyPair generateKeyPair = this.engine.generateKeyPair();
            ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) generateKeyPair.getPublic();
            ECPrivateKeyParameters eCPrivateKeyParameters = (ECPrivateKeyParameters) generateKeyPair.getPrivate();
            Object obj = this.ecParams;
            PublicKey bCECPublicKey;
            if (obj instanceof ECParameterSpec) {
                ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
                bCECPublicKey = new BCECPublicKey(this.algorithm, eCPublicKeyParameters, eCParameterSpec, this.configuration);
                return new KeyPair(bCECPublicKey, new BCECPrivateKey(this.algorithm, eCPrivateKeyParameters, bCECPublicKey, eCParameterSpec, this.configuration));
            } else if (obj == null) {
                return new KeyPair(new BCECPublicKey(this.algorithm, eCPublicKeyParameters, this.configuration), new BCECPrivateKey(this.algorithm, eCPrivateKeyParameters, this.configuration));
            } else {
                java.security.spec.ECParameterSpec eCParameterSpec2 = (java.security.spec.ECParameterSpec) obj;
                bCECPublicKey = new BCECPublicKey(this.algorithm, eCPublicKeyParameters, eCParameterSpec2, this.configuration);
                return new KeyPair(bCECPublicKey, new BCECPrivateKey(this.algorithm, eCPrivateKeyParameters, bCECPublicKey, eCParameterSpec2, this.configuration));
            }
        }

        public void initialize(int r2, java.security.SecureRandom r3) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r1 = this;
            r1.strength = r2;
            r1.random = r3;
            r0 = ecParameters;
            r2 = org.bouncycastle.util.Integers.valueOf(r2);
            r2 = r0.get(r2);
            r2 = (java.security.spec.ECGenParameterSpec) r2;
            if (r2 == 0) goto L_0x001e;
        L_0x0012:
            r1.initialize(r2, r3);	 Catch:{ InvalidAlgorithmParameterException -> 0x0016 }
            return;
        L_0x0016:
            r2 = new java.security.InvalidParameterException;
            r3 = "key size not configurable.";
            r2.<init>(r3);
            throw r2;
        L_0x001e:
            r2 = new java.security.InvalidParameterException;
            r3 = "unknown key size.";
            r2.<init>(r3);
            throw r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi.EC.initialize(int, java.security.SecureRandom):void");
        }

        public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            ECParameterSpec ecImplicitlyCa;
            ECKeyGenerationParameters createKeyGenParamsJCE;
            if (algorithmParameterSpec == null) {
                ecImplicitlyCa = this.configuration.getEcImplicitlyCa();
                if (ecImplicitlyCa != null) {
                    this.ecParams = null;
                } else {
                    throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
                }
            } else if (algorithmParameterSpec instanceof ECParameterSpec) {
                this.ecParams = algorithmParameterSpec;
                ecImplicitlyCa = (ECParameterSpec) algorithmParameterSpec;
            } else if (algorithmParameterSpec instanceof java.security.spec.ECParameterSpec) {
                this.ecParams = algorithmParameterSpec;
                createKeyGenParamsJCE = createKeyGenParamsJCE((java.security.spec.ECParameterSpec) algorithmParameterSpec, secureRandom);
                this.param = createKeyGenParamsJCE;
                this.engine.init(this.param);
                this.initialised = true;
            } else {
                String name;
                if (algorithmParameterSpec instanceof ECGenParameterSpec) {
                    name = ((ECGenParameterSpec) algorithmParameterSpec).getName();
                } else if (algorithmParameterSpec instanceof ECNamedCurveGenParameterSpec) {
                    name = ((ECNamedCurveGenParameterSpec) algorithmParameterSpec).getName();
                } else {
                    String nameFrom = ECUtil.getNameFrom(algorithmParameterSpec);
                    if (nameFrom != null) {
                        initializeNamedCurve(nameFrom, secureRandom);
                        this.engine.init(this.param);
                        this.initialised = true;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("invalid parameterSpec: ");
                    stringBuilder.append(algorithmParameterSpec);
                    throw new InvalidAlgorithmParameterException(stringBuilder.toString());
                }
                initializeNamedCurve(name, secureRandom);
                this.engine.init(this.param);
                this.initialised = true;
            }
            createKeyGenParamsJCE = createKeyGenParamsBC(ecImplicitlyCa, secureRandom);
            this.param = createKeyGenParamsJCE;
            this.engine.init(this.param);
            this.initialised = true;
        }

        protected void initializeNamedCurve(String str, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            java.security.spec.ECParameterSpec createNamedCurveSpec = createNamedCurveSpec(str);
            this.ecParams = createNamedCurveSpec;
            this.param = createKeyGenParamsJCE(createNamedCurveSpec, secureRandom);
        }
    }

    public KeyPairGeneratorSpi(String str) {
        super(str);
    }
}
