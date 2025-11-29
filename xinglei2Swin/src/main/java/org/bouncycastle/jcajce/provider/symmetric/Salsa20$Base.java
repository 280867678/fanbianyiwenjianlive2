package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.Salsa20Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class Salsa20$Base extends BaseStreamCipher {
    public Salsa20$Base() {
        super(new Salsa20Engine(), 8);
    }
}
