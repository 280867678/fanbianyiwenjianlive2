package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Twofish$ECB extends BaseBlockCipher {
    public Twofish$ECB() {
        super(new Twofish$ECB$1());
    }
}
