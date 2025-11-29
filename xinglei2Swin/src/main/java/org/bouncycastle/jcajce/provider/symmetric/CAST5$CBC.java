package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CAST5Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class CAST5$CBC extends BaseBlockCipher {
    public CAST5$CBC() {
        super(new CBCBlockCipher(new CAST5Engine()), 64);
    }
}
