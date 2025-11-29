package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.macs.HMac;

public final class TLSKDF$TLS12withSHA256 extends TLSKDF$TLS12 {
    public TLSKDF$TLS12withSHA256() {
        super("TLS12withSHA256KDF", new HMac(new SHA256Digest()));
    }
}
