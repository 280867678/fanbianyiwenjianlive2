package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.IDEAEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class IDEA$ECB extends BaseBlockCipher {
    public IDEA$ECB() {
        super(new IDEAEngine());
    }
}
