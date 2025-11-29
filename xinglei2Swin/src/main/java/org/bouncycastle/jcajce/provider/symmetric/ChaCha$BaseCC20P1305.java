package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.modes.ChaCha20Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class ChaCha$BaseCC20P1305 extends BaseBlockCipher {
    public ChaCha$BaseCC20P1305() {
        super(new ChaCha20Poly1305(), true, 12);
    }
}
