package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.macs.DSTU7564Mac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DSTU7564$HashMac512 extends BaseMac {
    public DSTU7564$HashMac512() {
        super(new DSTU7564Mac(512));
    }
}
