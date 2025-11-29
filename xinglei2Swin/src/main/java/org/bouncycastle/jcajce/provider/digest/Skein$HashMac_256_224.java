package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SkeinDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$HashMac_256_224 extends BaseMac {
    public Skein$HashMac_256_224() {
        super(new HMac(new SkeinDigest(256, 224)));
    }
}
