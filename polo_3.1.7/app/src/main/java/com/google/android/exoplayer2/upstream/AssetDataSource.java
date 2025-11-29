package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.v0.f;
import e.j.a.a.v0.l;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AssetDataSource extends f {

    /* renamed from: e  reason: collision with root package name */
    public final AssetManager f2642e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public Uri f2643f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public InputStream f2644g;

    /* renamed from: h  reason: collision with root package name */
    public long f2645h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2646i;

    /* loaded from: classes.dex */
    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f2642e = context.getAssets();
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws AssetDataSourceException {
        try {
            this.f2643f = lVar.f10750a;
            String path = this.f2643f.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            b(lVar);
            this.f2644g = this.f2642e.open(path, 1);
            if (this.f2644g.skip(lVar.f10754e) >= lVar.f10754e) {
                if (lVar.f10755f != -1) {
                    this.f2645h = lVar.f10755f;
                } else {
                    this.f2645h = this.f2644g.available();
                    if (this.f2645h == 2147483647L) {
                        this.f2645h = -1L;
                    }
                }
                this.f2646i = true;
                c(lVar);
                return this.f2645h;
            }
            throw new EOFException();
        } catch (IOException e2) {
            throw new AssetDataSourceException(e2);
        }
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        return this.f2643f;
    }

    @Override // e.j.a.a.v0.j
    public void close() throws AssetDataSourceException {
        this.f2643f = null;
        try {
            try {
                if (this.f2644g != null) {
                    this.f2644g.close();
                }
            } catch (IOException e2) {
                throw new AssetDataSourceException(e2);
            }
        } finally {
            this.f2644g = null;
            if (this.f2646i) {
                this.f2646i = false;
                c();
            }
        }
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws AssetDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        long j = this.f2645h;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i3 = (int) Math.min(j, i3);
            } catch (IOException e2) {
                throw new AssetDataSourceException(e2);
            }
        }
        int read = this.f2644g.read(bArr, i2, i3);
        if (read != -1) {
            long j2 = this.f2645h;
            if (j2 != -1) {
                this.f2645h = j2 - read;
            }
            a(read);
            return read;
        } else if (this.f2645h == -1) {
            return -1;
        } else {
            throw new AssetDataSourceException(new EOFException());
        }
    }
}
