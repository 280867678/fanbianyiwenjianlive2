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
    public static final String f20068a = "rawresource";

    /* renamed from: b */
    private final Resources f20069b;

    /* renamed from: c */
    private final TransferListener<? super RawResourceDataSource> f20070c;

    /* renamed from: d */
    private Uri f20071d;

    /* renamed from: e */
    private AssetFileDescriptor f20072e;

    /* renamed from: f */
    private InputStream f20073f;

    /* renamed from: g */
    private long f20074g;

    /* renamed from: h */
    private boolean f20075h;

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
    public static Uri m23213a(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    public RawResourceDataSource(Context context) {
        this(context, null);
    }

    public RawResourceDataSource(Context context, TransferListener<? super RawResourceDataSource> wVar) {
        this.f20069b = context.getResources();
        this.f20070c = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws RawResourceDataSourceException {
        try {
            this.f20071d = dataSpec.f20028c;
            if (TextUtils.equals(f20068a, this.f20071d.getScheme())) {
                try {
                    this.f20072e = this.f20069b.openRawResourceFd(Integer.parseInt(this.f20071d.getLastPathSegment()));
                    this.f20073f = new FileInputStream(this.f20072e.getFileDescriptor());
                    this.f20073f.skip(this.f20072e.getStartOffset());
                    if (this.f20073f.skip(dataSpec.f20031f) >= dataSpec.f20031f) {
                        long j = -1;
                        if (dataSpec.f20032g != -1) {
                            this.f20074g = dataSpec.f20032g;
                        } else {
                            long length = this.f20072e.getLength();
                            if (length != -1) {
                                j = length - dataSpec.f20031f;
                            }
                            this.f20074g = j;
                        }
                        this.f20075h = true;
                        TransferListener<? super RawResourceDataSource> wVar = this.f20070c;
                        if (wVar != null) {
                            wVar.mo23011a((TransferListener<? super RawResourceDataSource>) this, dataSpec);
                        }
                        return this.f20074g;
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
    public int mo11331a(byte[] bArr, int i, int i2) throws RawResourceDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f20074g;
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
        int read = this.f20073f.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f20074g;
            if (j2 != -1) {
                this.f20074g = j2 - read;
            }
            TransferListener<? super RawResourceDataSource> wVar = this.f20070c;
            if (wVar != null) {
                wVar.mo23012a((TransferListener<? super RawResourceDataSource>) this, read);
            }
            return read;
        } else if (this.f20074g == -1) {
            return -1;
        } else {
            throw new RawResourceDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20071d;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws RawResourceDataSourceException {
        boolean z;
        this.f20071d = null;
        try {
            try {
                if (this.f20073f != null) {
                    this.f20073f.close();
                }
                this.f20073f = null;
            } catch (Throwable th) {
                this.f20073f = null;
                try {
                    try {
                        if (this.f20072e != null) {
                            this.f20072e.close();
                        }
                        this.f20072e = null;
                        if (this.f20075h) {
                            this.f20075h = false;
                            TransferListener<? super RawResourceDataSource> wVar = this.f20070c;
                            if (wVar != null) {
                                wVar.mo23013a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(e);
                    }
                } finally {
                    this.f20072e = null;
                    if (this.f20075h) {
                        this.f20075h = false;
                        TransferListener<? super RawResourceDataSource> wVar2 = this.f20070c;
                        if (wVar2 != null) {
                            wVar2.mo23013a(this);
                        }
                    }
                }
            }
            try {
                try {
                    if (this.f20072e != null) {
                        this.f20072e.close();
                    }
                    if (!z) {
                        return;
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSourceException(e2);
                }
            } finally {
                this.f20072e = null;
                if (this.f20075h) {
                    this.f20075h = false;
                    TransferListener<? super RawResourceDataSource> wVar3 = this.f20070c;
                    if (wVar3 != null) {
                        wVar3.mo23013a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new RawResourceDataSourceException(e3);
        }
    }
}
