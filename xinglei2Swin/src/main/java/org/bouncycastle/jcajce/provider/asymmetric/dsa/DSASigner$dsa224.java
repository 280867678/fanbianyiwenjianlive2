package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$dsa224 extends DSASigner {
    public DSASigner$dsa224() {
        super(DigestFactory.createSHA224(), new DSASigner());
    }
}
