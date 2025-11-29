package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class FileDataSource implements DataSource {

    /* renamed from: a */
    private final TransferListener<? super FileDataSource> f18009a;

    /* renamed from: b */
    private RandomAccessFile f18010b;

    /* renamed from: c */
    private Uri f18011c;

    /* renamed from: d */
    private long f18012d;

    /* renamed from: e */
    private boolean f18013e;

    /* loaded from: classes.dex */
    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public FileDataSource() {
        this(null);
    }

    public FileDataSource(TransferListener<? super FileDataSource> wVar) {
        this.f18009a = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws FileDataSourceException {
        try {
            this.f18011c = dataSpec.f18002c;
            this.f18010b = new RandomAccessFile(dataSpec.f18002c.getPath(), "r");
            this.f18010b.seek(dataSpec.f18005f);
            this.f18012d = dataSpec.f18006g == -1 ? this.f18010b.length() - dataSpec.f18005f : dataSpec.f18006g;
            if (this.f18012d >= 0) {
                this.f18013e = true;
                TransferListener<? super FileDataSource> wVar = this.f18009a;
                if (wVar != null) {
                    wVar.mo20426a((TransferListener<? super FileDataSource>) this, dataSpec);
                }
                return this.f18012d;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws FileDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f18012d;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.f18010b.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.f18012d -= read;
                TransferListener<? super FileDataSource> wVar = this.f18009a;
                if (wVar != null) {
                    wVar.mo20427a((TransferListener<? super FileDataSource>) this, read);
                }
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f18011c;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws FileDataSourceException {
        boolean z;
        this.f18011c = null;
        try {
            try {
                if (this.f18010b != null) {
                    this.f18010b.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e);
            }
        } finally {
            this.f18010b = null;
            if (this.f18013e) {
                this.f18013e = false;
                TransferListener<? super FileDataSource> wVar = this.f18009a;
                if (wVar != null) {
                    wVar.mo20428a(this);
                }
            }
        }
    }
}
