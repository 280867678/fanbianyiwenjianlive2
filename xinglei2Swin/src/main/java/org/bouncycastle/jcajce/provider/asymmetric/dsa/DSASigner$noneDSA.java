package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.crypto.signers.DSASigner;

public class DSASigner$noneDSA extends DSASigner {
    public DSASigner$noneDSA() {
        super(new NullDigest(), new DSASigner());
    }
}
