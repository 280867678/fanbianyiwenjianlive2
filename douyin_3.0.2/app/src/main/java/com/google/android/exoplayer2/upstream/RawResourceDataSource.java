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
public final class RawResourceDataSource implements DataSource {

    /* renamed from: a */
    public static final String f18042a = "rawresource";

    /* renamed from: b */
    private final Resources f18043b;

    /* renamed from: c */
    private final TransferListener<? super RawResourceDataSource> f18044c;

    /* renamed from: d */
    private Uri f18045d;

    /* renamed from: e */
    private AssetFileDescriptor f18046e;

    /* renamed from: f */
    private InputStream f18047f;

    /* renamed from: g */
    private long f18048g;

    /* renamed from: h */
    private boolean f18049h;

    /* loaded from: classes.dex */
    public static class RawResourceDataSourceException extends IOException {
        public RawResourceDataSourceException(String str) {
            super(str);
        }

        public RawResourceDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    /* renamed from: a */
    public static Uri m20628a(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    public RawResourceDataSource(Context context) {
        this(context, null);
    }

    public RawResourceDataSource(Context context, TransferListener<? super RawResourceDataSource> wVar) {
        this.f18043b = context.getResources();
        this.f18044c = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws RawResourceDataSourceException {
        try {
            this.f18045d = dataSpec.f18002c;
            if (TextUtils.equals(f18042a, this.f18045d.getScheme())) {
                try {
                    this.f18046e = this.f18043b.openRawResourceFd(Integer.parseInt(this.f18045d.getLastPathSegment()));
                    this.f18047f = new FileInputStream(this.f18046e.getFileDescriptor());
                    this.f18047f.skip(this.f18046e.getStartOffset());
                    if (this.f18047f.skip(dataSpec.f18005f) >= dataSpec.f18005f) {
                        long j = -1;
                        if (dataSpec.f18006g != -1) {
                            this.f18048g = dataSpec.f18006g;
                        } else {
                            long length = this.f18046e.getLength();
                            if (length != -1) {
                                j = length - dataSpec.f18005f;
                            }
                            this.f18048g = j;
                        }
                        this.f18049h = true;
                        TransferListener<? super RawResourceDataSource> wVar = this.f18044c;
                        if (wVar != null) {
                            wVar.mo20426a((TransferListener<? super RawResourceDataSource>) this, dataSpec);
                        }
                        return this.f18048g;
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

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws RawResourceDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f18048g;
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
        int read = this.f18047f.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f18048g;
            if (j2 != -1) {
                this.f18048g = j2 - read;
            }
            TransferListener<? super RawResourceDataSource> wVar = this.f18044c;
            if (wVar != null) {
                wVar.mo20427a((TransferListener<? super RawResourceDataSource>) this, read);
            }
            return read;
        } else if (this.f18048g == -1) {
            return -1;
        } else {
            throw new RawResourceDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f18045d;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws RawResourceDataSourceException {
        boolean z;
        this.f18045d = null;
        try {
            try {
                if (this.f18047f != null) {
                    this.f18047f.close();
                }
                this.f18047f = null;
            } catch (Throwable th) {
                this.f18047f = null;
                try {
                    try {
                        if (this.f18046e != null) {
                            this.f18046e.close();
                        }
                        this.f18046e = null;
                        if (this.f18049h) {
                            this.f18049h = false;
                            TransferListener<? super RawResourceDataSource> wVar = this.f18044c;
                            if (wVar != null) {
                                wVar.mo20428a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(e);
                    }
                } finally {
                    this.f18046e = null;
                    if (this.f18049h) {
                        this.f18049h = false;
                        TransferListener<? super RawResourceDataSource> wVar2 = this.f18044c;
                        if (wVar2 != null) {
                            wVar2.mo20428a(this);
                        }
                    }
                }
            }
            try {
                try {
                    if (this.f18046e != null) {
                        this.f18046e.close();
                    }
                    if (!z) {
                        return;
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSourceException(e2);
                }
            } finally {
                this.f18046e = null;
                if (this.f18049h) {
                    this.f18049h = false;
                    TransferListener<? super RawResourceDataSource> wVar3 = this.f18044c;
                    if (wVar3 != null) {
                        wVar3.mo20428a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new RawResourceDataSourceException(e3);
        }
    }
}
