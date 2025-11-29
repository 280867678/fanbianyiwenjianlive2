package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes4.dex */
public final class FileDataSource implements AbstractC6782h {

    /* renamed from: a */
    private final AbstractC6805x<? super FileDataSource> f22149a;

    /* renamed from: b */
    private RandomAccessFile f22150b;

    /* renamed from: c */
    private Uri f22151c;

    /* renamed from: d */
    private long f22152d;

    /* renamed from: e */
    private boolean f22153e;

    /* loaded from: classes4.dex */
    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public FileDataSource() {
        this(null);
    }

    public FileDataSource(AbstractC6805x<? super FileDataSource> xVar) {
        this.f22149a = xVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws FileDataSourceException {
        try {
            this.f22151c = jVar.f22351c;
            this.f22150b = new RandomAccessFile(jVar.f22351c.getPath(), "r");
            this.f22150b.seek(jVar.f22354f);
            this.f22152d = jVar.f22355g == -1 ? this.f22150b.length() - jVar.f22354f : jVar.f22355g;
            if (this.f22152d >= 0) {
                this.f22153e = true;
                AbstractC6805x<? super FileDataSource> xVar = this.f22149a;
                if (xVar != null) {
                    xVar.mo47844a((AbstractC6805x<? super FileDataSource>) this, jVar);
                }
                return this.f22152d;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws FileDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f22152d;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.f22150b.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.f22152d -= read;
                AbstractC6805x<? super FileDataSource> xVar = this.f22149a;
                if (xVar != null) {
                    xVar.mo47845a((AbstractC6805x<? super FileDataSource>) this, read);
                }
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22151c;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws FileDataSourceException {
        boolean z;
        this.f22151c = null;
        try {
            try {
                if (this.f22150b != null) {
                    this.f22150b.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e);
            }
        } finally {
            this.f22150b = null;
            if (this.f22153e) {
                this.f22153e = false;
                AbstractC6805x<? super FileDataSource> xVar = this.f22149a;
                if (xVar != null) {
                    xVar.mo47846a(this);
                }
            }
        }
    }
}
