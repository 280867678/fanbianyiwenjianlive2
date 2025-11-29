package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.v0.f;
import e.j.a.a.v0.l;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class FileDataSource extends f {
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public RandomAccessFile f2652e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public Uri f2653f;

    /* renamed from: g  reason: collision with root package name */
    public long f2654g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2655h;

    /* loaded from: classes.dex */
    public static class FileDataSourceException extends IOException {
        public FileDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public FileDataSource() {
        super(false);
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws FileDataSourceException {
        try {
            this.f2653f = lVar.f10750a;
            b(lVar);
            this.f2652e = new RandomAccessFile(lVar.f10750a.getPath(), "r");
            this.f2652e.seek(lVar.f10754e);
            this.f2654g = lVar.f10755f == -1 ? this.f2652e.length() - lVar.f10754e : lVar.f10755f;
            if (this.f2654g >= 0) {
                this.f2655h = true;
                c(lVar);
                return this.f2654g;
            }
            throw new EOFException();
        } catch (IOException e2) {
            throw new FileDataSourceException(e2);
        }
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        return this.f2653f;
    }

    @Override // e.j.a.a.v0.j
    public void close() throws FileDataSourceException {
        this.f2653f = null;
        try {
            try {
                if (this.f2652e != null) {
                    this.f2652e.close();
                }
            } catch (IOException e2) {
                throw new FileDataSourceException(e2);
            }
        } finally {
            this.f2652e = null;
            if (this.f2655h) {
                this.f2655h = false;
                c();
            }
        }
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws FileDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j = this.f2654g;
        if (j == 0) {
            return -1;
        }
        try {
            int read = this.f2652e.read(bArr, i2, (int) Math.min(j, i3));
            if (read > 0) {
                this.f2654g -= read;
                a(read);
            }
            return read;
        } catch (IOException e2) {
            throw new FileDataSourceException(e2);
        }
    }
}
