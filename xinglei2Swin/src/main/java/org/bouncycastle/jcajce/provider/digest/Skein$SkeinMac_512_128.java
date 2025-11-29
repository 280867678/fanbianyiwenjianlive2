package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_512_128 extends BaseMac {
    public Skein$SkeinMac_512_128() {
        super(new SkeinMac(512, 128));
    }
}
