package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.SipHash;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SipHash$Mac48 extends BaseMac {
    public SipHash$Mac48() {
        super(new SipHash(4, 8));
    }
}
