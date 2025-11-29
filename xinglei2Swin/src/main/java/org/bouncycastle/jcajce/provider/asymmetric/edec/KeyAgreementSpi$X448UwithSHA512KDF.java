package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$X448UwithSHA512KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$X448UwithSHA512KDF() {
        super("X448UwithSHA512KDF", new KDF2BytesGenerator(DigestFactory.createSHA512()));
    }
}
