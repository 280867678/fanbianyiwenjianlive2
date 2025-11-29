package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public final class KeyAgreementSpi$X448withSHA256CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X448withSHA256CKDF() {
        super("X448withSHA256CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA256()));
    }
}
