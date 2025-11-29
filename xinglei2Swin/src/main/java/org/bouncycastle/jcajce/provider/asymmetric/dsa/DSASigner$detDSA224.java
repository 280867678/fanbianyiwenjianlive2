package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$detDSA224 extends DSASigner {
    public DSASigner$detDSA224() {
        super(DigestFactory.createSHA224(), new DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA224())));
    }
}
