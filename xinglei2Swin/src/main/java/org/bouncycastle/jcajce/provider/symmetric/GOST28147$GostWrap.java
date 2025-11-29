package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.GOST28147WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class GOST28147$GostWrap extends BaseWrapCipher {
    public GOST28147$GostWrap() {
        super(new GOST28147WrapEngine());
    }
}
