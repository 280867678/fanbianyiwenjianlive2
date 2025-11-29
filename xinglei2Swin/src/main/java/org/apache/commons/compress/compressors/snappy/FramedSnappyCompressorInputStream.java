package org.apache.commons.compress.compressors.snappy;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Arrays;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.compress.utils.IOUtils;
import org.bouncycastle.asn1.cmc.BodyPartID;

public class FramedSnappyCompressorInputStream extends CompressorInputStream {
    private static final int COMPRESSED_CHUNK_TYPE = 0;
    static final long MASK_OFFSET = 2726488792L;
    private static final int MAX_SKIPPABLE_TYPE = 253;
    private static final int MAX_UNSKIPPABLE_TYPE = 127;
    private static final int MIN_UNSKIPPABLE_TYPE = 2;
    private static final int PADDING_CHUNK_TYPE = 254;
    private static final int STREAM_IDENTIFIER_TYPE = 255;
    private static final byte[] SZ_SIGNATURE = new byte[]{(byte) -1, (byte) 6, (byte) 0, (byte) 0, (byte) 115, (byte) 78, (byte) 97, (byte) 80, (byte) 112, (byte) 89};
    private static final int UNCOMPRESSED_CHUNK_TYPE = 1;
    private final PureJavaCrc32C checksum = new PureJavaCrc32C();
    private SnappyCompressorInputStream currentCompressedChunk;
    private boolean endReached;
    private long expectedChecksum = -1;
    private final PushbackInputStream in;
    private boolean inUncompressedChunk;
    private final byte[] oneByte = new byte[1];
    private int uncompressedBytesRemaining;

    static long unmask(long j) {
        j = (j - MASK_OFFSET) & BodyPartID.bodyIdMax;
        return ((j << 15) | (j >> 17)) & BodyPartID.bodyIdMax;
    }

    public FramedSnappyCompressorInputStream(InputStream inputStream) throws IOException {
        this.in = new PushbackInputStream(inputStream, 1);
        readStreamIdentifier();
    }

    public int read() throws IOException {
        return read(this.oneByte, 0, 1) == -1 ? -1 : this.oneByte[0] & 255;
    }

    public void close() throws IOException {
        SnappyCompressorInputStream snappyCompressorInputStream = this.currentCompressedChunk;
        if (snappyCompressorInputStream != null) {
            snappyCompressorInputStream.close();
            this.currentCompressedChunk = null;
        }
        this.in.close();
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        int readOnce = readOnce(bArr, i, i2);
        if (readOnce == -1) {
            readNextBlock();
            if (this.endReached) {
                return -1;
            }
            readOnce = readOnce(bArr, i, i2);
        }
        return readOnce;
    }

    public int available() throws IOException {
        if (this.inUncompressedChunk) {
            return Math.min(this.uncompressedBytesRemaining, this.in.available());
        }
        SnappyCompressorInputStream snappyCompressorInputStream = this.currentCompressedChunk;
        return snappyCompressorInputStream != null ? snappyCompressorInputStream.available() : 0;
    }

    private int readOnce(byte[] bArr, int i, int i2) throws IOException {
        if (this.inUncompressedChunk) {
            i2 = Math.min(this.uncompressedBytesRemaining, i2);
            if (i2 == 0) {
                return -1;
            }
            i2 = this.in.read(bArr, i, i2);
            if (i2 != -1) {
                this.uncompressedBytesRemaining -= i2;
                count(i2);
            }
        } else {
            CompressorInputStream compressorInputStream = this.currentCompressedChunk;
            if (compressorInputStream != null) {
                long bytesRead = compressorInputStream.getBytesRead();
                i2 = this.currentCompressedChunk.read(bArr, i, i2);
                if (i2 == -1) {
                    this.currentCompressedChunk.close();
                    this.currentCompressedChunk = null;
                } else {
                    count(this.currentCompressedChunk.getBytesRead() - bytesRead);
                }
            } else {
                i2 = -1;
            }
        }
        if (i2 > 0) {
            this.checksum.update(bArr, i, i2);
        }
        return i2;
    }

    private void readNextBlock() throws IOException {
        verifyLastChecksumAndReset();
        this.inUncompressedChunk = false;
        int readOneByte = readOneByte();
        if (readOneByte == -1) {
            this.endReached = true;
        } else if (readOneByte == 255) {
            this.in.unread(readOneByte);
            pushedBackBytes(1);
            readStreamIdentifier();
            readNextBlock();
        } else {
            if (readOneByte != PADDING_CHUNK_TYPE) {
                if (readOneByte <= 127 || readOneByte > MAX_SKIPPABLE_TYPE) {
                    StringBuilder stringBuilder;
                    String str = " detected.";
                    if (readOneByte >= 2) {
                        if (readOneByte <= 127) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("unskippable chunk with type ");
                            stringBuilder.append(readOneByte);
                            stringBuilder.append(" (hex ");
                            stringBuilder.append(Integer.toHexString(readOneByte));
                            stringBuilder.append(")");
                            stringBuilder.append(str);
                            throw new IOException(stringBuilder.toString());
                        }
                    }
                    if (readOneByte == 1) {
                        this.inUncompressedChunk = true;
                        this.uncompressedBytesRemaining = readSize() - 4;
                        this.expectedChecksum = unmask(readCrc());
                        return;
                    } else if (readOneByte == 0) {
                        long readSize = (long) (readSize() - 4);
                        this.expectedChecksum = unmask(readCrc());
                        this.currentCompressedChunk = new SnappyCompressorInputStream(new BoundedInputStream(this.in, readSize));
                        count(this.currentCompressedChunk.getBytesRead());
                        return;
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("unknown chunk type ");
                        stringBuilder.append(readOneByte);
                        stringBuilder.append(str);
                        throw new IOException(stringBuilder.toString());
                    }
                }
            }
            skipBlock();
            readNextBlock();
        }
    }

    private long readCrc() throws IOException {
        byte[] bArr = new byte[4];
        int readFully = IOUtils.readFully(this.in, bArr);
        count(readFully);
        if (readFully == 4) {
            long j = 0;
            for (int i = 0; i < 4; i++) {
                j |= (((long) bArr[i]) & 255) << (i * 8);
            }
            return j;
        }
        throw new IOException("premature end of stream");
    }

    private int readSize() throws IOException {
        int i = 0;
        int i2 = 0;
        while (i < 3) {
            int readOneByte = readOneByte();
            if (readOneByte != -1) {
                i2 |= readOneByte << (i * 8);
                i++;
            } else {
                throw new IOException("premature end of stream");
            }
        }
        return i2;
    }

    private void skipBlock() throws IOException {
        long readSize = (long) readSize();
        long skip = IOUtils.skip(this.in, readSize);
        count(skip);
        if (skip != readSize) {
            throw new IOException("premature end of stream");
        }
    }

    private void readStreamIdentifier() throws IOException {
        byte[] bArr = new byte[10];
        int readFully = IOUtils.readFully(this.in, bArr);
        count(readFully);
        if (10 != readFully || !matches(bArr, 10)) {
            throw new IOException("Not a framed Snappy stream");
        }
    }

    private int readOneByte() throws IOException {
        int read = this.in.read();
        if (read == -1) {
            return -1;
        }
        count(1);
        return read & 255;
    }

    private void verifyLastChecksumAndReset() throws IOException {
        long j = this.expectedChecksum;
        if (j >= 0) {
            if (j != this.checksum.getValue()) {
                throw new IOException("Checksum verification failed");
            }
        }
        this.expectedChecksum = -1;
        this.checksum.reset();
    }

    public static boolean matches(byte[] bArr, int i) {
        byte[] bArr2 = SZ_SIGNATURE;
        if (i < bArr2.length) {
            return false;
        }
        if (bArr.length > bArr2.length) {
            i = new byte[bArr2.length];
            System.arraycopy(bArr, 0, i, 0, bArr2.length);
            bArr = i;
        }
        return Arrays.equals(bArr, SZ_SIGNATURE);
    }
}
