package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.Zuc256Mac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Zuc$ZucMac256 extends BaseMac {
    public Zuc$ZucMac256() {
        super(new Zuc256Mac(128));
    }
}
