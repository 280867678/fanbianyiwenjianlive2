package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_512_512 extends BaseMac {
    public Skein$SkeinMac_512_512() {
        super(new SkeinMac(512, 512));
    }
}
