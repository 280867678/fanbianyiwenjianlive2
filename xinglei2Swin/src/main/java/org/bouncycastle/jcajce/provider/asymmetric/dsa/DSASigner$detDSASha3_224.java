package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$detDSASha3_224 extends DSASigner {
    public DSASigner$detDSASha3_224() {
        super(DigestFactory.createSHA3_224(), new DSASigner(new HMacDSAKCalculator(DigestFactory.createSHA3_224())));
    }
}
