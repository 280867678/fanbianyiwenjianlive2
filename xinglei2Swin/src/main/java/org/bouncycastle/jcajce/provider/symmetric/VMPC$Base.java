package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.VMPCEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class VMPC$Base extends BaseStreamCipher {
    public VMPC$Base() {
        super(new VMPCEngine(), 16);
    }
}
