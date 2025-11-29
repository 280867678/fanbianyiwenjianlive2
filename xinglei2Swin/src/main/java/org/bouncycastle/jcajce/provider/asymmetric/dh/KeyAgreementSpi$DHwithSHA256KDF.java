package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$DHwithSHA256KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$DHwithSHA256KDF() {
        super("DHwithSHA256CKDF", new KDF2BytesGenerator(DigestFactory.createSHA256()));
    }
}
