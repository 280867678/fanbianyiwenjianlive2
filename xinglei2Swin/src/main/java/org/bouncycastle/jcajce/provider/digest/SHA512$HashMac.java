package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA512$HashMac extends BaseMac {
    public SHA512$HashMac() {
        super(new HMac(new SHA512Digest()));
    }
}
