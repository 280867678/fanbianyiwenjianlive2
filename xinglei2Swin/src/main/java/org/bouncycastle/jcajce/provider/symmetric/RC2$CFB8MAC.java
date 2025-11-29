package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.crypto.macs.CFBBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RC2$CFB8MAC extends BaseMac {
    public RC2$CFB8MAC() {
        super(new CFBBlockCipherMac(new RC2Engine()));
    }
}
