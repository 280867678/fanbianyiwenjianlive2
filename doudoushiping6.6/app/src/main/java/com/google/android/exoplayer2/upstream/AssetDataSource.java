package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes4.dex */
public final class AssetDataSource implements AbstractC6782h {

    /* renamed from: a */
    private final AssetManager f22136a;

    /* renamed from: b */
    private final AbstractC6805x<? super AssetDataSource> f22137b;

    /* renamed from: c */
    private Uri f22138c;

    /* renamed from: d */
    private InputStream f22139d;

    /* renamed from: e */
    private long f22140e;

    /* renamed from: f */
    private boolean f22141f;

    /* loaded from: classes4.dex */
    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public AssetDataSource(Context context) {
        this(context, null);
    }

    public AssetDataSource(Context context, AbstractC6805x<? super AssetDataSource> xVar) {
        this.f22136a = context.getAssets();
        this.f22137b = xVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws AssetDataSourceException {
        try {
            this.f22138c = jVar.f22351c;
            String path = this.f22138c.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            this.f22139d = this.f22136a.open(path, 1);
            if (this.f22139d.skip(jVar.f22354f) >= jVar.f22354f) {
                if (jVar.f22355g != -1) {
                    this.f22140e = jVar.f22355g;
                } else {
                    this.f22140e = this.f22139d.available();
                    if (this.f22140e == 2147483647L) {
                        this.f22140e = -1L;
                    }
                }
                this.f22141f = true;
                AbstractC6805x<? super AssetDataSource> xVar = this.f22137b;
                if (xVar != null) {
                    xVar.mo47844a((AbstractC6805x<? super AssetDataSource>) this, jVar);
                }
                return this.f22140e;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f22140e;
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
        int read = this.f22139d.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f22140e;
            if (j2 != -1) {
                this.f22140e = j2 - read;
            }
            AbstractC6805x<? super AssetDataSource> xVar = this.f22137b;
            if (xVar != null) {
                xVar.mo47845a((AbstractC6805x<? super AssetDataSource>) this, read);
            }
            return read;
        } else if (this.f22140e == -1) {
            return -1;
        } else {
            throw new AssetDataSourceException(new EOFException());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22138c;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws AssetDataSourceException {
        boolean z;
        this.f22138c = null;
        try {
            try {
                if (this.f22139d != null) {
                    this.f22139d.close();
                }
                if (!z) {
                    return;
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e);
            }
        } finally {
            this.f22139d = null;
            if (this.f22141f) {
                this.f22141f = false;
                AbstractC6805x<? super AssetDataSource> xVar = this.f22137b;
                if (xVar != null) {
                    xVar.mo47846a(this);
                }
            }
        }
    }
}
