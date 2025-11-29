package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.e */
/* loaded from: classes.dex */
public final class ByteArrayDataSource implements DataSource {

    /* renamed from: a */
    private final byte[] f18195a;

    /* renamed from: b */
    private Uri f18196b;

    /* renamed from: c */
    private int f18197c;

    /* renamed from: d */
    private int f18198d;

    public ByteArrayDataSource(byte[] bArr) {
        Assertions.m20406a(bArr);
        Assertions.m20402a(bArr.length > 0);
        this.f18195a = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws IOException {
        this.f18196b = dataSpec.f18002c;
        this.f18197c = (int) dataSpec.f18005f;
        this.f18198d = (int) (dataSpec.f18006g == -1 ? this.f18195a.length - dataSpec.f18005f : dataSpec.f18006g);
        int i = this.f18198d;
        if (i > 0 && this.f18197c + i <= this.f18195a.length) {
            return i;
        }
        throw new IOException("Unsatisfiable range: [" + this.f18197c + ", " + dataSpec.f18006g + "], length: " + this.f18195a.length);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f18198d;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(this.f18195a, this.f18197c, bArr, i, min);
        this.f18197c += min;
        this.f18198d -= min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f18196b;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws IOException {
        this.f18196b = null;
    }
}
