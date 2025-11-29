package org.apache.commons.compress.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.Checksum;

public class ChecksumVerifyingInputStream extends InputStream {
    private long bytesRemaining;
    private final Checksum checksum;
    private final long expectedChecksum;
    private final InputStream in;

    public ChecksumVerifyingInputStream(Checksum checksum, InputStream inputStream, long j, long j2) {
        this.checksum = checksum;
        this.in = inputStream;
        this.expectedChecksum = j2;
        this.bytesRemaining = j;
    }

    public int read() throws IOException {
        if (this.bytesRemaining <= 0) {
            return -1;
        }
        int read = this.in.read();
        if (read >= 0) {
            this.checksum.update(read);
            this.bytesRemaining--;
        }
        if (this.bytesRemaining == 0) {
            if (this.expectedChecksum != this.checksum.getValue()) {
                throw new IOException("Checksum verification failed");
            }
        }
        return read;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        i2 = this.in.read(bArr, i, i2);
        if (i2 >= 0) {
            this.checksum.update(bArr, i, i2);
            this.bytesRemaining -= (long) i2;
        }
        if (this.bytesRemaining <= 0) {
            if (this.expectedChecksum != this.checksum.getValue()) {
                throw new IOException("Checksum verification failed");
            }
        }
        return i2;
    }

    public long skip(long j) throws IOException {
        return read() >= null ? 1 : 0;
    }

    public void close() throws IOException {
        this.in.close();
    }
}
