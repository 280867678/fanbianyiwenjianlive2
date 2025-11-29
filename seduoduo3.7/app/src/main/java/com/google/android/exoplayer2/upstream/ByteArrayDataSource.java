package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ByteArrayDataSource extends BaseDataSource {

    /* renamed from: e */
    public final byte[] f19090e;
    @Nullable

    /* renamed from: f */
    public Uri f19091f;

    /* renamed from: g */
    public int f19092g;

    /* renamed from: h */
    public int f19093h;

    /* renamed from: i */
    public boolean f19094i;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        this.f19091f = dataSpec.f19106a;
        m26017b(dataSpec);
        long j = dataSpec.f19112g;
        byte[] bArr = this.f19090e;
        if (j <= bArr.length) {
            this.f19092g = (int) j;
            this.f19093h = bArr.length - ((int) j);
            long j2 = dataSpec.f19113h;
            if (j2 != -1) {
                this.f19093h = (int) Math.min(this.f19093h, j2);
            }
            this.f19094i = true;
            m26016c(dataSpec);
            long j3 = dataSpec.f19113h;
            return j3 != -1 ? j3 : this.f19093h;
        }
        throw new DataSourceException(0);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        if (this.f19094i) {
            this.f19094i = false;
            m26015e();
        }
        this.f19091f = null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19091f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f19093h;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(this.f19090e, this.f19092g, bArr, i, min);
        this.f19092g += min;
        this.f19093h -= min;
        m26018a(min);
        return min;
    }
}
