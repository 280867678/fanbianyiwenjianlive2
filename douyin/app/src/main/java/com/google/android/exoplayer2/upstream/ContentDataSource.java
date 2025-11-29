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

/* loaded from: classes.dex */
public final class ContentDataSource implements h {

    /* renamed from: b  reason: collision with root package name */
    private final ContentResolver f5497b;

    /* renamed from: c  reason: collision with root package name */
    private final w<? super ContentDataSource> f5498c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f5499d;
    private AssetFileDescriptor e;
    private FileInputStream f;
    private long g;
    private boolean h;

    /* loaded from: classes.dex */
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public ContentDataSource(Context context) {
        this(context, null);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws ContentDataSourceException {
        try {
            this.f5499d = dataSpec.f5500a;
            this.e = this.f5497b.openAssetFileDescriptor(this.f5499d, "r");
            if (this.e != null) {
                this.f = new FileInputStream(this.e.getFileDescriptor());
                long startOffset = this.e.getStartOffset();
                long skip = this.f.skip(dataSpec.f5503d + startOffset) - startOffset;
                if (skip == dataSpec.f5503d) {
                    long j = -1;
                    if (dataSpec.e != -1) {
                        this.g = dataSpec.e;
                    } else {
                        long length = this.e.getLength();
                        if (length == -1) {
                            FileChannel channel = this.f.getChannel();
                            long size = channel.size();
                            if (size != 0) {
                                j = size - channel.position();
                            }
                            this.g = j;
                        } else {
                            this.g = length - skip;
                        }
                    }
                    this.h = true;
                    w<? super ContentDataSource> wVar = this.f5498c;
                    if (wVar != null) {
                        wVar.a((w<? super ContentDataSource>) this, dataSpec);
                    }
                    return this.g;
                }
                throw new EOFException();
            }
            throw new FileNotFoundException("Could not open file descriptor for: " + this.f5499d);
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f5499d;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws ContentDataSourceException {
        boolean z;
        this.f5499d = null;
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
                            w<? super ContentDataSource> wVar = this.f5498c;
                            if (wVar != null) {
                                wVar.a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e);
                    }
                } finally {
                    this.e = null;
                    if (this.h) {
                        this.h = false;
                        w<? super ContentDataSource> wVar2 = this.f5498c;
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
                    throw new ContentDataSourceException(e2);
                }
            } finally {
                this.e = null;
                if (this.h) {
                    this.h = false;
                    w<? super ContentDataSource> wVar3 = this.f5498c;
                    if (wVar3 != null) {
                        wVar3.a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new ContentDataSourceException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws ContentDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.g;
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
        int read = this.f.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.g;
            if (j2 != -1) {
                this.g = j2 - read;
            }
            w<? super ContentDataSource> wVar = this.f5498c;
            if (wVar != null) {
                wVar.a((w<? super ContentDataSource>) this, read);
            }
            return read;
        } else if (this.g == -1) {
            return -1;
        } else {
            throw new ContentDataSourceException(new EOFException());
        }
    }

    public ContentDataSource(Context context, w<? super ContentDataSource> wVar) {
        this.f5497b = context.getContentResolver();
        this.f5498c = wVar;
    }
}
