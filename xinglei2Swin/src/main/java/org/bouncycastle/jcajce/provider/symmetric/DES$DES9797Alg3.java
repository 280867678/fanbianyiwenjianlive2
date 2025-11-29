package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.macs.ISO9797Alg3Mac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DES$DES9797Alg3 extends BaseMac {
    public DES$DES9797Alg3() {
        super(new ISO9797Alg3Mac(new DESEngine()));
    }
}
