package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.crypto.modes.KCTRBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DSTU7624$CTR128 extends BaseBlockCipher {
    public DSTU7624$CTR128() {
        super(new BufferedBlockCipher(new KCTRBlockCipher(new DSTU7624Engine(128))), 128);
    }
}
