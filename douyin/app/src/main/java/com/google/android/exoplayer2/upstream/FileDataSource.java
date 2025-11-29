package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class FileDataSource implements h {

    /* renamed from: b  reason: collision with root package name */
    private final w<? super FileDataSource> f5504b;

    /* renamed from: c  reason: collision with root package name */
    private RandomAccessFile f5505c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f5506d;
    private long e;
    private boolean f;

    /* loaded from: classes.dex */
    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public FileDataSource() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws FileDataSourceException {
        try {
            this.f5506d = dataSpec.f5500a;
            this.f5505c = new RandomAccessFile(dataSpec.f5500a.getPath(), "r");
            this.f5505c.seek(dataSpec.f5503d);
            this.e = dataSpec.e == -1 ? this.f5505c.length() - dataSpec.f5503d : dataSpec.e;
            if (this.e >= 0) {
                this.f = true;
                w<? super FileDataSource> wVar = this.f5504b;
                if (wVar != null) {
                    wVar.a((w<? super FileDataSource>) this, dataSpec);
                }
                return this.e;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f5506d;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws FileDataSourceException {
        boolean z;
        this.f5506d = null;
        try {
            try {
                if (this.f5505c != null) {
                    this.f5505c.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e);
            }
        } finally {
            this.f5505c = null;
            if (this.f) {
                this.f = false;
                w<? super FileDataSource> wVar = this.f5504b;
                if (wVar != null) {
                    wVar.a(this);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws FileDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.e;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.f5505c.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.e -= read;
                w<? super FileDataSource> wVar = this.f5504b;
                if (wVar != null) {
                    wVar.a((w<? super FileDataSource>) this, read);
                }
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    public FileDataSource(w<? super FileDataSource> wVar) {
        this.f5504b = wVar;
    }
}
