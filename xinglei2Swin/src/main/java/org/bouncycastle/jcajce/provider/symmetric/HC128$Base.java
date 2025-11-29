package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.HC128Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class HC128$Base extends BaseStreamCipher {
    public HC128$Base() {
        super(new HC128Engine(), 16);
    }
}
