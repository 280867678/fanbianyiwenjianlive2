package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$detDSA384 extends DSASigner {
    public DSASigner$detDSA384() {
        super(DigestFactory.createSHA384(), new DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA384())));
    }
}
