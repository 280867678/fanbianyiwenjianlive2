package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher.ECIESwithCipher;

public class IESCipher$ECIESwithAESCBC extends ECIESwithCipher {
    public IESCipher$ECIESwithAESCBC() {
        super(new CBCBlockCipher(new AESEngine()), 16);
    }
}
