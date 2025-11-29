package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.agreement.kdf.DHKEKGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$DHwithRFC2631KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$DHwithRFC2631KDF() {
        super("DHwithRFC2631KDF", new DHKEKGenerator(DigestFactory.createSHA1()));
    }
}
