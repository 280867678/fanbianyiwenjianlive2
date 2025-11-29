package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.digests.SHA384Digest;
import org.bouncycastle.crypto.macs.HMac;

public final class TLSKDF$TLS12withSHA384 extends TLSKDF$TLS12 {
    public TLSKDF$TLS12withSHA384() {
        super("TLS12withSHA384KDF", new HMac(new SHA384Digest()));
    }
}
