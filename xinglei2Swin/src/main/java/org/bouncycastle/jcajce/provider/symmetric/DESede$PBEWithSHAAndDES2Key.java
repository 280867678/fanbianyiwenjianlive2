package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DESede$PBEWithSHAAndDES2Key extends BaseBlockCipher {
    public DESede$PBEWithSHAAndDES2Key() {
        super(new CBCBlockCipher(new DESedeEngine()), 2, 1, 128, 8);
    }
}
