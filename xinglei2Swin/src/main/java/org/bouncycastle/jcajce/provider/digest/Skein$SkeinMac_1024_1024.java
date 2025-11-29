package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_1024_1024 extends BaseMac {
    public Skein$SkeinMac_1024_1024() {
        super(new SkeinMac(1024, 1024));
    }
}
