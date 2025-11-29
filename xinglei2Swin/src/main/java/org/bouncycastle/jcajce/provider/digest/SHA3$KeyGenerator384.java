package org.bouncycastle.jcajce.provider.digest;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import org.bouncycastle.jcajce.provider.digest.SHA3.KeyGeneratorSHA3;

public class SHA3$KeyGenerator384 extends KeyGeneratorSHA3 {
    public SHA3$KeyGenerator384() {
        super(BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT);
    }
}
