package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.GOST3412_2015Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class GOST3412_2015$ECB extends BaseBlockCipher {
    public GOST3412_2015$ECB() {
        super(new GOST3412_2015Engine());
    }
}
