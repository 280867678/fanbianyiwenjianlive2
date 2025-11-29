package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class FileDataSource implements e {
    private final p<? super FileDataSource> a;
    private RandomAccessFile b;
    private Uri c;
    private long d;
    private boolean e;

    /* loaded from: classes.dex */
    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public FileDataSource(p<? super FileDataSource> pVar) {
        this.a = pVar;
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public long a(g gVar) throws FileDataSourceException {
        try {
            this.c = gVar.a;
            this.b = new RandomAccessFile(gVar.a.getPath(), "r");
            this.b.seek(gVar.d);
            this.d = gVar.e == -1 ? this.b.length() - gVar.d : gVar.e;
            if (this.d >= 0) {
                this.e = true;
                p<? super FileDataSource> pVar = this.a;
                if (pVar != null) {
                    pVar.a((p<? super FileDataSource>) this, gVar);
                }
                return this.d;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public void close() throws FileDataSourceException {
        boolean z;
        this.c = null;
        try {
            try {
                if (this.b != null) {
                    this.b.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e);
            }
        } finally {
            this.b = null;
            if (this.e) {
                this.e = false;
                p<? super FileDataSource> pVar = this.a;
                if (pVar != null) {
                    pVar.a(this);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public int read(byte[] bArr, int i, int i2) throws FileDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.d;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.b.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.d -= read;
                p<? super FileDataSource> pVar = this.a;
                if (pVar != null) {
                    pVar.a((p<? super FileDataSource>) this, read);
                }
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public Uri a() {
        return this.c;
    }
}
