package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public final class KeyAgreementSpi$X448withSHA512KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X448withSHA512KDF() {
        super("X448withSHA512KDF", new KDF2BytesGenerator(DigestFactory.createSHA512()));
    }
}
