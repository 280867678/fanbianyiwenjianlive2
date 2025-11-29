package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.IDEAEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class IDEA$CBC extends BaseBlockCipher {
    public IDEA$CBC() {
        super(new CBCBlockCipher(new IDEAEngine()), 64);
    }
}
