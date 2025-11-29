package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import e.j.a.a.v0.f;
import e.j.a.a.v0.l;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends f {

    /* renamed from: e  reason: collision with root package name */
    public final Resources f2676e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public Uri f2677f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public AssetFileDescriptor f2678g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public InputStream f2679h;

    /* renamed from: i  reason: collision with root package name */
    public long f2680i;
    public boolean j;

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
        this.f2676e = context.getResources();
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws RawResourceDataSourceException {
        try {
            this.f2677f = lVar.f10750a;
            if (TextUtils.equals("rawresource", this.f2677f.getScheme())) {
                try {
                    int parseInt = Integer.parseInt(this.f2677f.getLastPathSegment());
                    b(lVar);
                    this.f2678g = this.f2676e.openRawResourceFd(parseInt);
                    this.f2679h = new FileInputStream(this.f2678g.getFileDescriptor());
                    this.f2679h.skip(this.f2678g.getStartOffset());
                    if (this.f2679h.skip(lVar.f10754e) >= lVar.f10754e) {
                        long j = -1;
                        if (lVar.f10755f != -1) {
                            this.f2680i = lVar.f10755f;
                        } else {
                            long length = this.f2678g.getLength();
                            if (length != -1) {
                                j = length - lVar.f10754e;
                            }
                            this.f2680i = j;
                        }
                        this.j = true;
                        c(lVar);
                        return this.f2680i;
                    }
                    throw new EOFException();
                } catch (NumberFormatException unused) {
                    throw new RawResourceDataSourceException("Resource identifier must be an integer.");
                }
            } else {
                throw new RawResourceDataSourceException("URI must use scheme rawresource");
            }
        } catch (IOException e2) {
            throw new RawResourceDataSourceException(e2);
        }
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        return this.f2677f;
    }

    @Override // e.j.a.a.v0.j
    public void close() throws RawResourceDataSourceException {
        this.f2677f = null;
        try {
            try {
                if (this.f2679h != null) {
                    this.f2679h.close();
                }
                this.f2679h = null;
                try {
                    try {
                        if (this.f2678g != null) {
                            this.f2678g.close();
                        }
                    } catch (IOException e2) {
                        throw new RawResourceDataSourceException(e2);
                    }
                } finally {
                    this.f2678g = null;
                    if (this.j) {
                        this.j = false;
                        c();
                    }
                }
            } catch (IOException e3) {
                throw new RawResourceDataSourceException(e3);
            }
        } catch (Throwable th) {
            this.f2679h = null;
            try {
                try {
                    if (this.f2678g != null) {
                        this.f2678g.close();
                    }
                    this.f2678g = null;
                    if (this.j) {
                        this.j = false;
                        c();
                    }
                    throw th;
                } catch (IOException e4) {
                    throw new RawResourceDataSourceException(e4);
                }
            } finally {
                this.f2678g = null;
                if (this.j) {
                    this.j = false;
                    c();
                }
            }
        }
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws RawResourceDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j = this.f2680i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i3 = (int) Math.min(j, i3);
            } catch (IOException e2) {
                throw new RawResourceDataSourceException(e2);
            }
        }
        int read = this.f2679h.read(bArr, i2, i3);
        if (read != -1) {
            long j2 = this.f2680i;
            if (j2 != -1) {
                this.f2680i = j2 - read;
            }
            a(read);
            return read;
        } else if (this.f2680i == -1) {
            return -1;
        } else {
            throw new RawResourceDataSourceException(new EOFException());
        }
    }
}
