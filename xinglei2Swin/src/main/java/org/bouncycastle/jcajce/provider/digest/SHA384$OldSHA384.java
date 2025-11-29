package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.crypto.digests.SHA384Digest;
import org.bouncycastle.crypto.macs.OldHMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SHA384$OldSHA384 extends BaseMac {
    public SHA384$OldSHA384() {
        super(new OldHMac(new SHA384Digest()));
    }
}
