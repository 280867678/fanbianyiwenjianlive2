package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$dsa256 extends DSASigner {
    public DSASigner$dsa256() {
        super(DigestFactory.createSHA256(), new DSASigner());
    }
}
