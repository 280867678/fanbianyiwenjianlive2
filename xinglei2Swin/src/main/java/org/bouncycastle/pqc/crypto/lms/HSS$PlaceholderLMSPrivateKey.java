package org.bouncycastle.pqc.crypto.lms;

class HSS$PlaceholderLMSPrivateKey extends LMSPrivateKeyParameters {
    public HSS$PlaceholderLMSPrivateKey(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, int i, byte[] bArr, int i2, byte[] bArr2) {
        super(lMSigParameters, lMOtsParameters, i, bArr, i2, bArr2);
    }

    LMOtsPrivateKey getNextOtsPrivateKey() {
        throw new RuntimeException("placeholder only");
    }

    public LMSPublicKeyParameters getPublicKey() {
        throw new RuntimeException("placeholder only");
    }
}
