package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
class BitStream {
    private static final int[] MASKS = {0, 1, 3, 7, 15, 31, 63, 127, 255};
    private long bitCache;
    private int bitCacheSize;

    /* renamed from: in */
    private final InputStream f4544in;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BitStream(InputStream inputStream) {
        this.f4544in = inputStream;
    }

    private boolean fillCache() throws IOException {
        boolean z = false;
        while (this.bitCacheSize <= 56) {
            long read = this.f4544in.read();
            if (read == -1) {
                break;
            }
            z = true;
            long j = this.bitCache;
            int i = this.bitCacheSize;
            this.bitCache = (read << i) | j;
            this.bitCacheSize = i + 8;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int nextBit() throws IOException {
        if (this.bitCacheSize == 0 && !fillCache()) {
            return -1;
        }
        long j = this.bitCache;
        int i = (int) (1 & j);
        this.bitCache = j >>> 1;
        this.bitCacheSize--;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int nextBits(int i) throws IOException {
        if (this.bitCacheSize < i && !fillCache()) {
            return -1;
        }
        long j = this.bitCache;
        int i2 = (int) (MASKS[i] & j);
        this.bitCache = j >>> i;
        this.bitCacheSize -= i;
        return i2;
    }

    int nextByte() throws IOException {
        return nextBits(8);
    }
}
