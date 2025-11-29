package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Rijndael$ECB extends BaseBlockCipher {
    public Rijndael$ECB() {
        super(new Rijndael$ECB$1());
    }
}
