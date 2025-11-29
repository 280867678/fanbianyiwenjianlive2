package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.GOST3411_2012_256Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class GOST3411$HashMac2012_256 extends BaseMac {
    public GOST3411$HashMac2012_256() {
        super(new HMac(new GOST3411_2012_256Digest()));
    }
}
