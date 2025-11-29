package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.Shacal2Engine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Shacal2$CMAC extends BaseMac {
    public Shacal2$CMAC() {
        super(new CMac(new Shacal2Engine()));
    }
}
