package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DSTU7624$CBC256 extends BaseBlockCipher {
    public DSTU7624$CBC256() {
        super(new CBCBlockCipher(new DSTU7624Engine(256)), 256);
    }
}
