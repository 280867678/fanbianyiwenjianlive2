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
public final class RawResourceDataSource implements e {
    private final Resources a;
    private final p<? super RawResourceDataSource> b;
    private Uri c;
    private AssetFileDescriptor d;
    private InputStream e;
    private long f;
    private boolean g;

    /* loaded from: classes.dex */
    public static class RawResourceDataSourceException extends IOException {
        public RawResourceDataSourceException(String str) {
            super(str);
        }

        public RawResourceDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public RawResourceDataSource(Context context, p<? super RawResourceDataSource> pVar) {
        this.a = context.getResources();
        this.b = pVar;
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public long a(g gVar) throws RawResourceDataSourceException {
        try {
            this.c = gVar.a;
            if (TextUtils.equals("rawresource", this.c.getScheme())) {
                try {
                    this.d = this.a.openRawResourceFd(Integer.parseInt(this.c.getLastPathSegment()));
                    this.e = new FileInputStream(this.d.getFileDescriptor());
                    this.e.skip(this.d.getStartOffset());
                    if (this.e.skip(gVar.d) >= gVar.d) {
                        long j = -1;
                        if (gVar.e != -1) {
                            this.f = gVar.e;
                        } else {
                            long length = this.d.getLength();
                            if (length != -1) {
                                j = length - gVar.d;
                            }
                            this.f = j;
                        }
                        this.g = true;
                        p<? super RawResourceDataSource> pVar = this.b;
                        if (pVar != null) {
                            pVar.a((p<? super RawResourceDataSource>) this, gVar);
                        }
                        return this.f;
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

    @Override // com.google.android.exoplayer2.upstream.e
    public void close() throws RawResourceDataSourceException {
        boolean z;
        this.c = null;
        try {
            try {
                if (this.e != null) {
                    this.e.close();
                }
                this.e = null;
            } catch (Throwable th) {
                this.e = null;
                try {
                    try {
                        if (this.d != null) {
                            this.d.close();
                        }
                        this.d = null;
                        if (this.g) {
                            this.g = false;
                            p<? super RawResourceDataSource> pVar = this.b;
                            if (pVar != null) {
                                pVar.a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(e);
                    }
                } finally {
                    this.d = null;
                    if (this.g) {
                        this.g = false;
                        p<? super RawResourceDataSource> pVar2 = this.b;
                        if (pVar2 != null) {
                            pVar2.a(this);
                        }
                    }
                }
            }
            try {
                try {
                    if (this.d != null) {
                        this.d.close();
                    }
                    if (!z) {
                        return;
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSourceException(e2);
                }
            } finally {
                this.d = null;
                if (this.g) {
                    this.g = false;
                    p<? super RawResourceDataSource> pVar3 = this.b;
                    if (pVar3 != null) {
                        pVar3.a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new RawResourceDataSourceException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public int read(byte[] bArr, int i, int i2) throws RawResourceDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f;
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
        int read = this.e.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f;
            if (j2 != -1) {
                this.f = j2 - read;
            }
            p<? super RawResourceDataSource> pVar = this.b;
            if (pVar != null) {
                pVar.a((p<? super RawResourceDataSource>) this, read);
            }
            return read;
        } else if (this.f == -1) {
            return -1;
        } else {
            throw new RawResourceDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public Uri a() {
        return this.c;
    }
}
