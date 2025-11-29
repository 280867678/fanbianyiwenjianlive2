package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import p067e.p170j.p171a.p172a.p217v0.BaseDataSource;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends BaseDataSource {

    /* renamed from: e */
    public final Resources f3789e;
    @Nullable

    /* renamed from: f */
    public Uri f3790f;
    @Nullable

    /* renamed from: g */
    public AssetFileDescriptor f3791g;
    @Nullable

    /* renamed from: h */
    public InputStream f3792h;

    /* renamed from: i */
    public long f3793i;

    /* renamed from: j */
    public boolean f3794j;

    /* loaded from: classes.dex */
    public static class RawResourceDataSourceException extends IOException {
        public RawResourceDataSourceException(String str) {
            super(str);
        }

        public RawResourceDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f3789e = context.getResources();
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws RawResourceDataSourceException {
        try {
            this.f3790f = lVar.f16295a;
            if (TextUtils.equals("rawresource", this.f3790f.getScheme())) {
                try {
                    int parseInt = Integer.parseInt(this.f3790f.getLastPathSegment());
                    m6470b(lVar);
                    this.f3791g = this.f3789e.openRawResourceFd(parseInt);
                    this.f3792h = new FileInputStream(this.f3791g.getFileDescriptor());
                    this.f3792h.skip(this.f3791g.getStartOffset());
                    if (this.f3792h.skip(lVar.f16299e) >= lVar.f16299e) {
                        long j = -1;
                        if (lVar.f16300f != -1) {
                            this.f3793i = lVar.f16300f;
                        } else {
                            long length = this.f3791g.getLength();
                            if (length != -1) {
                                j = length - lVar.f16299e;
                            }
                            this.f3793i = j;
                        }
                        this.f3794j = true;
                        m6468c(lVar);
                        return this.f3793i;
                    }
                    throw new EOFException();
                } catch (NumberFormatException unused) {
                    throw new RawResourceDataSourceException("Resource identifier must be an integer.");
                }
            } else {
                throw new RawResourceDataSourceException("URI must use scheme rawresource");
            }
        } catch (IOException e) {
            throw new RawResourceDataSourceException(e);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        return this.f3790f;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws RawResourceDataSourceException {
        this.f3790f = null;
        try {
            try {
                if (this.f3792h != null) {
                    this.f3792h.close();
                }
                this.f3792h = null;
                try {
                    try {
                        if (this.f3791g != null) {
                            this.f3791g.close();
                        }
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(e);
                    }
                } finally {
                    this.f3791g = null;
                    if (this.f3794j) {
                        this.f3794j = false;
                        m6469c();
                    }
                }
            } catch (IOException e2) {
                throw new RawResourceDataSourceException(e2);
            }
        } catch (Throwable th) {
            this.f3792h = null;
            try {
                try {
                    if (this.f3791g != null) {
                        this.f3791g.close();
                    }
                    this.f3791g = null;
                    if (this.f3794j) {
                        this.f3794j = false;
                        m6469c();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new RawResourceDataSourceException(e3);
                }
            } finally {
                this.f3791g = null;
                if (this.f3794j) {
                    this.f3794j = false;
                    m6469c();
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws RawResourceDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f3793i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new RawResourceDataSourceException(e);
            }
        }
        int read = this.f3792h.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f3793i;
            if (j2 != -1) {
                this.f3793i = j2 - read;
            }
            m6471a(read);
            return read;
        } else if (this.f3793i == -1) {
            return -1;
        } else {
            throw new RawResourceDataSourceException(new EOFException());
        }
    }
}
