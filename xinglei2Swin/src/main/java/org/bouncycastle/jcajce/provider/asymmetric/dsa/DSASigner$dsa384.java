package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$dsa384 extends DSASigner {
    public DSASigner$dsa384() {
        super(DigestFactory.createSHA384(), new DSASigner());
    }
}
