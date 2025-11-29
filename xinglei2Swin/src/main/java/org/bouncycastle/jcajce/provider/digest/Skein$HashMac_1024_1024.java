package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SkeinDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$HashMac_1024_1024 extends BaseMac {
    public Skein$HashMac_1024_1024() {
        super(new HMac(new SkeinDigest(1024, 1024)));
    }
}
