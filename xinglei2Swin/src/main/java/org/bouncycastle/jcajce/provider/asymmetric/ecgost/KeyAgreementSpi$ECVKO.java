package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import org.bouncycastle.crypto.agreement.ECVKOAgreement;
import org.bouncycastle.crypto.digests.GOST3411Digest;

public class KeyAgreementSpi$ECVKO extends KeyAgreementSpi {
    public KeyAgreementSpi$ECVKO() {
        super("ECGOST3410", new ECVKOAgreement(new GOST3411Digest()), null);
    }
}
