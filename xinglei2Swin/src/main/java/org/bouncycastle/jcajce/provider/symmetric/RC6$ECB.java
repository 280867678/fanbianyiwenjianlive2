package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC6$ECB extends BaseBlockCipher {
    public RC6$ECB() {
        super(new RC6$ECB$1());
    }
}
