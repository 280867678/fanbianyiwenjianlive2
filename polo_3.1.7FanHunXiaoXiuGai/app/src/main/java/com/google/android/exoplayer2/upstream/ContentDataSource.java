package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import p067e.p170j.p171a.p172a.p217v0.BaseDataSource;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;

/* loaded from: classes.dex */
public final class ContentDataSource extends BaseDataSource {

    /* renamed from: e */
    public final ContentResolver f3757e;
    @Nullable

    /* renamed from: f */
    public Uri f3758f;
    @Nullable

    /* renamed from: g */
    public AssetFileDescriptor f3759g;
    @Nullable

    /* renamed from: h */
    public FileInputStream f3760h;

    /* renamed from: i */
    public long f3761i;

    /* renamed from: j */
    public boolean f3762j;

    /* loaded from: classes.dex */
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f3757e = context.getContentResolver();
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws ContentDataSourceException {
        try {
            this.f3758f = lVar.f16295a;
            m6470b(lVar);
            this.f3759g = this.f3757e.openAssetFileDescriptor(this.f3758f, "r");
            if (this.f3759g != null) {
                this.f3760h = new FileInputStream(this.f3759g.getFileDescriptor());
                long startOffset = this.f3759g.getStartOffset();
                long skip = this.f3760h.skip(lVar.f16299e + startOffset) - startOffset;
                if (skip == lVar.f16299e) {
                    if (lVar.f16300f != -1) {
                        this.f3761i = lVar.f16300f;
                    } else {
                        long length = this.f3759g.getLength();
                        if (length == -1) {
                            FileChannel channel = this.f3760h.getChannel();
                            long size = channel.size();
                            this.f3761i = size == 0 ? -1L : size - channel.position();
                        } else {
                            this.f3761i = length - skip;
                        }
                    }
                    this.f3762j = true;
                    m6468c(lVar);
                    return this.f3761i;
                }
                throw new EOFException();
            }
            throw new FileNotFoundException("Could not open file descriptor for: " + this.f3758f);
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        return this.f3758f;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws ContentDataSourceException {
        this.f3758f = null;
        try {
            try {
                if (this.f3760h != null) {
                    this.f3760h.close();
                }
                this.f3760h = null;
                try {
                    try {
                        if (this.f3759g != null) {
                            this.f3759g.close();
                        }
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e);
                    }
                } finally {
                    this.f3759g = null;
                    if (this.f3762j) {
                        this.f3762j = false;
                        m6469c();
                    }
                }
            } catch (IOException e2) {
                throw new ContentDataSourceException(e2);
            }
        } catch (Throwable th) {
            this.f3760h = null;
            try {
                try {
                    if (this.f3759g != null) {
                        this.f3759g.close();
                    }
                    this.f3759g = null;
                    if (this.f3762j) {
                        this.f3762j = false;
                        m6469c();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new ContentDataSourceException(e3);
                }
            } finally {
                this.f3759g = null;
                if (this.f3762j) {
                    this.f3762j = false;
                    m6469c();
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws ContentDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f3761i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new ContentDataSourceException(e);
            }
        }
        int read = this.f3760h.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f3761i;
            if (j2 != -1) {
                this.f3761i = j2 - read;
            }
            m6471a(read);
            return read;
        } else if (this.f3761i == -1) {
            return -1;
        } else {
            throw new ContentDataSourceException(new EOFException());
        }
    }
}
