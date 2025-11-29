package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.GOST3411Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class GOST3411$HashMac extends BaseMac {
    public GOST3411$HashMac() {
        super(new HMac(new GOST3411Digest()));
    }
}
