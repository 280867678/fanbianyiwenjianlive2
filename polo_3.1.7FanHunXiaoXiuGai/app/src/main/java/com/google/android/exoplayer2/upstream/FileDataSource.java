package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p067e.p170j.p171a.p172a.p217v0.BaseDataSource;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;

/* loaded from: classes.dex */
public final class FileDataSource extends BaseDataSource {
    @Nullable

    /* renamed from: e */
    public RandomAccessFile f3763e;
    @Nullable

    /* renamed from: f */
    public Uri f3764f;

    /* renamed from: g */
    public long f3765g;

    /* renamed from: h */
    public boolean f3766h;

    /* loaded from: classes.dex */
    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public FileDataSource() {
        super(false);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws FileDataSourceException {
        try {
            this.f3764f = lVar.f16295a;
            m6470b(lVar);
            this.f3763e = new RandomAccessFile(lVar.f16295a.getPath(), "r");
            this.f3763e.seek(lVar.f16299e);
            this.f3765g = lVar.f16300f == -1 ? this.f3763e.length() - lVar.f16299e : lVar.f16300f;
            if (this.f3765g >= 0) {
                this.f3766h = true;
                m6468c(lVar);
                return this.f3765g;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        return this.f3764f;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws FileDataSourceException {
        this.f3764f = null;
        try {
            try {
                if (this.f3763e != null) {
                    this.f3763e.close();
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e);
            }
        } finally {
            this.f3763e = null;
            if (this.f3766h) {
                this.f3766h = false;
                m6469c();
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws FileDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f3765g;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.f3763e.read(bArr, i, (int) Math.min(j, i2));
            if (read > 0) {
                this.f3765g -= read;
                m6471a(read);
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSourceException(e);
        }
    }
}
