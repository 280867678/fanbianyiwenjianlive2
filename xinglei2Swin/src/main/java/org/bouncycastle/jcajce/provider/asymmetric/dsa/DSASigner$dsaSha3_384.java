package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$dsaSha3_384 extends DSASigner {
    public DSASigner$dsaSha3_384() {
        super(DigestFactory.createSHA3_384(), new DSASigner());
    }
}
