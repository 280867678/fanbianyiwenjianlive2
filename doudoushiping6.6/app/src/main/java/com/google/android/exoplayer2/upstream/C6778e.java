package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.e */
/* loaded from: classes4.dex */
public final class C6778e implements AbstractC6782h {

    /* renamed from: a */
    private final byte[] f22335a;

    /* renamed from: b */
    private Uri f22336b;

    /* renamed from: c */
    private int f22337c;

    /* renamed from: d */
    private int f22338d;

    public C6778e(byte[] bArr) {
        C6808a.m47828a(bArr);
        C6808a.m47824a(bArr.length > 0);
        this.f22335a = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        this.f22336b = jVar.f22351c;
        this.f22337c = (int) jVar.f22354f;
        this.f22338d = (int) (jVar.f22355g == -1 ? this.f22335a.length - jVar.f22354f : jVar.f22355g);
        int i = this.f22338d;
        if (i > 0 && this.f22337c + i <= this.f22335a.length) {
            return i;
        }
        throw new IOException("Unsatisfiable range: [" + this.f22337c + ", " + jVar.f22355g + "], length: " + this.f22335a.length);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f22338d;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(this.f22335a, this.f22337c, bArr, i, min);
        this.f22337c += min;
        this.f22338d -= min;
        return min;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22336b;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
        this.f22336b = null;
    }
}
