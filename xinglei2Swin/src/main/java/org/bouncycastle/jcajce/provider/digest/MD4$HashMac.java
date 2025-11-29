package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.MD4Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class MD4$HashMac extends BaseMac {
    public MD4$HashMac() {
        super(new HMac(new MD4Digest()));
    }
}
