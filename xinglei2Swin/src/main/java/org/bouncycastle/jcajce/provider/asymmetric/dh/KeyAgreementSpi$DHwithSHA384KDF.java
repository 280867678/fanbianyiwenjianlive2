package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$DHwithSHA384KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$DHwithSHA384KDF() {
        super("DHwithSHA384KDF", new KDF2BytesGenerator(DigestFactory.createSHA384()));
    }
}
