package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import cn.jiguang.net.HttpUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AssetDataSource implements e {
    private final AssetManager a;
    private final p<? super AssetDataSource> b;
    private Uri c;
    private InputStream d;
    private long e;
    private boolean f;

    /* loaded from: classes.dex */
    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public AssetDataSource(Context context, p<? super AssetDataSource> pVar) {
        this.a = context.getAssets();
        this.b = pVar;
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public long a(g gVar) throws AssetDataSourceException {
        try {
            this.c = gVar.a;
            String path = this.c.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith(HttpUtils.PATHS_SEPARATOR)) {
                path = path.substring(1);
            }
            this.d = this.a.open(path, 1);
            if (this.d.skip(gVar.d) >= gVar.d) {
                if (gVar.e != -1) {
                    this.e = gVar.e;
                } else {
                    this.e = this.d.available();
                    if (this.e == 2147483647L) {
                        this.e = -1L;
                    }
                }
                this.f = true;
                p<? super AssetDataSource> pVar = this.b;
                if (pVar != null) {
                    pVar.a((p<? super AssetDataSource>) this, gVar);
                }
                return this.e;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public void close() throws AssetDataSourceException {
        boolean z;
        this.c = null;
        try {
            try {
                if (this.d != null) {
                    this.d.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e);
            }
        } finally {
            this.d = null;
            if (this.f) {
                this.f = false;
                p<? super AssetDataSource> pVar = this.b;
                if (pVar != null) {
                    pVar.a(this);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public int read(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.e;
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
        int read = this.d.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.e;
            if (j2 != -1) {
                this.e = j2 - read;
            }
            p<? super AssetDataSource> pVar = this.b;
            if (pVar != null) {
                pVar.a((p<? super AssetDataSource>) this, read);
            }
            return read;
        } else if (this.e == -1) {
            return -1;
        } else {
            throw new AssetDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.e
    public Uri a() {
        return this.c;
    }
}
