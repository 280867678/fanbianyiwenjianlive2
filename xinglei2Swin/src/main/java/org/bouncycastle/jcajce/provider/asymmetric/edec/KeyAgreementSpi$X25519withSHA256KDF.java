package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public final class KeyAgreementSpi$X25519withSHA256KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X25519withSHA256KDF() {
        super("X25519withSHA256KDF", new KDF2BytesGenerator(DigestFactory.createSHA256()));
    }
}
