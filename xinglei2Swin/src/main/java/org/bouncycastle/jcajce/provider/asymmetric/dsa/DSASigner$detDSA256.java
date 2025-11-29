package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$detDSA256 extends DSASigner {
    public DSASigner$detDSA256() {
        super(DigestFactory.createSHA256(), new DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA256())));
    }
}
