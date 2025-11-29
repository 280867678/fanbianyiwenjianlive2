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
public final class ContentDataSource implements e {
    private final ContentResolver a;
    private final p<? super ContentDataSource> b;
    private Uri c;
    private AssetFileDescriptor d;
    private FileInputStream e;
    private long f;
    private boolean g;

    /* loaded from: classes.dex */
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public ContentDataSource(Context context, p<? super ContentDataSource> pVar) {
        this.a = context.getContentResolver();
        this.b = pVar;
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public long a(g gVar) throws ContentDataSourceException {
        try {
            this.c = gVar.a;
            this.d = this.a.openAssetFileDescriptor(this.c, "r");
            if (this.d != null) {
                this.e = new FileInputStream(this.d.getFileDescriptor());
                long startOffset = this.d.getStartOffset();
                long skip = this.e.skip(gVar.d + startOffset) - startOffset;
                if (skip == gVar.d) {
                    long j = -1;
                    if (gVar.e != -1) {
                        this.f = gVar.e;
                    } else {
                        long length = this.d.getLength();
                        if (length == -1) {
                            FileChannel channel = this.e.getChannel();
                            long size = channel.size();
                            if (size != 0) {
                                j = size - channel.position();
                            }
                            this.f = j;
                        } else {
                            this.f = length - skip;
                        }
                    }
                    this.g = true;
                    p<? super ContentDataSource> pVar = this.b;
                    if (pVar != null) {
                        pVar.a((p<? super ContentDataSource>) this, gVar);
                    }
                    return this.f;
                }
                throw new EOFException();
            }
            throw new FileNotFoundException("Could not open file descriptor for: " + this.c);
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public void close() throws ContentDataSourceException {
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
                            p<? super ContentDataSource> pVar = this.b;
                            if (pVar != null) {
                                pVar.a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e);
                    }
                } finally {
                    this.d = null;
                    if (this.g) {
                        this.g = false;
                        p<? super ContentDataSource> pVar2 = this.b;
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
                    throw new ContentDataSourceException(e2);
                }
            } finally {
                this.d = null;
                if (this.g) {
                    this.g = false;
                    p<? super ContentDataSource> pVar3 = this.b;
                    if (pVar3 != null) {
                        pVar3.a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new ContentDataSourceException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public int read(byte[] bArr, int i, int i2) throws ContentDataSourceException {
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
                throw new ContentDataSourceException(e);
            }
        }
        int read = this.e.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f;
            if (j2 != -1) {
                this.f = j2 - read;
            }
            p<? super ContentDataSource> pVar = this.b;
            if (pVar != null) {
                pVar.a((p<? super ContentDataSource>) this, read);
            }
            return read;
        } else if (this.f == -1) {
            return -1;
        } else {
            throw new ContentDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public Uri a() {
        return this.c;
    }
}
