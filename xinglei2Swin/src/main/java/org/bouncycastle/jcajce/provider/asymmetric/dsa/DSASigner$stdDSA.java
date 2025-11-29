package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$stdDSA extends DSASigner {
    public DSASigner$stdDSA() {
        super(DigestFactory.createSHA1(), new DSASigner());
    }
}
