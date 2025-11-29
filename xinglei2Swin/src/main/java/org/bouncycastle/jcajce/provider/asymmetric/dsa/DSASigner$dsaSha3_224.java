package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import org.bouncycastle.crypto.signers.DSASigner;
import org.bouncycastle.crypto.util.DigestFactory;

public class DSASigner$dsaSha3_224 extends DSASigner {
    public DSASigner$dsaSha3_224() {
        super(DigestFactory.createSHA3_224(), new DSASigner());
    }
}
