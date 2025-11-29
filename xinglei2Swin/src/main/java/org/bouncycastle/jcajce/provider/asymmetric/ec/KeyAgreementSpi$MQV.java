package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.agreement.ECMQVBasicAgreement;

public class KeyAgreementSpi$MQV extends KeyAgreementSpi {
    public KeyAgreementSpi$MQV() {
        super("ECMQV", new ECMQVBasicAgreement(), null);
    }
}
