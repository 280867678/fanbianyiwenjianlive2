package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.GOST3412_2015Engine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class GOST3412_2015$Mac extends BaseMac {
    public GOST3412_2015$Mac() {
        super(new CMac(new GOST3412_2015Engine()));
    }
}
