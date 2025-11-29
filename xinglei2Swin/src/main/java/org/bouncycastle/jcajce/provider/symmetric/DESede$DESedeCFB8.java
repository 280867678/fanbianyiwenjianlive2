package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.macs.CFBBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DESede$DESedeCFB8 extends BaseMac {
    public DESede$DESedeCFB8() {
        super(new CFBBlockCipherMac(new DESedeEngine()));
    }
}
