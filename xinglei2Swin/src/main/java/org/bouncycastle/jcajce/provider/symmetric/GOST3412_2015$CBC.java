package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.GOST3412_2015Engine;
import org.bouncycastle.crypto.modes.G3413CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class GOST3412_2015$CBC extends BaseBlockCipher {
    public GOST3412_2015$CBC() {
        super(new G3413CBCBlockCipher(new GOST3412_2015Engine()), false, 128);
    }
}
