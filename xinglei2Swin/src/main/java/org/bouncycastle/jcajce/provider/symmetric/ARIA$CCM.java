package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.modes.CCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class ARIA$CCM extends BaseBlockCipher {
    public ARIA$CCM() {
        super(new CCMBlockCipher(new ARIAEngine()), false, 12);
    }
}
