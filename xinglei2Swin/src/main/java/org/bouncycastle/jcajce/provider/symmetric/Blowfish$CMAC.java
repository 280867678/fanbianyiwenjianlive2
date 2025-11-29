package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.BlowfishEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Blowfish$CMAC extends BaseMac {
    public Blowfish$CMAC() {
        super(new CMac(new BlowfishEngine()));
    }
}
