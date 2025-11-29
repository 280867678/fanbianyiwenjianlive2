package org.bouncycastle.crypto.digests;

import kotlin.jvm.internal.ByteCompanionObject;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

public abstract class GeneralDigest implements ExtendedDigest, Memoable {
    private static final int BYTE_LENGTH = 64;
    private long byteCount;
    private final byte[] xBuf;
    private int xBufOff;

    protected GeneralDigest() {
        this.xBuf = new byte[4];
        this.xBufOff = 0;
    }

    protected GeneralDigest(GeneralDigest generalDigest) {
        this.xBuf = new byte[4];
        copyIn(generalDigest);
    }

    protected GeneralDigest(byte[] bArr) {
        this.xBuf = new byte[4];
        Object obj = this.xBuf;
        System.arraycopy(bArr, 0, obj, 0, obj.length);
        this.xBufOff = Pack.bigEndianToInt(bArr, 4);
        this.byteCount = Pack.bigEndianToLong(bArr, 8);
    }

    protected void copyIn(GeneralDigest generalDigest) {
        Object obj = generalDigest.xBuf;
        System.arraycopy(obj, 0, this.xBuf, 0, obj.length);
        this.xBufOff = generalDigest.xBufOff;
        this.byteCount = generalDigest.byteCount;
    }

    public void finish() {
        long j = this.byteCount << 3;
        byte b = ByteCompanionObject.MIN_VALUE;
        while (true) {
            update(b);
            if (this.xBufOff != 0) {
                b = (byte) 0;
            } else {
                processLength(j);
                processBlock();
                return;
            }
        }
    }

    public int getByteLength() {
        return 64;
    }

    protected void populateState(byte[] bArr) {
        System.arraycopy(this.xBuf, 0, bArr, 0, this.xBufOff);
        Pack.intToBigEndian(this.xBufOff, bArr, 4);
        Pack.longToBigEndian(this.byteCount, bArr, 8);
    }

    protected abstract void processBlock();

    protected abstract void processLength(long j);

    protected abstract void processWord(byte[] bArr, int i);

    public void reset() {
        this.byteCount = 0;
        this.xBufOff = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i < bArr.length) {
                bArr[i] = (byte) 0;
                i++;
            } else {
                return;
            }
        }
    }

    public void update(byte b) {
        byte[] bArr = this.xBuf;
        int i = this.xBufOff;
        this.xBufOff = i + 1;
        bArr[i] = b;
        if (this.xBufOff == bArr.length) {
            processWord(bArr, 0);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    public void update(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = 0;
        i2 = Math.max(0, i2);
        if (this.xBufOff != 0) {
            i3 = 0;
            while (i3 < i2) {
                byte[] bArr2 = this.xBuf;
                int i5 = this.xBufOff;
                this.xBufOff = i5 + 1;
                int i6 = i3 + 1;
                bArr2[i5] = bArr[i3 + i];
                if (this.xBufOff == 4) {
                    processWord(bArr2, 0);
                    this.xBufOff = 0;
                    i4 = i6;
                    break;
                }
                i3 = i6;
            }
            i4 = i3;
        }
        i3 = ((i2 - i4) & -4) + i4;
        while (i4 < i3) {
            processWord(bArr, i + i4);
            i4 += 4;
        }
        while (i4 < i2) {
            byte[] bArr3 = this.xBuf;
            int i7 = this.xBufOff;
            this.xBufOff = i7 + 1;
            i5 = i4 + 1;
            bArr3[i7] = bArr[i4 + i];
            i4 = i5;
        }
        this.byteCount += (long) i2;
    }
}
