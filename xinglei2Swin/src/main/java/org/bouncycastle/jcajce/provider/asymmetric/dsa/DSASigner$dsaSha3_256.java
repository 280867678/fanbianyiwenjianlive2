package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$dsaSha3_256 extends DSASigner {
    public DSASigner$dsaSha3_256() {
        super(DigestFactory.createSHA3_256(), new DSASigner());
    }
}
