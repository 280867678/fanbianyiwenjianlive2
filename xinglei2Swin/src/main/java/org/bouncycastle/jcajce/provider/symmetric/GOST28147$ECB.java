package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.GOST28147Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class GOST28147$ECB extends BaseBlockCipher {
    public GOST28147$ECB() {
        super(new GOST28147Engine());
    }
}
