package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_256_224 extends BaseMac {
    public Skein$SkeinMac_256_224() {
        super(new SkeinMac(256, 224));
    }
}
