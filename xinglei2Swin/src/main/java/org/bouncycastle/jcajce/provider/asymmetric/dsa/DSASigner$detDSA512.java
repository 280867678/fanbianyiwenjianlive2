package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$detDSA512 extends DSASigner {
    public DSASigner$detDSA512() {
        super(DigestFactory.createSHA512(), new DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA512())));
    }
}
