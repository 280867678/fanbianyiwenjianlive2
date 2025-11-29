package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DESede$CBCMAC extends BaseMac {
    public DESede$CBCMAC() {
        super(new CBCBlockCipherMac(new DESedeEngine()));
    }
}
