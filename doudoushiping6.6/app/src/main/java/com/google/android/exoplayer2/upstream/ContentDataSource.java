package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes4.dex */
public final class ContentDataSource implements AbstractC6782h {

    /* renamed from: a */
    private final ContentResolver f22142a;

    /* renamed from: b */
    private final AbstractC6805x<? super ContentDataSource> f22143b;

    /* renamed from: c */
    private Uri f22144c;

    /* renamed from: d */
    private AssetFileDescriptor f22145d;

    /* renamed from: e */
    private FileInputStream f22146e;

    /* renamed from: f */
    private long f22147f;

    /* renamed from: g */
    private boolean f22148g;

    /* loaded from: classes4.dex */
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public ContentDataSource(Context context) {
        this(context, null);
    }

    public ContentDataSource(Context context, AbstractC6805x<? super ContentDataSource> xVar) {
        this.f22142a = context.getContentResolver();
        this.f22143b = xVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws ContentDataSourceException {
        try {
            this.f22144c = jVar.f22351c;
            this.f22145d = this.f22142a.openAssetFileDescriptor(this.f22144c, "r");
            if (this.f22145d != null) {
                this.f22146e = new FileInputStream(this.f22145d.getFileDescriptor());
                long startOffset = this.f22145d.getStartOffset();
                long skip = this.f22146e.skip(jVar.f22354f + startOffset) - startOffset;
                if (skip == jVar.f22354f) {
                    if (jVar.f22355g != -1) {
                        this.f22147f = jVar.f22355g;
                    } else {
                        long length = this.f22145d.getLength();
                        if (length == -1) {
                            FileChannel channel = this.f22146e.getChannel();
                            long size = channel.size();
                            this.f22147f = size == 0 ? -1L : size - channel.position();
                        } else {
                            this.f22147f = length - skip;
                        }
                    }
                    this.f22148g = true;
                    AbstractC6805x<? super ContentDataSource> xVar = this.f22143b;
                    if (xVar != null) {
                        xVar.mo47844a((AbstractC6805x<? super ContentDataSource>) this, jVar);
                    }
                    return this.f22147f;
                }
                throw new EOFException();
            }
            throw new FileNotFoundException("Could not open file descriptor for: " + this.f22144c);
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws ContentDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f22147f;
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
        int read = this.f22146e.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f22147f;
            if (j2 != -1) {
                this.f22147f = j2 - read;
            }
            AbstractC6805x<? super ContentDataSource> xVar = this.f22143b;
            if (xVar != null) {
                xVar.mo47845a((AbstractC6805x<? super ContentDataSource>) this, read);
            }
            return read;
        } else if (this.f22147f == -1) {
            return -1;
        } else {
            throw new ContentDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22144c;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws ContentDataSourceException {
        boolean z;
        this.f22144c = null;
        try {
            try {
                if (this.f22146e != null) {
                    this.f22146e.close();
                }
                this.f22146e = null;
            } catch (Throwable th) {
                this.f22146e = null;
                try {
                    try {
                        if (this.f22145d != null) {
                            this.f22145d.close();
                        }
                        this.f22145d = null;
                        if (this.f22148g) {
                            this.f22148g = false;
                            AbstractC6805x<? super ContentDataSource> xVar = this.f22143b;
                            if (xVar != null) {
                                xVar.mo47846a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e);
                    }
                } finally {
                    this.f22145d = null;
                    if (this.f22148g) {
                        this.f22148g = false;
                        AbstractC6805x<? super ContentDataSource> xVar2 = this.f22143b;
                        if (xVar2 != null) {
                            xVar2.mo47846a(this);
                        }
                    }
                }
            }
            try {
                try {
                    if (this.f22145d != null) {
                        this.f22145d.close();
                    }
                    if (!z) {
                        return;
                    }
                } catch (IOException e2) {
                    throw new ContentDataSourceException(e2);
                }
            } finally {
                this.f22145d = null;
                if (this.f22148g) {
                    this.f22148g = false;
                    AbstractC6805x<? super ContentDataSource> xVar3 = this.f22143b;
                    if (xVar3 != null) {
                        xVar3.mo47846a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new ContentDataSourceException(e3);
        }
    }
}
