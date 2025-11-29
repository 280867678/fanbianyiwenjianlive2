package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.TigerDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Tiger$HashMac extends BaseMac {
    public Tiger$HashMac() {
        super(new HMac(new TigerDigest()));
    }
}
