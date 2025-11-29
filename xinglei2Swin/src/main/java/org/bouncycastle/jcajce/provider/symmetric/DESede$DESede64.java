package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DESede$DESede64 extends BaseMac {
    public DESede$DESede64() {
        super(new CBCBlockCipherMac(new DESedeEngine(), 64));
    }
}
