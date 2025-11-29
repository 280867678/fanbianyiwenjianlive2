package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.crypto.modes.KCCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DSTU7624$CCM512 extends BaseBlockCipher {
    public DSTU7624$CCM512() {
        super(new KCCMBlockCipher(new DSTU7624Engine(512)));
    }
}
