package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.XSalsa20Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class XSalsa20$Base extends BaseStreamCipher {
    public XSalsa20$Base() {
        super(new XSalsa20Engine(), 24);
    }
}
