package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.agreement.ECDHCUnifiedAgreement;

public class KeyAgreementSpi$DHUC extends KeyAgreementSpi {
    public KeyAgreementSpi$DHUC() {
        super("ECCDHU", new ECDHCUnifiedAgreement(), null);
    }
}
