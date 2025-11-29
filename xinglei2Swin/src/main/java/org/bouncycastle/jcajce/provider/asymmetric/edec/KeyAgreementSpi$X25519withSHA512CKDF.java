package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$X25519withSHA512CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X25519withSHA512CKDF() {
        super("X25519withSHA512CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA512()));
    }
}
