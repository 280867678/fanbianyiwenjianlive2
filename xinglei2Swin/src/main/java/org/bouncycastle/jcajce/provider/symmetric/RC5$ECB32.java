package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC532Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC5$ECB32 extends BaseBlockCipher {
    public RC5$ECB32() {
        super(new RC532Engine());
    }
}
