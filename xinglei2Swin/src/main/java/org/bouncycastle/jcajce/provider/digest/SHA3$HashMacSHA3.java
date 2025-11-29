package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA3Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA3$HashMacSHA3 extends BaseMac {
    public SHA3$HashMacSHA3(int i) {
        super(new HMac(new SHA3Digest(i)));
    }
}
