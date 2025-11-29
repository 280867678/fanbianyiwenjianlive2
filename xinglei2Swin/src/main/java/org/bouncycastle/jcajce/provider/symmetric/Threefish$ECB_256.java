package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ThreefishEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Threefish$ECB_256 extends BaseBlockCipher {
    public Threefish$ECB_256() {
        super(new ThreefishEngine(256));
    }
}
