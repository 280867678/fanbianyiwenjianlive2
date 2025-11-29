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
    private final AssetManager f17987a;

    /* renamed from: b */
    private final TransferListener<? super AssetDataSource> f17988b;

    /* renamed from: c */
    private Uri f17989c;

    /* renamed from: d */
    private InputStream f17990d;

    /* renamed from: e */
    private long f17991e;

    /* renamed from: f */
    private boolean f17992f;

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
        this.f17987a = context.getAssets();
        this.f17988b = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            this.f17989c = dataSpec.f18002c;
            String path = this.f17989c.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            this.f17990d = this.f17987a.open(path, 1);
            if (this.f17990d.skip(dataSpec.f18005f) >= dataSpec.f18005f) {
                if (dataSpec.f18006g != -1) {
                    this.f17991e = dataSpec.f18006g;
                } else {
                    this.f17991e = this.f17990d.available();
                    if (this.f17991e == 2147483647L) {
                        this.f17991e = -1L;
                    }
                }
                this.f17992f = true;
                TransferListener<? super AssetDataSource> wVar = this.f17988b;
                if (wVar != null) {
                    wVar.mo20426a((TransferListener<? super AssetDataSource>) this, dataSpec);
                }
                return this.f17991e;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17991e;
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
        int read = this.f17990d.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f17991e;
            if (j2 != -1) {
                this.f17991e = j2 - read;
            }
            TransferListener<? super AssetDataSource> wVar = this.f17988b;
            if (wVar != null) {
                wVar.mo20427a((TransferListener<? super AssetDataSource>) this, read);
            }
            return read;
        } else if (this.f17991e == -1) {
            return -1;
        } else {
            throw new AssetDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f17989c;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws AssetDataSourceException {
        boolean z;
        this.f17989c = null;
        try {
            try {
                if (this.f17990d != null) {
                    this.f17990d.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e);
            }
        } finally {
            this.f17990d = null;
            if (this.f17992f) {
                this.f17992f = false;
                TransferListener<? super AssetDataSource> wVar = this.f17988b;
                if (wVar != null) {
                    wVar.mo20428a(this);
                }
            }
        }
    }
}
