package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.a;
import java.io.IOException;

/* compiled from: ByteArrayDataSource.java */
/* loaded from: classes.dex */
public final class e implements h {

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f5563b;

    /* renamed from: c  reason: collision with root package name */
    private Uri f5564c;

    /* renamed from: d  reason: collision with root package name */
    private int f5565d;
    private int e;

    public e(byte[] bArr) {
        a.a(bArr);
        a.a(bArr.length > 0);
        this.f5563b = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws IOException {
        this.f5564c = dataSpec.f5500a;
        long j = dataSpec.f5503d;
        this.f5565d = (int) j;
        long j2 = dataSpec.e;
        if (j2 == -1) {
            j2 = this.f5563b.length - j;
        }
        this.e = (int) j2;
        int i = this.e;
        if (i > 0 && this.f5565d + i <= this.f5563b.length) {
            return i;
        }
        throw new IOException("Unsatisfiable range: [" + this.f5565d + ", " + dataSpec.e + "], length: " + this.f5563b.length);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f5564c;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws IOException {
        this.f5564c = null;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.e;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(this.f5563b, this.f5565d, bArr, i, min);
        this.f5565d += min;
        this.e -= min;
        return min;
    }
}
