package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSigner;

public class XMSSMTSignatureSpi$withShake256andPrehash extends XMSSMTSignatureSpi {
    public XMSSMTSignatureSpi$withShake256andPrehash() {
        super("SHAKE256withXMSSMT-SHAKE256", new SHAKEDigest(256), new XMSSMTSigner());
    }
}
