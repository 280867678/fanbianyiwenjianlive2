package com.amazonaws.util;

import com.amazonaws.AmazonClientException;
import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class LengthCheckInputStream extends SdkFilterInputStream {
    public static final boolean EXCLUDE_SKIPPED_BYTES = false;
    public static final boolean INCLUDE_SKIPPED_BYTES = true;
    private long dataLength;
    private final long expectedLength;
    private final boolean includeSkipped;
    private long marked;

    public LengthCheckInputStream(InputStream inputStream, long j, boolean z) {
        super(inputStream);
        if (j >= 0) {
            this.expectedLength = j;
            this.includeSkipped = z;
            return;
        }
        throw new IllegalArgumentException();
    }

    public int read() throws IOException {
        int read = super.read();
        if (read >= 0) {
            this.dataLength++;
        }
        checkLength(read == -1);
        return read;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        bArr = super.read(bArr, i, i2);
        this.dataLength += bArr >= null ? (long) bArr : 0;
        checkLength(bArr == -1 ? 1 : 0);
        return bArr;
    }

    public void mark(int i) {
        super.mark(i);
        this.marked = this.dataLength;
    }

    public void reset() throws IOException {
        super.reset();
        if (super.markSupported()) {
            this.dataLength = this.marked;
        }
    }

    private void checkLength(boolean z) {
        String str = ")";
        StringBuilder stringBuilder;
        if (z) {
            if (this.dataLength != this.expectedLength) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Data read (");
                stringBuilder.append(this.dataLength);
                stringBuilder.append(") has a different length than the expected (");
                stringBuilder.append(this.expectedLength);
                stringBuilder.append(str);
                throw new AmazonClientException(stringBuilder.toString());
            }
        } else if (this.dataLength > this.expectedLength) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("More data read (");
            stringBuilder.append(this.dataLength);
            stringBuilder.append(") than expected (");
            stringBuilder.append(this.expectedLength);
            stringBuilder.append(str);
            throw new AmazonClientException(stringBuilder.toString());
        }
    }

    public long skip(long j) throws IOException {
        j = super.skip(j);
        if (this.includeSkipped && j > 0) {
            this.dataLength += j;
            checkLength(false);
        }
        return j;
    }
}
