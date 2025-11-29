package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SM3Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SM3$HashMac extends BaseMac {
    public SM3$HashMac() {
        super(new HMac(new SM3Digest()));
    }
}
