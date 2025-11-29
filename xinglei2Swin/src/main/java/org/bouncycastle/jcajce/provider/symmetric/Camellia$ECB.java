package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Camellia$ECB extends BaseBlockCipher {
    public Camellia$ECB() {
        super(new Camellia$ECB$1());
    }
}
