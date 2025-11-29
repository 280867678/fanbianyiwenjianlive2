package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DESede$DESede64with7816d4 extends BaseMac {
    public DESede$DESede64with7816d4() {
        super(new CBCBlockCipherMac(new DESedeEngine(), 64, new ISO7816d4Padding()));
    }
}
