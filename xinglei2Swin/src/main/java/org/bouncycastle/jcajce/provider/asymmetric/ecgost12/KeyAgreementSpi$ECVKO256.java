package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import org.bouncycastle.crypto.agreement.ECVKOAgreement;
import org.bouncycastle.crypto.digests.GOST3411_2012_256Digest;

public class KeyAgreementSpi$ECVKO256 extends KeyAgreementSpi {
    public KeyAgreementSpi$ECVKO256() {
        super("ECGOST3410-2012-256", new ECVKOAgreement(new GOST3411_2012_256Digest()), null);
    }
}
