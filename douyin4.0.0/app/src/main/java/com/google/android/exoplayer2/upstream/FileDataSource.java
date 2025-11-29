package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class FileDataSource implements DataSource {

    /* renamed from: a */
    private final TransferListener<? super FileDataSource> f20035a;

    /* renamed from: b */
    private RandomAccessFile f20036b;

    /* renamed from: c */
    private Uri f20037c;

    /* renamed from: d */
    private long f20038d;

    /* renamed from: e */
    private boolean f20039e;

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
        this.f20035a = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws FileDataSourceException {
        try {
            this.f20037c = dataSpec.f20028c;
            this.f20036b = new RandomAccessFile(dataSpec.f20028c.getPath(), "r");
            this.f20036b.seek(dataSpec.f20031f);
            this.f20038d = dataSpec.f20032g == -1 ? this.f20036b.length() - dataSpec.f20031f : dataSpec.f20032g;
            if (this.f20038d >= 0) {
                this.f20039e = true;
                TransferListener<? super FileDataSource> wVar = this.f20035a;
                if (wVar != null) {
                    wVar.mo23011a((TransferListener<? super FileDataSource>) this, dataSpec);
                }
                return this.f20038d;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws FileDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f20038d;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.f20036b.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.f20038d -= read;
                TransferListener<? super FileDataSource> wVar = this.f20035a;
                if (wVar != null) {
                    wVar.mo23012a((TransferListener<? super FileDataSource>) this, read);
                }
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20037c;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws FileDataSourceException {
        boolean z;
        this.f20037c = null;
        try {
            try {
                if (this.f20036b != null) {
                    this.f20036b.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e);
            }
        } finally {
            this.f20036b = null;
            if (this.f20039e) {
                this.f20039e = false;
                TransferListener<? super FileDataSource> wVar = this.f20035a;
                if (wVar != null) {
                    wVar.mo23013a(this);
                }
            }
        }
    }
}
