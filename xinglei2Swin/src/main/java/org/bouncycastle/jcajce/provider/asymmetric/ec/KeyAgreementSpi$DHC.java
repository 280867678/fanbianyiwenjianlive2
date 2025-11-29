package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.agreement.ECDHCBasicAgreement;

public class KeyAgreementSpi$DHC extends KeyAgreementSpi {
    public KeyAgreementSpi$DHC() {
        super("ECDHC", new ECDHCBasicAgreement(), null);
    }
}
