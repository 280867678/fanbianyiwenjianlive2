package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;

public class BrokenJCEBlockCipher$BrokePBEWithSHAAndDES3Key extends BrokenJCEBlockCipher {
    public BrokenJCEBlockCipher$BrokePBEWithSHAAndDES3Key() {
        super(new CBCBlockCipher(new DESedeEngine()), 2, 1, 192, 64);
    }
}
