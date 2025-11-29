package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.KeccakDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Keccak$HashMac256 extends BaseMac {
    public Keccak$HashMac256() {
        super(new HMac(new KeccakDigest(256)));
    }
}
