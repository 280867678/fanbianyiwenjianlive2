package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC532Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC5$CBC32 extends BaseBlockCipher {
    public RC5$CBC32() {
        super(new CBCBlockCipher(new RC532Engine()), 64);
    }
}
