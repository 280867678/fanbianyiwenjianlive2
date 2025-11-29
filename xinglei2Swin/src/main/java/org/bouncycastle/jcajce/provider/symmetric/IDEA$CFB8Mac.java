package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.IDEAEngine;
import org.bouncycastle.crypto.macs.CFBBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class IDEA$CFB8Mac extends BaseMac {
    public IDEA$CFB8Mac() {
        super(new CFBBlockCipherMac(new IDEAEngine()));
    }
}
