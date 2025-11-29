package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.v0.f;
import e.j.a.a.v0.l;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class ContentDataSource extends f {

    /* renamed from: e  reason: collision with root package name */
    public final ContentResolver f2647e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public Uri f2648f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public AssetFileDescriptor f2649g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public FileInputStream f2650h;

    /* renamed from: i  reason: collision with root package name */
    public long f2651i;
    public boolean j;

    /* loaded from: classes.dex */
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f2647e = context.getContentResolver();
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws ContentDataSourceException {
        try {
            this.f2648f = lVar.f10750a;
            b(lVar);
            this.f2649g = this.f2647e.openAssetFileDescriptor(this.f2648f, "r");
            if (this.f2649g != null) {
                this.f2650h = new FileInputStream(this.f2649g.getFileDescriptor());
                long startOffset = this.f2649g.getStartOffset();
                long skip = this.f2650h.skip(lVar.f10754e + startOffset) - startOffset;
                if (skip == lVar.f10754e) {
                    if (lVar.f10755f != -1) {
                        this.f2651i = lVar.f10755f;
                    } else {
                        long length = this.f2649g.getLength();
                        if (length == -1) {
                            FileChannel channel = this.f2650h.getChannel();
                            long size = channel.size();
                            this.f2651i = size == 0 ? -1L : size - channel.position();
                        } else {
                            this.f2651i = length - skip;
                        }
                    }
                    this.j = true;
                    c(lVar);
                    return this.f2651i;
                }
                throw new EOFException();
            }
            throw new FileNotFoundException("Could not open file descriptor for: " + this.f2648f);
        } catch (IOException e2) {
            throw new ContentDataSourceException(e2);
        }
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        return this.f2648f;
    }

    @Override // e.j.a.a.v0.j
    public void close() throws ContentDataSourceException {
        this.f2648f = null;
        try {
            try {
                if (this.f2650h != null) {
                    this.f2650h.close();
                }
                this.f2650h = null;
                try {
                    try {
                        if (this.f2649g != null) {
                            this.f2649g.close();
                        }
                    } catch (IOException e2) {
                        throw new ContentDataSourceException(e2);
                    }
                } finally {
                    this.f2649g = null;
                    if (this.j) {
                        this.j = false;
                        c();
                    }
                }
            } catch (IOException e3) {
                throw new ContentDataSourceException(e3);
            }
        } catch (Throwable th) {
            this.f2650h = null;
            try {
                try {
                    if (this.f2649g != null) {
                        this.f2649g.close();
                    }
                    this.f2649g = null;
                    if (this.j) {
                        this.j = false;
                        c();
                    }
                    throw th;
                } catch (IOException e4) {
                    throw new ContentDataSourceException(e4);
                }
            } finally {
                this.f2649g = null;
                if (this.j) {
                    this.j = false;
                    c();
                }
            }
        }
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws ContentDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j = this.f2651i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i3 = (int) Math.min(j, i3);
            } catch (IOException e2) {
                throw new ContentDataSourceException(e2);
            }
        }
        int read = this.f2650h.read(bArr, i2, i3);
        if (read != -1) {
            long j2 = this.f2651i;
            if (j2 != -1) {
                this.f2651i = j2 - read;
            }
            a(read);
            return read;
        } else if (this.f2651i == -1) {
            return -1;
        } else {
            throw new ContentDataSourceException(new EOFException());
        }
    }
}
