package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.crypto.modes.KGCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DSTU7624$GCM256 extends BaseBlockCipher {
    public DSTU7624$GCM256() {
        super(new KGCMBlockCipher(new DSTU7624Engine(256)));
    }
}
