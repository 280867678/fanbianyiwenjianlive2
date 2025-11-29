package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import org.bouncycastle.crypto.agreement.ECVKOAgreement;
import org.bouncycastle.crypto.digests.GOST3411_2012_256Digest;

public class KeyAgreementSpi$ECVKO512 extends KeyAgreementSpi {
    public KeyAgreementSpi$ECVKO512() {
        super("ECGOST3410-2012-512", new ECVKOAgreement(new GOST3411_2012_256Digest()), null);
    }
}
