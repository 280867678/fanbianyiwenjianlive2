package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RC2$CBCMAC extends BaseMac {
    public RC2$CBCMAC() {
        super(new CBCBlockCipherMac(new RC2Engine()));
    }
}
