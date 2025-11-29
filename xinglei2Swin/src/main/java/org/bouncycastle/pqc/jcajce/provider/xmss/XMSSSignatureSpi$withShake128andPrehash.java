package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSSigner;

public class XMSSSignatureSpi$withShake128andPrehash extends XMSSSignatureSpi {
    public XMSSSignatureSpi$withShake128andPrehash() {
        super("SHAKE128withXMSSMT-SHAKE128", new SHAKEDigest(128), new XMSSSigner());
    }
}
