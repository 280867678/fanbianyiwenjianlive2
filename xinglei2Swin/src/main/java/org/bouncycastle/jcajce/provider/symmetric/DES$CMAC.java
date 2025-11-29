package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DES$CMAC extends BaseMac {
    public DES$CMAC() {
        super(new CMac(new DESEngine()));
    }
}
