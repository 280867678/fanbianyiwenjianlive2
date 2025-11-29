package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Serpent$ECB extends BaseBlockCipher {
    public Serpent$ECB() {
        super(new Serpent$ECB$1());
    }
}
