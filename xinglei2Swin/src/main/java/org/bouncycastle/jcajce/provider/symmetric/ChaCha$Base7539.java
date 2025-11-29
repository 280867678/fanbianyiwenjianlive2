package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ChaCha7539Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class ChaCha$Base7539 extends BaseStreamCipher {
    public ChaCha$Base7539() {
        super(new ChaCha7539Engine(), 12);
    }
}
