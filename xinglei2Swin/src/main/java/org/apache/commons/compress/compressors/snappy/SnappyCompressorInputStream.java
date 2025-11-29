package org.apache.commons.compress.compressors.snappy;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.IOUtils;

public class SnappyCompressorInputStream extends CompressorInputStream {
    public static final int DEFAULT_BLOCK_SIZE = 32768;
    private static final int TAG_MASK = 3;
    private final int blockSize;
    private final byte[] decompressBuf;
    private boolean endReached;
    private final InputStream in;
    private final byte[] oneByte;
    private int readIndex;
    private final int size;
    private int uncompressedBytesRemaining;
    private int writeIndex;

    public SnappyCompressorInputStream(InputStream inputStream) throws IOException {
        this(inputStream, 32768);
    }

    public SnappyCompressorInputStream(InputStream inputStream, int i) throws IOException {
        this.oneByte = new byte[1];
        this.endReached = false;
        this.in = inputStream;
        this.blockSize = i;
        this.decompressBuf = new byte[(i * 3)];
        this.readIndex = 0;
        this.writeIndex = 0;
        i = (int) readSize();
        this.size = i;
        this.uncompressedBytesRemaining = i;
    }

    public int read() throws IOException {
        return read(this.oneByte, 0, 1) == -1 ? -1 : this.oneByte[0] & 255;
    }

    public void close() throws IOException {
        this.in.close();
    }

    public int available() {
        return this.writeIndex - this.readIndex;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.endReached) {
            return -1;
        }
        int available = available();
        if (i2 > available) {
            fill(i2 - available);
        }
        i2 = Math.min(i2, available());
        System.arraycopy(this.decompressBuf, this.readIndex, bArr, i, i2);
        this.readIndex += i2;
        if (this.readIndex > this.blockSize) {
            slideBuffer();
        }
        return i2;
    }

    private void fill(int i) throws IOException {
        if (this.uncompressedBytesRemaining == 0) {
            this.endReached = true;
        }
        i = Math.min(i, this.uncompressedBytesRemaining);
        while (i > 0) {
            int readOneByte = readOneByte();
            int i2 = 0;
            int i3 = readOneByte & 3;
            if (i3 == 0) {
                i2 = readLiteralLength(readOneByte);
                if (expandLiteral(i2)) {
                    return;
                }
            } else if (i3 == 1) {
                i2 = ((readOneByte >> 2) & 7) + 4;
                if (expandCopy(((long) ((readOneByte & 224) << 3)) | ((long) readOneByte()), i2)) {
                    return;
                }
            } else if (i3 == 2) {
                i2 = (readOneByte >> 2) + 1;
                if (expandCopy(((long) readOneByte()) | ((long) (readOneByte() << 8)), i2)) {
                    return;
                }
            } else if (i3 == 3) {
                i2 = (readOneByte >> 2) + 1;
                if (expandCopy(((((long) readOneByte()) | ((long) (readOneByte() << 8))) | ((long) (readOneByte() << 16))) | (((long) readOneByte()) << 24), i2)) {
                    return;
                }
            }
            i -= i2;
            this.uncompressedBytesRemaining -= i2;
        }
    }

    private void slideBuffer() {
        Object obj = this.decompressBuf;
        int i = this.blockSize;
        System.arraycopy(obj, i, obj, 0, i * 2);
        int i2 = this.writeIndex;
        i = this.blockSize;
        this.writeIndex = i2 - i;
        this.readIndex -= i;
    }

    private int readLiteralLength(int i) throws IOException {
        int readOneByte;
        i >>= 2;
        switch (i) {
            case 60:
                i = readOneByte();
                break;
            case 61:
                i = readOneByte();
                readOneByte = readOneByte() << 8;
                break;
            case 62:
                i = readOneByte() | (readOneByte() << 8);
                readOneByte = readOneByte() << 16;
                break;
            case 63:
                i = (int) (((long) ((readOneByte() | (readOneByte() << 8)) | (readOneByte() << 16))) | (((long) readOneByte()) << 24));
                break;
            default:
                break;
        }
        i |= readOneByte;
        return i + 1;
    }

    private boolean expandLiteral(int i) throws IOException {
        int readFully = IOUtils.readFully(this.in, this.decompressBuf, this.writeIndex, i);
        count(readFully);
        if (i == readFully) {
            this.writeIndex += i;
            return this.writeIndex >= this.blockSize * 2;
        } else {
            throw new IOException("Premature end of stream");
        }
    }

    private boolean expandCopy(long j, int i) throws IOException {
        if (j <= ((long) this.blockSize)) {
            int i2 = (int) j;
            int i3;
            int i4;
            if (i2 == 1) {
                byte b = this.decompressBuf[this.writeIndex - 1];
                for (i3 = 0; i3 < i; i3++) {
                    byte[] bArr = this.decompressBuf;
                    i4 = this.writeIndex;
                    this.writeIndex = i4 + 1;
                    bArr[i4] = b;
                }
            } else if (i < i2) {
                r1 = this.decompressBuf;
                r2 = this.writeIndex;
                System.arraycopy(r1, r2 - i2, r1, r2, i);
                this.writeIndex += i;
            } else {
                i3 = i / i2;
                i -= i2 * i3;
                while (true) {
                    r2 = i3 - 1;
                    if (i3 == 0) {
                        break;
                    }
                    r1 = this.decompressBuf;
                    i4 = this.writeIndex;
                    System.arraycopy(r1, i4 - i2, r1, i4, i2);
                    this.writeIndex += i2;
                    i3 = r2;
                }
                if (i > 0) {
                    r1 = this.decompressBuf;
                    r2 = this.writeIndex;
                    System.arraycopy(r1, r2 - i2, r1, r2, i);
                    this.writeIndex += i;
                }
            }
            if (this.writeIndex >= this.blockSize * 2) {
                return 1;
            }
            return 0;
        }
        throw new IOException("Offset is larger than block size");
    }

    private int readOneByte() throws IOException {
        int read = this.in.read();
        if (read != -1) {
            count(1);
            return read & 255;
        }
        throw new IOException("Premature end of stream");
    }

    private long readSize() throws IOException {
        int i = 0;
        long j = 0;
        while (true) {
            int readOneByte = readOneByte();
            int i2 = i + 1;
            j |= (long) ((readOneByte & 127) << (i * 7));
            if ((readOneByte & 128) == 0) {
                return j;
            }
            i = i2;
        }
    }

    public int getSize() {
        return this.size;
    }
}
