package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public final class KeyAgreementSpi$X25519withSHA256CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X25519withSHA256CKDF() {
        super("X25519withSHA256CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA256()));
    }
}
