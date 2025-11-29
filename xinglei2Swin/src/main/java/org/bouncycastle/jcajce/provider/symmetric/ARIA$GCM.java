package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class ARIA$GCM extends BaseBlockCipher {
    public ARIA$GCM() {
        super(new GCMBlockCipher(new ARIAEngine()));
    }
}
