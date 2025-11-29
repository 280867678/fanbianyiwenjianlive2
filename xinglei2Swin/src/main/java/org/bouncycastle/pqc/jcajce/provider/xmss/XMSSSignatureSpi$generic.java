package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSSigner;

public class XMSSSignatureSpi$generic extends XMSSSignatureSpi {
    public XMSSSignatureSpi$generic() {
        super("XMSS", new NullDigest(), new XMSSSigner());
    }
}
