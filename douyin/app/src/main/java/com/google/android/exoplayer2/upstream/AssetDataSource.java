package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AssetDataSource implements h {

    /* renamed from: b  reason: collision with root package name */
    private final AssetManager f5494b;

    /* renamed from: c  reason: collision with root package name */
    private final w<? super AssetDataSource> f5495c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f5496d;
    private InputStream e;
    private long f;
    private boolean g;

    /* loaded from: classes.dex */
    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public AssetDataSource(Context context) {
        this(context, null);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            this.f5496d = dataSpec.f5500a;
            String path = this.f5496d.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            this.e = this.f5494b.open(path, 1);
            if (this.e.skip(dataSpec.f5503d) >= dataSpec.f5503d) {
                if (dataSpec.e != -1) {
                    this.f = dataSpec.e;
                } else {
                    this.f = this.e.available();
                    if (this.f == 2147483647L) {
                        this.f = -1L;
                    }
                }
                this.g = true;
                w<? super AssetDataSource> wVar = this.f5495c;
                if (wVar != null) {
                    wVar.a((w<? super AssetDataSource>) this, dataSpec);
                }
                return this.f;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f5496d;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws AssetDataSourceException {
        boolean z;
        this.f5496d = null;
        try {
            try {
                if (this.e != null) {
                    this.e.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e);
            }
        } finally {
            this.e = null;
            if (this.g) {
                this.g = false;
                w<? super AssetDataSource> wVar = this.f5495c;
                if (wVar != null) {
                    wVar.a(this);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws AssetDataSourceException {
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
                throw new AssetDataSourceException(e);
            }
        }
        int read = this.e.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f;
            if (j2 != -1) {
                this.f = j2 - read;
            }
            w<? super AssetDataSource> wVar = this.f5495c;
            if (wVar != null) {
                wVar.a((w<? super AssetDataSource>) this, read);
            }
            return read;
        } else if (this.f == -1) {
            return -1;
        } else {
            throw new AssetDataSourceException(new EOFException());
        }
    }

    public AssetDataSource(Context context, w<? super AssetDataSource> wVar) {
        this.f5494b = context.getAssets();
        this.f5495c = wVar;
    }
}
