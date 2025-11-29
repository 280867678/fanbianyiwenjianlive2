package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.SipHash;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SipHash$Mac24 extends BaseMac {
    public SipHash$Mac24() {
        super(new SipHash());
    }
}
