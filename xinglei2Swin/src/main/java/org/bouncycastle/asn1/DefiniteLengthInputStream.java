package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.io.Streams;

class DefiniteLengthInputStream extends LimitedInputStream {
    private static final byte[] EMPTY_BYTES = new byte[0];
    private final int _originalLength;
    private int _remaining;

    DefiniteLengthInputStream(InputStream inputStream, int i, int i2) {
        super(inputStream, i2);
        if (i >= 0) {
            this._originalLength = i;
            this._remaining = i;
            if (i == 0) {
                setParentEofDetect(true);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("negative lengths not allowed");
    }

    int getRemaining() {
        return this._remaining;
    }

    public int read() throws IOException {
        if (this._remaining == 0) {
            return -1;
        }
        int read = this._in.read();
        if (read >= 0) {
            int i = this._remaining - 1;
            this._remaining = i;
            if (i == 0) {
                setParentEofDetect(true);
            }
            return read;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DEF length ");
        stringBuilder.append(this._originalLength);
        stringBuilder.append(" object truncated by ");
        stringBuilder.append(this._remaining);
        throw new EOFException(stringBuilder.toString());
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this._remaining;
        if (i3 == 0) {
            return -1;
        }
        int read = this._in.read(bArr, i, Math.min(i2, i3));
        if (read >= 0) {
            i = this._remaining - read;
            this._remaining = i;
            if (i == 0) {
                setParentEofDetect(true);
            }
            return read;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DEF length ");
        stringBuilder.append(this._originalLength);
        stringBuilder.append(" object truncated by ");
        stringBuilder.append(this._remaining);
        throw new EOFException(stringBuilder.toString());
    }

    void readAllIntoByteArray(byte[] bArr) throws IOException {
        int i = this._remaining;
        if (i != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        } else if (i != 0) {
            i = getLimit();
            int i2 = this._remaining;
            if (i2 < i) {
                i2 -= Streams.readFully(this._in, bArr);
                this._remaining = i2;
                if (i2 == 0) {
                    setParentEofDetect(true);
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("DEF length ");
                stringBuilder.append(this._originalLength);
                stringBuilder.append(" object truncated by ");
                stringBuilder.append(this._remaining);
                throw new EOFException(stringBuilder.toString());
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("corrupted stream - out of bounds length found: ");
            stringBuilder2.append(this._remaining);
            stringBuilder2.append(" >= ");
            stringBuilder2.append(i);
            throw new IOException(stringBuilder2.toString());
        }
    }

    byte[] toByteArray() throws IOException {
        if (this._remaining == 0) {
            return EMPTY_BYTES;
        }
        int limit = getLimit();
        int i = this._remaining;
        if (i < limit) {
            byte[] bArr = new byte[i];
            i -= Streams.readFully(this._in, bArr);
            this._remaining = i;
            if (i == 0) {
                setParentEofDetect(true);
                return bArr;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DEF length ");
            stringBuilder.append(this._originalLength);
            stringBuilder.append(" object truncated by ");
            stringBuilder.append(this._remaining);
            throw new EOFException(stringBuilder.toString());
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("corrupted stream - out of bounds length found: ");
        stringBuilder2.append(this._remaining);
        stringBuilder2.append(" >= ");
        stringBuilder2.append(limit);
        throw new IOException(stringBuilder2.toString());
    }
}
