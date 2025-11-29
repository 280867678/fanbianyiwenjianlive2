package org.bouncycastle.jcajce.provider.digest;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class SHA1$PBEWithMacKeyFactory extends PBESecretKeyFactory {
    public SHA1$PBEWithMacKeyFactory() {
        super("PBEwithHmacSHA", null, false, 2, 1, ErrorCode.STARTDOWNLOAD_1, 0);
    }
}
