package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$PBEWithAESCBC extends BaseBlockCipher {
    public AES$PBEWithAESCBC() {
        super(new CBCBlockCipher(new AESEngine()));
    }
}
