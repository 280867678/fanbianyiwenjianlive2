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
public final class ContentDataSource implements DataSource {

    /* renamed from: a */
    private final ContentResolver f20019a;

    /* renamed from: b */
    private final TransferListener<? super ContentDataSource> f20020b;

    /* renamed from: c */
    private Uri f20021c;

    /* renamed from: d */
    private AssetFileDescriptor f20022d;

    /* renamed from: e */
    private FileInputStream f20023e;

    /* renamed from: f */
    private long f20024f;

    /* renamed from: g */
    private boolean f20025g;

    /* loaded from: classes.dex */
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public ContentDataSource(Context context) {
        this(context, null);
    }

    public ContentDataSource(Context context, TransferListener<? super ContentDataSource> wVar) {
        this.f20019a = context.getContentResolver();
        this.f20020b = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws ContentDataSourceException {
        try {
            this.f20021c = dataSpec.f20028c;
            this.f20022d = this.f20019a.openAssetFileDescriptor(this.f20021c, "r");
            if (this.f20022d != null) {
                this.f20023e = new FileInputStream(this.f20022d.getFileDescriptor());
                long startOffset = this.f20022d.getStartOffset();
                long skip = this.f20023e.skip(dataSpec.f20031f + startOffset) - startOffset;
                if (skip == dataSpec.f20031f) {
                    long j = -1;
                    if (dataSpec.f20032g != -1) {
                        this.f20024f = dataSpec.f20032g;
                    } else {
                        long length = this.f20022d.getLength();
                        if (length == -1) {
                            FileChannel channel = this.f20023e.getChannel();
                            long size = channel.size();
                            if (size != 0) {
                                j = size - channel.position();
                            }
                            this.f20024f = j;
                        } else {
                            this.f20024f = length - skip;
                        }
                    }
                    this.f20025g = true;
                    TransferListener<? super ContentDataSource> wVar = this.f20020b;
                    if (wVar != null) {
                        wVar.mo23011a((TransferListener<? super ContentDataSource>) this, dataSpec);
                    }
                    return this.f20024f;
                }
                throw new EOFException();
            }
            throw new FileNotFoundException("Could not open file descriptor for: " + this.f20021c);
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws ContentDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f20024f;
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
        int read = this.f20023e.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f20024f;
            if (j2 != -1) {
                this.f20024f = j2 - read;
            }
            TransferListener<? super ContentDataSource> wVar = this.f20020b;
            if (wVar != null) {
                wVar.mo23012a((TransferListener<? super ContentDataSource>) this, read);
            }
            return read;
        } else if (this.f20024f == -1) {
            return -1;
        } else {
            throw new ContentDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20021c;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws ContentDataSourceException {
        boolean z;
        this.f20021c = null;
        try {
            try {
                if (this.f20023e != null) {
                    this.f20023e.close();
                }
                this.f20023e = null;
            } catch (Throwable th) {
                this.f20023e = null;
                try {
                    try {
                        if (this.f20022d != null) {
                            this.f20022d.close();
                        }
                        this.f20022d = null;
                        if (this.f20025g) {
                            this.f20025g = false;
                            TransferListener<? super ContentDataSource> wVar = this.f20020b;
                            if (wVar != null) {
                                wVar.mo23013a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e);
                    }
                } finally {
                    this.f20022d = null;
                    if (this.f20025g) {
                        this.f20025g = false;
                        TransferListener<? super ContentDataSource> wVar2 = this.f20020b;
                        if (wVar2 != null) {
                            wVar2.mo23013a(this);
                        }
                    }
                }
            }
            try {
                try {
                    if (this.f20022d != null) {
                        this.f20022d.close();
                    }
                    if (!z) {
                        return;
                    }
                } catch (IOException e2) {
                    throw new ContentDataSourceException(e2);
                }
            } finally {
                this.f20022d = null;
                if (this.f20025g) {
                    this.f20025g = false;
                    TransferListener<? super ContentDataSource> wVar3 = this.f20020b;
                    if (wVar3 != null) {
                        wVar3.mo23013a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new ContentDataSourceException(e3);
        }
    }
}
