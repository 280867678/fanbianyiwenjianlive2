package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$DHwithSHA224KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$DHwithSHA224KDF() {
        super("DHwithSHA224CKDF", new KDF2BytesGenerator(DigestFactory.createSHA224()));
    }
}
