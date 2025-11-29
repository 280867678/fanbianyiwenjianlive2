package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA512tDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA512$HashMacT224 extends BaseMac {
    public SHA512$HashMacT224() {
        super(new HMac(new SHA512tDigest(224)));
    }
}
