package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class SEED$ECB extends BaseBlockCipher {
    public SEED$ECB() {
        super(new SEED$ECB$1());
    }
}
