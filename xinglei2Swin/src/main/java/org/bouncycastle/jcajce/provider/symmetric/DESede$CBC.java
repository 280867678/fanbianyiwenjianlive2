package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DESede$CBC extends BaseBlockCipher {
    public DESede$CBC() {
        super(new CBCBlockCipher(new DESedeEngine()), 64);
    }
}
