package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSigner;

public class XMSSMTSignatureSpi$withShake128andPrehash extends XMSSMTSignatureSpi {
    public XMSSMTSignatureSpi$withShake128andPrehash() {
        super("SHAKE128withXMSSMT-SHAKE128", new SHAKEDigest(128), new XMSSMTSigner());
    }
}
