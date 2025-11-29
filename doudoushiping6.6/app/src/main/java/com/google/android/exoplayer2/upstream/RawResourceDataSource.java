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

/* loaded from: classes4.dex */
public final class RawResourceDataSource implements AbstractC6782h {

    /* renamed from: a */
    public static final String f22182a = "rawresource";

    /* renamed from: b */
    private final Resources f22183b;

    /* renamed from: c */
    private final AbstractC6805x<? super RawResourceDataSource> f22184c;

    /* renamed from: d */
    private Uri f22185d;

    /* renamed from: e */
    private AssetFileDescriptor f22186e;

    /* renamed from: f */
    private InputStream f22187f;

    /* renamed from: g */
    private long f22188g;

    /* renamed from: h */
    private boolean f22189h;

    /* loaded from: classes4.dex */
    public static class RawResourceDataSourceException extends IOException {
        public RawResourceDataSourceException(String str) {
            super(str);
        }

        public RawResourceDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    /* renamed from: a */
    public static Uri m48059a(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    public RawResourceDataSource(Context context) {
        this(context, null);
    }

    public RawResourceDataSource(Context context, AbstractC6805x<? super RawResourceDataSource> xVar) {
        this.f22183b = context.getResources();
        this.f22184c = xVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws RawResourceDataSourceException {
        try {
            this.f22185d = jVar.f22351c;
            if (TextUtils.equals(f22182a, this.f22185d.getScheme())) {
                try {
                    this.f22186e = this.f22183b.openRawResourceFd(Integer.parseInt(this.f22185d.getLastPathSegment()));
                    this.f22187f = new FileInputStream(this.f22186e.getFileDescriptor());
                    this.f22187f.skip(this.f22186e.getStartOffset());
                    if (this.f22187f.skip(jVar.f22354f) >= jVar.f22354f) {
                        long j = -1;
                        if (jVar.f22355g != -1) {
                            this.f22188g = jVar.f22355g;
                        } else {
                            long length = this.f22186e.getLength();
                            if (length != -1) {
                                j = length - jVar.f22354f;
                            }
                            this.f22188g = j;
                        }
                        this.f22189h = true;
                        AbstractC6805x<? super RawResourceDataSource> xVar = this.f22184c;
                        if (xVar != null) {
                            xVar.mo47844a((AbstractC6805x<? super RawResourceDataSource>) this, jVar);
                        }
                        return this.f22188g;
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

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws RawResourceDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f22188g;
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
        int read = this.f22187f.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f22188g;
            if (j2 != -1) {
                this.f22188g = j2 - read;
            }
            AbstractC6805x<? super RawResourceDataSource> xVar = this.f22184c;
            if (xVar != null) {
                xVar.mo47845a((AbstractC6805x<? super RawResourceDataSource>) this, read);
            }
            return read;
        } else if (this.f22188g == -1) {
            return -1;
        } else {
            throw new RawResourceDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22185d;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws RawResourceDataSourceException {
        boolean z;
        this.f22185d = null;
        try {
            try {
                if (this.f22187f != null) {
                    this.f22187f.close();
                }
                this.f22187f = null;
            } catch (Throwable th) {
                this.f22187f = null;
                try {
                    try {
                        if (this.f22186e != null) {
                            this.f22186e.close();
                        }
                        this.f22186e = null;
                        if (this.f22189h) {
                            this.f22189h = false;
                            AbstractC6805x<? super RawResourceDataSource> xVar = this.f22184c;
                            if (xVar != null) {
                                xVar.mo47846a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(e);
                    }
                } finally {
                    this.f22186e = null;
                    if (this.f22189h) {
                        this.f22189h = false;
                        AbstractC6805x<? super RawResourceDataSource> xVar2 = this.f22184c;
                        if (xVar2 != null) {
                            xVar2.mo47846a(this);
                        }
                    }
                }
            }
            try {
                try {
                    if (this.f22186e != null) {
                        this.f22186e.close();
                    }
                    if (!z) {
                        return;
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSourceException(e2);
                }
            } finally {
                this.f22186e = null;
                if (this.f22189h) {
                    this.f22189h = false;
                    AbstractC6805x<? super RawResourceDataSource> xVar3 = this.f22184c;
                    if (xVar3 != null) {
                        xVar3.mo47846a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new RawResourceDataSourceException(e3);
        }
    }
}
