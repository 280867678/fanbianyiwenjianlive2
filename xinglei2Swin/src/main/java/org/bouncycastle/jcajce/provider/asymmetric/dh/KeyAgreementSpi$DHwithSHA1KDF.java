package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$DHwithSHA1KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$DHwithSHA1KDF() {
        super("DHwithSHA1CKDF", new KDF2BytesGenerator(DigestFactory.createSHA1()));
    }
}
