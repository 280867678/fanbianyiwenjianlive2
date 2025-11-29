package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

public final class ByteArrayDataSource implements DataSource {
    private int bytesRemaining;
    private final byte[] data;
    private int readPosition;
    private Uri uri;

    public ByteArrayDataSource(byte[] bArr) {
        Assertions.checkNotNull(bArr);
        Assertions.checkArgument(bArr.length > 0);
        this.data = bArr;
    }

    public long open(DataSpec dataSpec) throws IOException {
        this.uri = dataSpec.uri;
        long j = dataSpec.position;
        this.readPosition = (int) j;
        long j2 = dataSpec.length;
        if (j2 == -1) {
            j2 = ((long) this.data.length) - j;
        }
        this.bytesRemaining = (int) j2;
        int i = this.bytesRemaining;
        if (i > 0 && this.readPosition + i <= this.data.length) {
            return (long) i;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsatisfiable range: [");
        stringBuilder.append(this.readPosition);
        stringBuilder.append(", ");
        stringBuilder.append(dataSpec.length);
        stringBuilder.append("], length: ");
        stringBuilder.append(this.data.length);
        throw new IOException(stringBuilder.toString());
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return null;
        }
        int i3 = this.bytesRemaining;
        if (i3 == 0) {
            return -1;
        }
        i2 = Math.min(i2, i3);
        System.arraycopy(this.data, this.readPosition, bArr, i, i2);
        this.readPosition += i2;
        this.bytesRemaining -= i2;
        return i2;
    }

    public Uri getUri() {
        return this.uri;
    }

    public void close() throws IOException {
        this.uri = null;
    }
}
