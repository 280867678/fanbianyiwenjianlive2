package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ThreefishEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Threefish$ECB_512 extends BaseBlockCipher {
    public Threefish$ECB_512() {
        super(new ThreefishEngine(512));
    }
}
