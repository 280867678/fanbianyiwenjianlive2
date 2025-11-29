package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class SM4$ECB extends BaseBlockCipher {
    public SM4$ECB() {
        super(new SM4$ECB$1());
    }
}
