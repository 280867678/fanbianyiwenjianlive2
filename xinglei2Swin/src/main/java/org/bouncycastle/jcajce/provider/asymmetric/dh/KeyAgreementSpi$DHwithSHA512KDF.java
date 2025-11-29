package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$DHwithSHA512KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$DHwithSHA512KDF() {
        super("DHwithSHA512KDF", new KDF2BytesGenerator(DigestFactory.createSHA512()));
    }
}
