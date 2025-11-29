package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA1$HashMac extends BaseMac {
    public SHA1$HashMac() {
        super(new HMac(new SHA1Digest()));
    }
}
