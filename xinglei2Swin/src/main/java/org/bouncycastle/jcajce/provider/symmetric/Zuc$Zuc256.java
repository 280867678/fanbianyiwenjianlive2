package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.Zuc256Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class Zuc$Zuc256 extends BaseStreamCipher {
    public Zuc$Zuc256() {
        super(new Zuc256Engine(), 25, 256);
    }
}
