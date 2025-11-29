package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$X448withSHA384CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X448withSHA384CKDF() {
        super("X448withSHA384CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA384()));
    }
}
