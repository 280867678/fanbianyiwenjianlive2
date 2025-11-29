package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC532Engine;
import org.bouncycastle.crypto.macs.CFBBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RC5$CFB8Mac32 extends BaseMac {
    public RC5$CFB8Mac32() {
        super(new CFBBlockCipherMac(new RC532Engine()));
    }
}
