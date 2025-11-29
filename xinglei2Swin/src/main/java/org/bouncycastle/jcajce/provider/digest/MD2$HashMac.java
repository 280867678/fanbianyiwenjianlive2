package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.MD2Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class MD2$HashMac extends BaseMac {
    public MD2$HashMac() {
        super(new HMac(new MD2Digest()));
    }
}
