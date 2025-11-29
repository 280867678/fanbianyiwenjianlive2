package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$X25519withSHA384CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X25519withSHA384CKDF() {
        super("X25519withSHA384CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA384()));
    }
}
