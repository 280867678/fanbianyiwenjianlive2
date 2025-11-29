package com.lxj.xpopup.util;

import androidx.core.view.MotionEventCompat;
import com.lxj.xpopup.util.ImageHeaderParser.Reader;
import java.io.IOException;
import java.io.InputStream;

final class ImageHeaderParser$StreamReader implements Reader {
    private final InputStream is;

    ImageHeaderParser$StreamReader(InputStream inputStream) {
        this.is = inputStream;
    }

    public int getUInt16() throws IOException {
        return ((this.is.read() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (this.is.read() & 255);
    }

    public short getUInt8() throws IOException {
        return (short) (this.is.read() & 255);
    }

    public long skip(long j) throws IOException {
        if (j < 0) {
            return 0;
        }
        long j2 = j;
        while (j2 > 0) {
            long skip = this.is.skip(j2);
            if (skip <= 0) {
                if (this.is.read() == -1) {
                    break;
                }
                skip = 1;
            }
            j2 -= skip;
        }
        return j - j2;
    }

    public int read(byte[] bArr, int i) throws IOException {
        int i2 = i;
        while (i2 > 0) {
            int read = this.is.read(bArr, i - i2, i2);
            if (read == -1) {
                break;
            }
            i2 -= read;
        }
        return i - i2;
    }

    public int getByte() throws IOException {
        return this.is.read();
    }
}
