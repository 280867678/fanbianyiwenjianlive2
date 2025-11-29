package org.bouncycastle.jcajce.provider.digest;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;

public class RIPEMD160 {

    public static class Digest extends BCMessageDigest implements Cloneable {
        public Digest() {
            super(new RIPEMD160Digest());
        }

        public Object clone() throws CloneNotSupportedException {
            Digest digest = (Digest) super.clone();
            digest.digest = new RIPEMD160Digest((RIPEMD160Digest) this.digest);
            return digest;
        }
    }

    public static class KeyGenerator extends BaseKeyGenerator {
        public KeyGenerator() {
            super("HMACRIPEMD160", ErrorCode.STARTDOWNLOAD_1, new CipherKeyGenerator());
        }
    }

    private RIPEMD160() {
    }
}
