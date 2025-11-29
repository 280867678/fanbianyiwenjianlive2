package com.google.android.exoplayer2.upstream.x;

import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.g;
import java.io.IOException;

/* compiled from: AesCipherDataSink.java */
/* loaded from: classes.dex */
public final class a implements g {

    /* renamed from: a  reason: collision with root package name */
    private final g f5609a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f5610b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f5611c;

    /* renamed from: d  reason: collision with root package name */
    private c f5612d;

    public a(byte[] bArr, g gVar) {
        this(bArr, gVar, null);
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public void a(DataSpec dataSpec) throws IOException {
        this.f5609a.a(dataSpec);
        this.f5612d = new c(1, this.f5610b, d.a(dataSpec.f), dataSpec.f5502c);
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public void close() throws IOException {
        this.f5612d = null;
        this.f5609a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (this.f5611c == null) {
            this.f5612d.a(bArr, i, i2);
            this.f5609a.write(bArr, i, i2);
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            int min = Math.min(i2 - i3, this.f5611c.length);
            this.f5612d.a(bArr, i + i3, min, this.f5611c, 0);
            this.f5609a.write(this.f5611c, 0, min);
            i3 += min;
        }
    }

    public a(byte[] bArr, g gVar, byte[] bArr2) {
        this.f5609a = gVar;
        this.f5610b = bArr;
        this.f5611c = bArr2;
    }
}
