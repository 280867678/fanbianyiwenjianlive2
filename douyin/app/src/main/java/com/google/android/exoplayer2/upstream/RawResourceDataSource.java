package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class RawResourceDataSource implements h {
    public static final String i = "rawresource";

    /* renamed from: b  reason: collision with root package name */
    private final Resources f5515b;

    /* renamed from: c  reason: collision with root package name */
    private final w<? super RawResourceDataSource> f5516c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f5517d;
    private AssetFileDescriptor e;
    private InputStream f;
    private long g;
    private boolean h;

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
        this(context, null);
    }

    public static Uri a(int i2) {
        return Uri.parse("rawresource:///" + i2);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f5517d;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws RawResourceDataSourceException {
        boolean z;
        this.f5517d = null;
        try {
            try {
                if (this.f != null) {
                    this.f.close();
                }
                this.f = null;
            } catch (Throwable th) {
                this.f = null;
                try {
                    try {
                        if (this.e != null) {
                            this.e.close();
                        }
                        this.e = null;
                        if (this.h) {
                            this.h = false;
                            w<? super RawResourceDataSource> wVar = this.f5516c;
                            if (wVar != null) {
                                wVar.a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(e);
                    }
                } finally {
                    this.e = null;
                    if (this.h) {
                        this.h = false;
                        w<? super RawResourceDataSource> wVar2 = this.f5516c;
                        if (wVar2 != null) {
                            wVar2.a(this);
                        }
                    }
                }
            }
            try {
                try {
                    if (this.e != null) {
                        this.e.close();
                    }
                    if (!z) {
                        return;
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSourceException(e2);
                }
            } finally {
                this.e = null;
                if (this.h) {
                    this.h = false;
                    w<? super RawResourceDataSource> wVar3 = this.f5516c;
                    if (wVar3 != null) {
                        wVar3.a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new RawResourceDataSourceException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i2, int i3) throws RawResourceDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j = this.g;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i3 = (int) Math.min(j, i3);
            } catch (IOException e) {
                throw new RawResourceDataSourceException(e);
            }
        }
        int read = this.f.read(bArr, i2, i3);
        if (read != -1) {
            long j2 = this.g;
            if (j2 != -1) {
                this.g = j2 - read;
            }
            w<? super RawResourceDataSource> wVar = this.f5516c;
            if (wVar != null) {
                wVar.a((w<? super RawResourceDataSource>) this, read);
            }
            return read;
        } else if (this.g == -1) {
            return -1;
        } else {
            throw new RawResourceDataSourceException(new EOFException());
        }
    }

    public RawResourceDataSource(Context context, w<? super RawResourceDataSource> wVar) {
        this.f5515b = context.getResources();
        this.f5516c = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws RawResourceDataSourceException {
        try {
            this.f5517d = dataSpec.f5500a;
            if (TextUtils.equals(i, this.f5517d.getScheme())) {
                try {
                    this.e = this.f5515b.openRawResourceFd(Integer.parseInt(this.f5517d.getLastPathSegment()));
                    this.f = new FileInputStream(this.e.getFileDescriptor());
                    this.f.skip(this.e.getStartOffset());
                    if (this.f.skip(dataSpec.f5503d) >= dataSpec.f5503d) {
                        long j = -1;
                        if (dataSpec.e != -1) {
                            this.g = dataSpec.e;
                        } else {
                            long length = this.e.getLength();
                            if (length != -1) {
                                j = length - dataSpec.f5503d;
                            }
                            this.g = j;
                        }
                        this.h = true;
                        w<? super RawResourceDataSource> wVar = this.f5516c;
                        if (wVar != null) {
                            wVar.a((w<? super RawResourceDataSource>) this, dataSpec);
                        }
                        return this.g;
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
}
