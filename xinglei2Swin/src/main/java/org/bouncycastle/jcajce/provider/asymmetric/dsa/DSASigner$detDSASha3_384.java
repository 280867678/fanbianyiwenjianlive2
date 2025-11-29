package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$detDSASha3_384 extends DSASigner {
    public DSASigner$detDSASha3_384() {
        super(DigestFactory.createSHA3_384(), new DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA3_384())));
    }
}
