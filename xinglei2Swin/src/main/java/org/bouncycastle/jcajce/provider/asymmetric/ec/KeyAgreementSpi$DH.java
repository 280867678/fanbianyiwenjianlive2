package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;

public class KeyAgreementSpi$DH extends KeyAgreementSpi {
    public KeyAgreementSpi$DH() {
        super("ECDH", new ECDHBasicAgreement(), null);
    }
}
