package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.MD5Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class MD5$HashMac extends BaseMac {
    public MD5$HashMac() {
        super(new HMac(new MD5Digest()));
    }
}
