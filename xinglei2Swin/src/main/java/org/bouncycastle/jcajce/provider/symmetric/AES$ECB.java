package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$ECB extends BaseBlockCipher {
    public AES$ECB() {
        super(new AES$ECB$1());
    }
}
