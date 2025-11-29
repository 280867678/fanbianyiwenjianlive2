package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.VMPCKSA3Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class VMPCKSA3$Base extends BaseStreamCipher {
    public VMPCKSA3$Base() {
        super(new VMPCKSA3Engine(), 16);
    }
}
