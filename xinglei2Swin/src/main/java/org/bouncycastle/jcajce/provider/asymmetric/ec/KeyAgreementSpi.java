package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.x9.X9IntegerConverter;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.agreement.ECDHCUnifiedAgreement;
import org.bouncycastle.crypto.agreement.ECMQVBasicAgreement;
import org.bouncycastle.crypto.params.ECDHUPrivateParameters;
import org.bouncycastle.crypto.params.ECDHUPublicParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.MQVPrivateParameters;
import org.bouncycastle.crypto.params.MQVPublicParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.spec.DHUParameterSpec;
import org.bouncycastle.jcajce.spec.MQVParameterSpec;
import org.bouncycastle.jcajce.spec.UserKeyingMaterialSpec;
import org.bouncycastle.jce.interfaces.ECPrivateKey;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.interfaces.MQVPrivateKey;
import org.bouncycastle.jce.interfaces.MQVPublicKey;
import org.bouncycastle.util.Arrays;

public class KeyAgreementSpi extends BaseAgreementSpi {
    private static final X9IntegerConverter converter = new X9IntegerConverter();
    private Object agreement;
    private DHUParameterSpec dheParameters;
    private String kaAlgorithm;
    private MQVParameterSpec mqvParameters;
    private ECDomainParameters parameters;
    private byte[] result;

    protected KeyAgreementSpi(String str, BasicAgreement basicAgreement, DerivationFunction derivationFunction) {
        super(str, derivationFunction);
        this.kaAlgorithm = str;
        this.agreement = basicAgreement;
    }

    protected KeyAgreementSpi(String str, ECDHCUnifiedAgreement eCDHCUnifiedAgreement, DerivationFunction derivationFunction) {
        super(str, derivationFunction);
        this.kaAlgorithm = str;
        this.agreement = eCDHCUnifiedAgreement;
    }

    private static String getSimpleName(Class cls) {
        String name = cls.getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }

    private void initFromKey(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        Object obj = this.agreement;
        String str = " for initialisation";
        String str2 = " key agreement requires ";
        byte[] bArr = null;
        StringBuilder stringBuilder;
        ECPrivateKeyParameters eCPrivateKeyParameters;
        ECPublicKeyParameters eCPublicKeyParameters;
        CipherParameters mQVPrivateParameters;
        if (obj instanceof ECMQVBasicAgreement) {
            ECKeyParameters eCKeyParameters;
            this.mqvParameters = null;
            boolean z = key instanceof MQVPrivateKey;
            if (!z) {
                if (!(algorithmParameterSpec instanceof MQVParameterSpec)) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(this.kaAlgorithm);
                    stringBuilder.append(str2);
                    stringBuilder.append(getSimpleName(MQVParameterSpec.class));
                    stringBuilder.append(str);
                    throw new InvalidAlgorithmParameterException(stringBuilder.toString());
                }
            }
            if (z) {
                MQVPrivateKey mQVPrivateKey = (MQVPrivateKey) key;
                ECKeyParameters eCKeyParameters2 = (ECPrivateKeyParameters) ECUtil.generatePrivateKeyParameter(mQVPrivateKey.getStaticPrivateKey());
                eCPrivateKeyParameters = (ECPrivateKeyParameters) ECUtil.generatePrivateKeyParameter(mQVPrivateKey.getEphemeralPrivateKey());
                if (mQVPrivateKey.getEphemeralPublicKey() != null) {
                    eCPublicKeyParameters = (ECPublicKeyParameters) ECUtils.generatePublicKeyParameter(mQVPrivateKey.getEphemeralPublicKey());
                }
                eCKeyParameters = eCKeyParameters2;
            } else {
                MQVParameterSpec mQVParameterSpec = (MQVParameterSpec) algorithmParameterSpec;
                eCKeyParameters = (ECPrivateKeyParameters) ECUtil.generatePrivateKeyParameter((PrivateKey) key);
                eCPrivateKeyParameters = (ECPrivateKeyParameters) ECUtil.generatePrivateKeyParameter(mQVParameterSpec.getEphemeralPrivateKey());
                if (mQVParameterSpec.getEphemeralPublicKey() != null) {
                    eCPublicKeyParameters = (ECPublicKeyParameters) ECUtils.generatePublicKeyParameter(mQVParameterSpec.getEphemeralPublicKey());
                }
                this.mqvParameters = mQVParameterSpec;
                this.ukmParameters = mQVParameterSpec.getUserKeyingMaterial();
            }
            mQVPrivateParameters = new MQVPrivateParameters(eCKeyParameters, eCPrivateKeyParameters, eCPublicKeyParameters);
            this.parameters = eCKeyParameters.getParameters();
            ((ECMQVBasicAgreement) this.agreement).init(mQVPrivateParameters);
        } else if (algorithmParameterSpec instanceof DHUParameterSpec) {
            if (obj instanceof ECDHCUnifiedAgreement) {
                DHUParameterSpec dHUParameterSpec = (DHUParameterSpec) algorithmParameterSpec;
                r6 = (ECPrivateKeyParameters) ECUtil.generatePrivateKeyParameter((PrivateKey) key);
                eCPrivateKeyParameters = (ECPrivateKeyParameters) ECUtil.generatePrivateKeyParameter(dHUParameterSpec.getEphemeralPrivateKey());
                if (dHUParameterSpec.getEphemeralPublicKey() != null) {
                    eCPublicKeyParameters = (ECPublicKeyParameters) ECUtils.generatePublicKeyParameter(dHUParameterSpec.getEphemeralPublicKey());
                }
                this.dheParameters = dHUParameterSpec;
                this.ukmParameters = dHUParameterSpec.getUserKeyingMaterial();
                mQVPrivateParameters = new ECDHUPrivateParameters(r6, eCPrivateKeyParameters, eCPublicKeyParameters);
                this.parameters = r6.getParameters();
                ((ECDHCUnifiedAgreement) this.agreement).init(mQVPrivateParameters);
                return;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.kaAlgorithm);
            stringBuilder.append(" key agreement cannot be used with ");
            stringBuilder.append(getSimpleName(DHUParameterSpec.class));
            throw new InvalidAlgorithmParameterException(stringBuilder.toString());
        } else if (key instanceof PrivateKey) {
            if (this.kdf == null) {
                if (algorithmParameterSpec instanceof UserKeyingMaterialSpec) {
                    throw new InvalidAlgorithmParameterException("no KDF specified for UserKeyingMaterialSpec");
                }
            }
            r6 = (ECPrivateKeyParameters) ECUtil.generatePrivateKeyParameter((PrivateKey) key);
            this.parameters = r6.getParameters();
            if (algorithmParameterSpec instanceof UserKeyingMaterialSpec) {
                bArr = ((UserKeyingMaterialSpec) algorithmParameterSpec).getUserKeyingMaterial();
            }
            this.ukmParameters = bArr;
            ((BasicAgreement) this.agreement).init(r6);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.kaAlgorithm);
            stringBuilder.append(str2);
            stringBuilder.append(getSimpleName(ECPrivateKey.class));
            stringBuilder.append(str);
            throw new InvalidKeyException(stringBuilder.toString());
        }
    }

    protected byte[] bigIntToBytes(BigInteger bigInteger) {
        X9IntegerConverter x9IntegerConverter = converter;
        return x9IntegerConverter.integerToBytes(bigInteger, x9IntegerConverter.getByteLength(this.parameters.getCurve()));
    }

    protected byte[] calcSecret() {
        return Arrays.clone(this.result);
    }

    protected Key engineDoPhase(Key key, boolean z) throws InvalidKeyException, IllegalStateException {
        StringBuilder stringBuilder;
        if (this.parameters == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.kaAlgorithm);
            stringBuilder.append(" not initialised.");
            throw new IllegalStateException(stringBuilder.toString());
        } else if (z) {
            CipherParameters mQVPublicParameters;
            Object obj = this.agreement;
            if (obj instanceof ECMQVBasicAgreement) {
                if (key instanceof MQVPublicKey) {
                    MQVPublicKey mQVPublicKey = (MQVPublicKey) key;
                    mQVPublicParameters = new MQVPublicParameters((ECPublicKeyParameters) ECUtils.generatePublicKeyParameter(mQVPublicKey.getStaticKey()), (ECPublicKeyParameters) ECUtils.generatePublicKeyParameter(mQVPublicKey.getEphemeralKey()));
                } else {
                    mQVPublicParameters = new MQVPublicParameters((ECPublicKeyParameters) ECUtils.generatePublicKeyParameter((PublicKey) key), (ECPublicKeyParameters) ECUtils.generatePublicKeyParameter(this.mqvParameters.getOtherPartyEphemeralKey()));
                }
            } else if (obj instanceof ECDHCUnifiedAgreement) {
                mQVPublicParameters = new ECDHUPublicParameters((ECPublicKeyParameters) ECUtils.generatePublicKeyParameter((PublicKey) key), (ECPublicKeyParameters) ECUtils.generatePublicKeyParameter(this.dheParameters.getOtherPartyEphemeralKey()));
            } else if (key instanceof PublicKey) {
                mQVPublicParameters = ECUtils.generatePublicKeyParameter((PublicKey) key);
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(this.kaAlgorithm);
                stringBuilder.append(" key agreement requires ");
                stringBuilder.append(getSimpleName(ECPublicKey.class));
                stringBuilder.append(" for doPhase");
                throw new InvalidKeyException(stringBuilder.toString());
            }
            try {
                if (this.agreement instanceof BasicAgreement) {
                    this.result = bigIntToBytes(((BasicAgreement) this.agreement).calculateAgreement(mQVPublicParameters));
                } else {
                    this.result = ((ECDHCUnifiedAgreement) this.agreement).calculateAgreement(mQVPublicParameters);
                }
                return null;
            } catch (final Exception e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("calculation failed: ");
                stringBuilder2.append(e.getMessage());
                throw new InvalidKeyException(stringBuilder2.toString()) {
                    public Throwable getCause() {
                        return e;
                    }
                };
            }
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.kaAlgorithm);
            stringBuilder.append(" can only be between two parties.");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    protected void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            initFromKey(key, null);
        } catch (InvalidAlgorithmParameterException e) {
            throw new InvalidKeyException(e.getMessage());
        }
    }

    protected void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec == null || (algorithmParameterSpec instanceof MQVParameterSpec) || (algorithmParameterSpec instanceof UserKeyingMaterialSpec))) {
            if (!(algorithmParameterSpec instanceof DHUParameterSpec)) {
                throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
            }
        }
        initFromKey(key, algorithmParameterSpec);
    }
}
