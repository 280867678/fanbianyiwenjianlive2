package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.Zuc128Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class Zuc$Zuc128 extends BaseStreamCipher {
    public Zuc$Zuc128() {
        super(new Zuc128Engine(), 16, 128);
    }
}
