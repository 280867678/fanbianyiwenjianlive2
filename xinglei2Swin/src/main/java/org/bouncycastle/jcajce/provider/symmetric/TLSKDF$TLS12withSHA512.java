package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.macs.HMac;

public final class TLSKDF$TLS12withSHA512 extends TLSKDF$TLS12 {
    public TLSKDF$TLS12withSHA512() {
        super("TLS12withSHA512KDF", new HMac(new SHA512Digest()));
    }
}
