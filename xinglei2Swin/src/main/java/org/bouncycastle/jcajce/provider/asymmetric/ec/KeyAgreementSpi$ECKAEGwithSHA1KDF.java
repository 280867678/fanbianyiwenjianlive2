package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$ECKAEGwithSHA1KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$ECKAEGwithSHA1KDF() {
        super("ECKAEGwithSHA1KDF", new ECDHBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA1()));
    }
}
