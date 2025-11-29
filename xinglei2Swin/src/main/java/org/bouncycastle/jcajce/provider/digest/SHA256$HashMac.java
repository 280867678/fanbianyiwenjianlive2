package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA256$HashMac extends BaseMac {
    public SHA256$HashMac() {
        super(new HMac(new SHA256Digest()));
    }
}
