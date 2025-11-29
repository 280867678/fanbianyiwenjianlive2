package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.RIPEMD128Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RIPEMD128$HashMac extends BaseMac {
    public RIPEMD128$HashMac() {
        super(new HMac(new RIPEMD128Digest()));
    }
}
