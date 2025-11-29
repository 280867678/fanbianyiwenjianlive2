package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DSTU7624$CBC512 extends BaseBlockCipher {
    public DSTU7624$CBC512() {
        super(new CBCBlockCipher(new DSTU7624Engine(512)), 512);
    }
}
