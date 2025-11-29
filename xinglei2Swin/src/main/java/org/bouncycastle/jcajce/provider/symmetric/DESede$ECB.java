package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DESede$ECB extends BaseBlockCipher {
    public DESede$ECB() {
        super(new DESedeEngine());
    }
}
