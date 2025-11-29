package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.macs.OldHMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA512$OldSHA512 extends BaseMac {
    public SHA512$OldSHA512() {
        super(new OldHMac(new SHA512Digest()));
    }
}
