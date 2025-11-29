package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$DHwithSHA256CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$DHwithSHA256CKDF() {
        super("DHwithSHA256CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA256()));
    }
}
