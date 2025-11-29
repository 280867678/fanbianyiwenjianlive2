package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.VMPCMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class VMPC$Mac extends BaseMac {
    public VMPC$Mac() {
        super(new VMPCMac());
    }
}
