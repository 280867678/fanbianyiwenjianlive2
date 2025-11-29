package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.e */
/* loaded from: classes.dex */
public final class ByteArrayDataSource implements DataSource {

    /* renamed from: a */
    private final byte[] f20221a;

    /* renamed from: b */
    private Uri f20222b;

    /* renamed from: c */
    private int f20223c;

    /* renamed from: d */
    private int f20224d;

    public ByteArrayDataSource(byte[] bArr) {
        Assertions.m22991a(bArr);
        Assertions.m22987a(bArr.length > 0);
        this.f20221a = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        this.f20222b = dataSpec.f20028c;
        this.f20223c = (int) dataSpec.f20031f;
        this.f20224d = (int) (dataSpec.f20032g == -1 ? this.f20221a.length - dataSpec.f20031f : dataSpec.f20032g);
        int i = this.f20224d;
        if (i > 0 && this.f20223c + i <= this.f20221a.length) {
            return i;
        }
        throw new IOException("Unsatisfiable range: [" + this.f20223c + ", " + dataSpec.f20032g + "], length: " + this.f20221a.length);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f20224d;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(this.f20221a, this.f20223c, bArr, i, min);
        this.f20223c += min;
        this.f20224d -= min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20222b;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws IOException {
        this.f20222b = null;
    }
}
