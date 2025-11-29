package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_256_128 extends BaseMac {
    public Skein$SkeinMac_256_128() {
        super(new SkeinMac(256, 128));
    }
}
