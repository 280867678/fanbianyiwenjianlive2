package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.TigerDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Tiger$PBEWithHashMac extends BaseMac {
    public Tiger$PBEWithHashMac() {
        super(new HMac(new TigerDigest()), 2, 3, 192);
    }
}
