package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$detDSA extends DSASigner {
    public DSASigner$detDSA() {
        super(DigestFactory.createSHA1(), new DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA1())));
    }
}
