package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AssetDataSource implements DataSource {

    /* renamed from: a */
    private final AssetManager f20013a;

    /* renamed from: b */
    private final TransferListener<? super AssetDataSource> f20014b;

    /* renamed from: c */
    private Uri f20015c;

    /* renamed from: d */
    private InputStream f20016d;

    /* renamed from: e */
    private long f20017e;

    /* renamed from: f */
    private boolean f20018f;

    /* loaded from: classes.dex */
    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public AssetDataSource(Context context) {
        this(context, null);
    }

    public AssetDataSource(Context context, TransferListener<? super AssetDataSource> wVar) {
        this.f20013a = context.getAssets();
        this.f20014b = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            this.f20015c = dataSpec.f20028c;
            String path = this.f20015c.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            this.f20016d = this.f20013a.open(path, 1);
            if (this.f20016d.skip(dataSpec.f20031f) >= dataSpec.f20031f) {
                if (dataSpec.f20032g != -1) {
                    this.f20017e = dataSpec.f20032g;
                } else {
                    this.f20017e = this.f20016d.available();
                    if (this.f20017e == 2147483647L) {
                        this.f20017e = -1L;
                    }
                }
                this.f20018f = true;
                TransferListener<? super AssetDataSource> wVar = this.f20014b;
                if (wVar != null) {
                    wVar.mo23011a((TransferListener<? super AssetDataSource>) this, dataSpec);
                }
                return this.f20017e;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f20017e;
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
        int read = this.f20016d.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f20017e;
            if (j2 != -1) {
                this.f20017e = j2 - read;
            }
            TransferListener<? super AssetDataSource> wVar = this.f20014b;
            if (wVar != null) {
                wVar.mo23012a((TransferListener<? super AssetDataSource>) this, read);
            }
            return read;
        } else if (this.f20017e == -1) {
            return -1;
        } else {
            throw new AssetDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20015c;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws AssetDataSourceException {
        boolean z;
        this.f20015c = null;
        try {
            try {
                if (this.f20016d != null) {
                    this.f20016d.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e);
            }
        } finally {
            this.f20016d = null;
            if (this.f20018f) {
                this.f20018f = false;
                TransferListener<? super AssetDataSource> wVar = this.f20014b;
                if (wVar != null) {
                    wVar.mo23013a(this);
                }
            }
        }
    }
}
