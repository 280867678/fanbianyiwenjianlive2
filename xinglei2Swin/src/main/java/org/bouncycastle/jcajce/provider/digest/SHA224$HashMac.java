package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA224Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA224$HashMac extends BaseMac {
    public SHA224$HashMac() {
        super(new HMac(new SHA224Digest()));
    }
}
