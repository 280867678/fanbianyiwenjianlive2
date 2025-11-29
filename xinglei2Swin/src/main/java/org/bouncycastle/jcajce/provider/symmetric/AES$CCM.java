package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$CCM extends BaseBlockCipher {
    public AES$CCM() {
        super(new CCMBlockCipher(new AESEngine()), false, 12);
    }
}
