package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$GCM extends BaseBlockCipher {
    public AES$GCM() {
        super(new GCMBlockCipher(new AESEngine()));
    }
}
