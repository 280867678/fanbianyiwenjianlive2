package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.RIPEMD320Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RIPEMD320$HashMac extends BaseMac {
    public RIPEMD320$HashMac() {
        super(new HMac(new RIPEMD320Digest()));
    }
}
