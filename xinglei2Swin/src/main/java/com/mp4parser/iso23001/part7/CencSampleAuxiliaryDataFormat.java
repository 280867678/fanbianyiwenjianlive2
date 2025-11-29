package com.mp4parser.iso23001.part7;

import com.coremedia.iso.Hex;
import java.math.BigInteger;
import java.util.Arrays;

public class CencSampleAuxiliaryDataFormat {
    public byte[] iv = new byte[0];
    public Pair[] pairs = null;

    public interface Pair {
        int clear();

        long encrypted();
    }

    public int getSize() {
        int length = this.iv.length;
        Pair[] pairArr = this.pairs;
        return (pairArr == null || pairArr.length <= 0) ? length : (length + 2) + (pairArr.length * 6);
    }

    public Pair createPair(int i, long j) {
        if (i <= 127) {
            if (j <= 127) {
                return new CencSampleAuxiliaryDataFormat$ByteBytePair(this, i, j);
            }
            if (j <= 32767) {
                return new CencSampleAuxiliaryDataFormat$ByteShortPair(this, i, j);
            }
            if (j <= 2147483647L) {
                return new CencSampleAuxiliaryDataFormat$ByteIntPair(this, i, j);
            }
            return new CencSampleAuxiliaryDataFormat$ByteLongPair(this, i, j);
        } else if (i <= 32767) {
            if (j <= 127) {
                return new CencSampleAuxiliaryDataFormat$ShortBytePair(this, i, j);
            }
            if (j <= 32767) {
                return new CencSampleAuxiliaryDataFormat$ShortShortPair(this, i, j);
            }
            if (j <= 2147483647L) {
                return new CencSampleAuxiliaryDataFormat$ShortIntPair(this, i, j);
            }
            return new CencSampleAuxiliaryDataFormat$ShortLongPair(this, i, j);
        } else if (j <= 127) {
            return new CencSampleAuxiliaryDataFormat$IntBytePair(this, i, j);
        } else {
            if (j <= 32767) {
                return new CencSampleAuxiliaryDataFormat$IntShortPair(this, i, j);
            }
            if (j <= 2147483647L) {
                return new CencSampleAuxiliaryDataFormat$IntIntPair(this, i, j);
            }
            return new CencSampleAuxiliaryDataFormat$IntLongPair(this, i, j);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (CencSampleAuxiliaryDataFormat.class == obj.getClass()) {
                CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = (CencSampleAuxiliaryDataFormat) obj;
                if (!new BigInteger(this.iv).equals(new BigInteger(cencSampleAuxiliaryDataFormat.iv))) {
                    return false;
                }
                Pair[] pairArr = this.pairs;
                obj = cencSampleAuxiliaryDataFormat.pairs;
                if (pairArr == null) {
                    return obj == null;
                } else {
                    if (Arrays.equals(pairArr, obj) == null) {
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        byte[] bArr = this.iv;
        int i = 0;
        int hashCode = (bArr != null ? Arrays.hashCode(bArr) : 0) * 31;
        Pair[] pairArr = this.pairs;
        if (pairArr != null) {
            i = Arrays.hashCode(pairArr);
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Entry{iv=");
        stringBuilder.append(Hex.encodeHex(this.iv));
        stringBuilder.append(", pairs=");
        stringBuilder.append(Arrays.toString(this.pairs));
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
