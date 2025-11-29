package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA384Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA384$HashMac extends BaseMac {
    public SHA384$HashMac() {
        super(new HMac(new SHA384Digest()));
    }
}
