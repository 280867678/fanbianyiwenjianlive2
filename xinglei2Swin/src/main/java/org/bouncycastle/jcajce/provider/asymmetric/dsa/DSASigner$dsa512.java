package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$dsa512 extends DSASigner {
    public DSASigner$dsa512() {
        super(DigestFactory.createSHA512(), new DSASigner());
    }
}
