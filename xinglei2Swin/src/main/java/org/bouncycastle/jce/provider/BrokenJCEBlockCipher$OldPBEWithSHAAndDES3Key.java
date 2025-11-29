package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;

public class BrokenJCEBlockCipher$OldPBEWithSHAAndDES3Key extends BrokenJCEBlockCipher {
    public BrokenJCEBlockCipher$OldPBEWithSHAAndDES3Key() {
        super(new CBCBlockCipher(new DESedeEngine()), 3, 1, 192, 64);
    }
}
