package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.asymmetric.ec.IESCipher.ECIESwithCipher;

public class IESCipher$ECIESwithDESedeCBC extends ECIESwithCipher {
    public IESCipher$ECIESwithDESedeCBC() {
        super(new CBCBlockCipher(new DESedeEngine()), 8);
    }
}
