package org.bouncycastle.jcajce.provider.digest;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RIPEMD160$PBEWithHmac extends BaseMac {
    public RIPEMD160$PBEWithHmac() {
        super(new HMac(new RIPEMD160Digest()), 2, 2, ErrorCode.STARTDOWNLOAD_1);
    }
}
