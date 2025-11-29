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
    private final ContentResolver f17993a;

    /* renamed from: b */
    private final TransferListener<? super ContentDataSource> f17994b;

    /* renamed from: c */
    private Uri f17995c;

    /* renamed from: d */
    private AssetFileDescriptor f17996d;

    /* renamed from: e */
    private FileInputStream f17997e;

    /* renamed from: f */
    private long f17998f;

    /* renamed from: g */
    private boolean f17999g;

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
        this.f17993a = context.getContentResolver();
        this.f17994b = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws ContentDataSourceException {
        try {
            this.f17995c = dataSpec.f18002c;
            this.f17996d = this.f17993a.openAssetFileDescriptor(this.f17995c, "r");
            if (this.f17996d != null) {
                this.f17997e = new FileInputStream(this.f17996d.getFileDescriptor());
                long startOffset = this.f17996d.getStartOffset();
                long skip = this.f17997e.skip(dataSpec.f18005f + startOffset) - startOffset;
                if (skip == dataSpec.f18005f) {
                    long j = -1;
                    if (dataSpec.f18006g != -1) {
                        this.f17998f = dataSpec.f18006g;
                    } else {
                        long length = this.f17996d.getLength();
                        if (length == -1) {
                            FileChannel channel = this.f17997e.getChannel();
                            long size = channel.size();
                            if (size != 0) {
                                j = size - channel.position();
                            }
                            this.f17998f = j;
                        } else {
                            this.f17998f = length - skip;
                        }
                    }
                    this.f17999g = true;
                    TransferListener<? super ContentDataSource> wVar = this.f17994b;
                    if (wVar != null) {
                        wVar.mo20426a((TransferListener<? super ContentDataSource>) this, dataSpec);
                    }
                    return this.f17998f;
                }
                throw new EOFException();
            }
            throw new FileNotFoundException("Could not open file descriptor for: " + this.f17995c);
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws ContentDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17998f;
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
        int read = this.f17997e.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f17998f;
            if (j2 != -1) {
                this.f17998f = j2 - read;
            }
            TransferListener<? super ContentDataSource> wVar = this.f17994b;
            if (wVar != null) {
                wVar.mo20427a((TransferListener<? super ContentDataSource>) this, read);
            }
            return read;
        } else if (this.f17998f == -1) {
            return -1;
        } else {
            throw new ContentDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f17995c;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws ContentDataSourceException {
        boolean z;
        this.f17995c = null;
        try {
            try {
                if (this.f17997e != null) {
                    this.f17997e.close();
                }
                this.f17997e = null;
            } catch (Throwable th) {
                this.f17997e = null;
                try {
                    try {
                        if (this.f17996d != null) {
                            this.f17996d.close();
                        }
                        this.f17996d = null;
                        if (this.f17999g) {
                            this.f17999g = false;
                            TransferListener<? super ContentDataSource> wVar = this.f17994b;
                            if (wVar != null) {
                                wVar.mo20428a(this);
                            }
                        }
                        throw th;
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e);
                    }
                } finally {
                    this.f17996d = null;
                    if (this.f17999g) {
                        this.f17999g = false;
                        TransferListener<? super ContentDataSource> wVar2 = this.f17994b;
                        if (wVar2 != null) {
                            wVar2.mo20428a(this);
                        }
                    }
                }
            }
            try {
                try {
                    if (this.f17996d != null) {
                        this.f17996d.close();
                    }
                    if (!z) {
                        return;
                    }
                } catch (IOException e2) {
                    throw new ContentDataSourceException(e2);
                }
            } finally {
                this.f17996d = null;
                if (this.f17999g) {
                    this.f17999g = false;
                    TransferListener<? super ContentDataSource> wVar3 = this.f17994b;
                    if (wVar3 != null) {
                        wVar3.mo20428a(this);
                    }
                }
            }
        } catch (IOException e3) {
            throw new ContentDataSourceException(e3);
        }
    }
}
