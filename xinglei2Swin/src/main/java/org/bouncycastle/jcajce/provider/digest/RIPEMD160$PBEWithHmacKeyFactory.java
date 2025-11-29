package org.bouncycastle.jcajce.provider.digest;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class RIPEMD160$PBEWithHmacKeyFactory extends PBESecretKeyFactory {
    public RIPEMD160$PBEWithHmacKeyFactory() {
        super("PBEwithHmacRIPEMD160", null, false, 2, 2, ErrorCode.STARTDOWNLOAD_1, 0);
    }
}
