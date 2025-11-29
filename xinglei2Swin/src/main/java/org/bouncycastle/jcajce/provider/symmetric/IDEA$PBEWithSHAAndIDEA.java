package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.IDEAEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class IDEA$PBEWithSHAAndIDEA extends BaseBlockCipher {
    public IDEA$PBEWithSHAAndIDEA() {
        super(new CBCBlockCipher(new IDEAEngine()));
    }
}
