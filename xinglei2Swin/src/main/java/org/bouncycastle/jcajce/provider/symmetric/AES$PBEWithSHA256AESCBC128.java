package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$PBEWithSHA256AESCBC128 extends BaseBlockCipher {
    public AES$PBEWithSHA256AESCBC128() {
        super(new CBCBlockCipher(new AESEngine()), 2, 4, 128, 16);
    }
}
