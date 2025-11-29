package com.google.android.exoplayer2.upstream;

import java.io.InputStream;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;

/* loaded from: classes.dex */
public final class DataSourceInputStream extends InputStream {
    private final AbstractC6127k dataSource;
    private final DataSpec dataSpec;
    private long totalBytesRead;
    private boolean opened = false;
    private boolean closed = false;
    private final byte[] singleByteArray = new byte[1];

    public DataSourceInputStream(AbstractC6127k kVar, DataSpec mVar) {
        this.dataSource = kVar;
        this.dataSpec = mVar;
    }

    private void checkOpened() {
        if (!this.opened) {
            this.dataSource.mo226a(this.dataSpec);
            this.opened = true;
        }
    }

    public long bytesRead() {
        return this.totalBytesRead;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.closed) {
            this.dataSource.close();
            this.closed = true;
        }
    }

    public void open() {
        checkOpened();
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.singleByteArray) == -1) {
            return -1;
        }
        return this.singleByteArray[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        C5817h0.m2426r(!this.closed);
        checkOpened();
        int c = this.dataSource.mo225c(bArr, i, i2);
        if (c == -1) {
            return -1;
        }
        this.totalBytesRead += c;
        return c;
    }
}
