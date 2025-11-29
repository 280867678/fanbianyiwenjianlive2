package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p067e.p170j.p171a.p172a.p217v0.BaseDataSource;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;

/* loaded from: classes.dex */
public final class AssetDataSource extends BaseDataSource {

    /* renamed from: e */
    public final AssetManager f3752e;
    @Nullable

    /* renamed from: f */
    public Uri f3753f;
    @Nullable

    /* renamed from: g */
    public InputStream f3754g;

    /* renamed from: h */
    public long f3755h;

    /* renamed from: i */
    public boolean f3756i;

    /* loaded from: classes.dex */
    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f3752e = context.getAssets();
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public long mo6398a(DataSpec lVar) throws AssetDataSourceException {
        try {
            this.f3753f = lVar.f16295a;
            String path = this.f3753f.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            m6470b(lVar);
            this.f3754g = this.f3752e.open(path, 1);
            if (this.f3754g.skip(lVar.f16299e) >= lVar.f16299e) {
                if (lVar.f16300f != -1) {
                    this.f3755h = lVar.f16300f;
                } else {
                    this.f3755h = this.f3754g.available();
                    if (this.f3755h == 2147483647L) {
                        this.f3755h = -1L;
                    }
                }
                this.f3756i = true;
                m6468c(lVar);
                return this.f3755h;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public Uri mo6397b() {
        return this.f3753f;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws AssetDataSourceException {
        this.f3753f = null;
        try {
            try {
                if (this.f3754g != null) {
                    this.f3754g.close();
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e);
            }
        } finally {
            this.f3754g = null;
            if (this.f3756i) {
                this.f3756i = false;
                m6469c();
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public int read(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f3755h;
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
        int read = this.f3754g.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f3755h;
            if (j2 != -1) {
                this.f3755h = j2 - read;
            }
            m6471a(read);
            return read;
        } else if (this.f3755h == -1) {
            return -1;
        } else {
            throw new AssetDataSourceException(new EOFException());
        }
    }
}
