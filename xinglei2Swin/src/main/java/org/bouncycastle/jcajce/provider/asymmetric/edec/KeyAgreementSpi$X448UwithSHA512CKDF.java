package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.agreement.kdf.ConcatenationKDFGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$X448UwithSHA512CKDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X448UwithSHA512CKDF() {
        super("X448UwithSHA512CKDF", new ConcatenationKDFGenerator(DigestFactory.createSHA512()));
    }
}
