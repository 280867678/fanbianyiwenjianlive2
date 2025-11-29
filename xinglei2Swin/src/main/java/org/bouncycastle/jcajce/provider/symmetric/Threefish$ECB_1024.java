package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ThreefishEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Threefish$ECB_1024 extends BaseBlockCipher {
    public Threefish$ECB_1024() {
        super(new ThreefishEngine(1024));
    }
}
