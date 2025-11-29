package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.RIPEMD256Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RIPEMD256$HashMac extends BaseMac {
    public RIPEMD256$HashMac() {
        super(new HMac(new RIPEMD256Digest()));
    }
}
