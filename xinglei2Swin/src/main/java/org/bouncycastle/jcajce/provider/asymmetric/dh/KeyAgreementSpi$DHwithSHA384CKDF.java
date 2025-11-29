package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$DHwithSHA384CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$DHwithSHA384CKDF() {
        super("DHwithSHA384CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA384()));
    }
}
