package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$PBEWithSHA256AESCBC256 extends BaseBlockCipher {
    public AES$PBEWithSHA256AESCBC256() {
        super(new CBCBlockCipher(new AESEngine()), 2, 4, 256, 16);
    }
}
