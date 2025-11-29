package org.bouncycastle.crypto.macs;

import org.apache.commons.cli.HelpFormatter;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Pack;

public class SipHash128 extends SipHash {
    public SipHash128(int i, int i2) {
        super(i, i2);
    }

    public int doFinal(byte[] bArr, int i) throws DataLengthException, IllegalStateException {
        long j = this.m;
        int i2 = this.wordPos;
        this.m = j >>> ((7 - i2) << 3);
        this.m >>>= 8;
        this.m |= (((long) ((this.wordCount << 3) + i2)) & 255) << 56;
        processMessageWord();
        this.v2 ^= 238;
        applySipRounds(this.d);
        j = this.v0;
        long j2 = this.v1;
        j = ((j ^ j2) ^ this.v2) ^ this.v3;
        this.v1 = j2 ^ 221;
        applySipRounds(this.d);
        j2 = ((this.v0 ^ this.v1) ^ this.v2) ^ this.v3;
        reset();
        Pack.longToLittleEndian(j, bArr, i);
        Pack.longToLittleEndian(j2, bArr, i + 8);
        return 16;
    }

    public long doFinal() throws DataLengthException, IllegalStateException {
        throw new UnsupportedOperationException("doFinal() is not supported");
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SipHash128-");
        stringBuilder.append(this.c);
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(this.d);
        return stringBuilder.toString();
    }

    public int getMacSize() {
        return 16;
    }

    public void reset() {
        super.reset();
        this.v1 ^= 238;
    }
}
