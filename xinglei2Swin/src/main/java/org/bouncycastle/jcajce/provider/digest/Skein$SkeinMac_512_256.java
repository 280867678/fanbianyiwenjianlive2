package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_512_256 extends BaseMac {
    public Skein$SkeinMac_512_256() {
        super(new SkeinMac(512, 256));
    }
}
