package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AssetDataSource extends BaseDataSource {

    /* renamed from: e */
    public final AssetManager f19076e;
    @Nullable

    /* renamed from: f */
    public Uri f19077f;
    @Nullable

    /* renamed from: g */
    public InputStream f19078g;

    /* renamed from: h */
    public long f19079h;

    /* renamed from: i */
    public boolean f19080i;

    /* loaded from: classes.dex */
    public static final class AssetDataSourceException extends IOException {
        public AssetDataSourceException(IOException iOException) {
            super(iOException);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f19076e = context.getAssets();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            this.f19077f = dataSpec.f19106a;
            String path = this.f19077f.getPath();
            Assertions.m25717a(path);
            String str = path;
            if (str.startsWith("/android_asset/")) {
                str = str.substring(15);
            } else if (str.startsWith("/")) {
                str = str.substring(1);
            }
            m26017b(dataSpec);
            this.f19078g = this.f19076e.open(str, 1);
            if (this.f19078g.skip(dataSpec.f19112g) >= dataSpec.f19112g) {
                if (dataSpec.f19113h != -1) {
                    this.f19079h = dataSpec.f19113h;
                } else {
                    this.f19079h = this.f19078g.available();
                    if (this.f19079h == 2147483647L) {
                        this.f19079h = -1L;
                    }
                }
                this.f19080i = true;
                m26016c(dataSpec);
                return this.f19079h;
            }
            throw new DataSourceException(0);
        } catch (IOException e) {
            throw new AssetDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws AssetDataSourceException {
        this.f19077f = null;
        try {
            try {
                if (this.f19078g != null) {
                    this.f19078g.close();
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e);
            }
        } finally {
            this.f19078g = null;
            if (this.f19080i) {
                this.f19080i = false;
                m26015e();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19077f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f19079h;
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
        InputStream inputStream = this.f19078g;
        Util.m25335a(inputStream);
        int read = inputStream.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j2 = this.f19079h;
        if (j2 != -1) {
            this.f19079h = j2 - read;
        }
        m26018a(read);
        return read;
    }
}
