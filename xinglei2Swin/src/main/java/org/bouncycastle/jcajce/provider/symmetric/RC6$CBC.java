package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC6Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC6$CBC extends BaseBlockCipher {
    public RC6$CBC() {
        super(new CBCBlockCipher(new RC6Engine()), 128);
    }
}
