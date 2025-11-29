package org.bouncycastle.jcajce.provider.digest;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import org.bouncycastle.crypto.digests.KeccakDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Keccak$HashMac384 extends BaseMac {
    public Keccak$HashMac384() {
        super(new HMac(new KeccakDigest((int) BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT)));
    }
}
