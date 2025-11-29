package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.Zuc256Mac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Zuc$ZucMac256_64 extends BaseMac {
    public Zuc$ZucMac256_64() {
        super(new Zuc256Mac(64));
    }
}
