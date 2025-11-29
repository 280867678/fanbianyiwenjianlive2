package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.Zuc256Mac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Zuc$ZucMac256_32 extends BaseMac {
    public Zuc$ZucMac256_32() {
        super(new Zuc256Mac(32));
    }
}
