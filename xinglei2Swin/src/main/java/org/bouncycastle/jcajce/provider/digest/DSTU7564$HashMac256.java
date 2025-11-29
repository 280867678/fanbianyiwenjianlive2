package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.macs.DSTU7564Mac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DSTU7564$HashMac256 extends BaseMac {
    public DSTU7564$HashMac256() {
        super(new DSTU7564Mac(256));
    }
}
