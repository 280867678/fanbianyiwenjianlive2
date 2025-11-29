package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC532Engine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RC5$Mac32 extends BaseMac {
    public RC5$Mac32() {
        super(new CBCBlockCipherMac(new RC532Engine()));
    }
}
