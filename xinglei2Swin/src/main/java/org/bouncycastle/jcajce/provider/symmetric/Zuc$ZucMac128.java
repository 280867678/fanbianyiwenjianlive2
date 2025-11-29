package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.Zuc128Mac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Zuc$ZucMac128 extends BaseMac {
    public Zuc$ZucMac128() {
        super(new Zuc128Mac());
    }
}
