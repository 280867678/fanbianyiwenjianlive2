package org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.RawAgreement;
import org.bouncycastle.crypto.agreement.X25519Agreement;
import org.bouncycastle.crypto.agreement.X448Agreement;
import org.bouncycastle.crypto.agreement.XDHUnifiedAgreement;
import org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import org.bouncycastle.crypto.params.XDHUPrivateParameters;
import org.bouncycastle.crypto.params.XDHUPublicParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import org.bouncycastle.jcajce.spec.DHUParameterSpec;
import org.bouncycastle.jcajce.spec.UserKeyingMaterialSpec;
import org.bouncycastle.jcajce.spec.XDHParameterSpec;

public class KeyAgreementSpi extends BaseAgreementSpi {
    private RawAgreement agreement;
    private DHUParameterSpec dhuSpec;
    private byte[] result;

    KeyAgreementSpi(String str) {
        super(str, null);
    }

    KeyAgreementSpi(String str, DerivationFunction derivationFunction) {
        super(str, derivationFunction);
    }

    private RawAgreement getAgreement(String str) throws InvalidKeyException {
        if (!this.kaAlgorithm.equals("XDH")) {
            if (!this.kaAlgorithm.startsWith(str)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("inappropriate key for ");
                stringBuilder.append(this.kaAlgorithm);
                throw new InvalidKeyException(stringBuilder.toString());
            }
        }
        int indexOf = this.kaAlgorithm.indexOf(85);
        boolean startsWith = str.startsWith(XDHParameterSpec.X448);
        return indexOf > 0 ? startsWith ? new XDHUnifiedAgreement(new X448Agreement()) : new XDHUnifiedAgreement(new X25519Agreement()) : startsWith ? new X448Agreement() : new X25519Agreement();
    }

    protected byte[] calcSecret() {
        return this.result;
    }

    protected Key engineDoPhase(Key key, boolean z) throws InvalidKeyException, IllegalStateException {
        StringBuilder stringBuilder;
        if (this.agreement == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.kaAlgorithm);
            stringBuilder.append(" not initialised.");
            throw new IllegalStateException(stringBuilder.toString());
        } else if (!z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.kaAlgorithm);
            stringBuilder.append(" can only be between two parties.");
            throw new IllegalStateException(stringBuilder.toString());
        } else if (key instanceof BCXDHPublicKey) {
            CipherParameters engineGetKeyParameters = ((BCXDHPublicKey) key).engineGetKeyParameters();
            this.result = new byte[this.agreement.getAgreementSize()];
            DHUParameterSpec dHUParameterSpec = this.dhuSpec;
            if (dHUParameterSpec != null) {
                this.agreement.calculateAgreement(new XDHUPublicParameters(engineGetKeyParameters, ((BCXDHPublicKey) dHUParameterSpec.getOtherPartyEphemeralKey()).engineGetKeyParameters()), this.result, 0);
            } else {
                this.agreement.calculateAgreement(engineGetKeyParameters, this.result, 0);
            }
            return null;
        } else {
            throw new InvalidKeyException("cannot identify XDH private key");
        }
    }

    protected void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        if (key instanceof BCXDHPrivateKey) {
            CipherParameters engineGetKeyParameters = ((BCXDHPrivateKey) key).engineGetKeyParameters();
            this.agreement = getAgreement(engineGetKeyParameters instanceof X448PrivateKeyParameters ? XDHParameterSpec.X448 : XDHParameterSpec.X25519);
            this.agreement.init(engineGetKeyParameters);
            if (this.kdf != null) {
                this.ukmParameters = new byte[0];
                return;
            } else {
                this.ukmParameters = null;
                return;
            }
        }
        throw new InvalidKeyException("cannot identify XDH private key");
    }

    protected void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (key instanceof BCXDHPrivateKey) {
            CipherParameters engineGetKeyParameters = ((BCXDHPrivateKey) key).engineGetKeyParameters();
            this.agreement = getAgreement(engineGetKeyParameters instanceof X448PrivateKeyParameters ? XDHParameterSpec.X448 : XDHParameterSpec.X25519);
            this.ukmParameters = null;
            if (!(algorithmParameterSpec instanceof DHUParameterSpec)) {
                this.agreement.init(engineGetKeyParameters);
                if (!(algorithmParameterSpec instanceof UserKeyingMaterialSpec)) {
                    throw new InvalidAlgorithmParameterException("unknown ParameterSpec");
                } else if (this.kdf != null) {
                    this.ukmParameters = ((UserKeyingMaterialSpec) algorithmParameterSpec).getUserKeyingMaterial();
                } else {
                    throw new InvalidAlgorithmParameterException("no KDF specified for UserKeyingMaterialSpec");
                }
            } else if (this.kaAlgorithm.indexOf(85) >= 0) {
                this.dhuSpec = (DHUParameterSpec) algorithmParameterSpec;
                this.ukmParameters = this.dhuSpec.getUserKeyingMaterial();
                this.agreement.init(new XDHUPrivateParameters(engineGetKeyParameters, ((BCXDHPrivateKey) this.dhuSpec.getEphemeralPrivateKey()).engineGetKeyParameters(), ((BCXDHPublicKey) this.dhuSpec.getEphemeralPublicKey()).engineGetKeyParameters()));
            } else {
                throw new InvalidAlgorithmParameterException("agreement algorithm not DHU based");
            }
            if (this.kdf != null && this.ukmParameters == null) {
                this.ukmParameters = new byte[0];
                return;
            }
            return;
        }
        throw new InvalidKeyException("cannot identify XDH private key");
    }
}
