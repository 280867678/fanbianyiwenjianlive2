package org.bouncycastle.jcajce.provider.digest;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import org.bouncycastle.jcajce.provider.digest.SHA3.DigestSHA3;

public class SHA3$Digest384 extends DigestSHA3 {
    public SHA3$Digest384() {
        super(BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT);
    }
}
