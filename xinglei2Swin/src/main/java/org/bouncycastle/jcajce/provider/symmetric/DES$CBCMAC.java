package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DES$CBCMAC extends BaseMac {
    public DES$CBCMAC() {
        super(new CBCBlockCipherMac(new DESEngine()));
    }
}
