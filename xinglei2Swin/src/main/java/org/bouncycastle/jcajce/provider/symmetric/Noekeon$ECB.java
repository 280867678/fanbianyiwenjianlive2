package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Noekeon$ECB extends BaseBlockCipher {
    public Noekeon$ECB() {
        super(new Noekeon$ECB$1());
    }
}
