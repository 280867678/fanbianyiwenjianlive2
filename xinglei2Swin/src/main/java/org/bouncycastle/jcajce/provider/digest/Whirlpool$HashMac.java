package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.WhirlpoolDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Whirlpool$HashMac extends BaseMac {
    public Whirlpool$HashMac() {
        super(new HMac(new WhirlpoolDigest()));
    }
}
