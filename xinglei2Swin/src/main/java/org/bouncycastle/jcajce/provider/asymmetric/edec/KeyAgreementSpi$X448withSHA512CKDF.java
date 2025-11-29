package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public final class KeyAgreementSpi$X448withSHA512CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X448withSHA512CKDF() {
        super("X448withSHA512CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA512()));
    }
}
