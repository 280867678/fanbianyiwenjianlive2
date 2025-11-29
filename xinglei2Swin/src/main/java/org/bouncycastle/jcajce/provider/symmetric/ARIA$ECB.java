package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class ARIA$ECB extends BaseBlockCipher {
    public ARIA$ECB() {
        super(new ARIA$ECB$1());
    }
}
