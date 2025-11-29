package com.google.android.exoplayer2.upstream.p218a;

import com.google.android.exoplayer2.upstream.AbstractC6780g;
import com.google.android.exoplayer2.upstream.C6785j;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.a.a */
/* loaded from: classes4.dex */
public final class C6746a implements AbstractC6780g {

    /* renamed from: a */
    private final AbstractC6780g f22205a;

    /* renamed from: b */
    private final byte[] f22206b;

    /* renamed from: c */
    private final byte[] f22207c;

    /* renamed from: d */
    private C6748c f22208d;

    public C6746a(byte[] bArr, AbstractC6780g gVar) {
        this(bArr, gVar, null);
    }

    public C6746a(byte[] bArr, AbstractC6780g gVar, byte[] bArr2) {
        this.f22205a = gVar;
        this.f22206b = bArr;
        this.f22207c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47911a(C6785j jVar) throws IOException {
        this.f22205a.mo47911a(jVar);
        this.f22208d = new C6748c(1, this.f22206b, C6749d.m48054a(jVar.f22356h), jVar.f22353e);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47910a(byte[] bArr, int i, int i2) throws IOException {
        if (this.f22207c == null) {
            this.f22208d.m48057a(bArr, i, i2);
            this.f22205a.mo47910a(bArr, i, i2);
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            int min = Math.min(i2 - i3, this.f22207c.length);
            this.f22208d.m48056a(bArr, i + i3, min, this.f22207c, 0);
            this.f22205a.mo47910a(this.f22207c, 0, min);
            i3 += min;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47912a() throws IOException {
        this.f22208d = null;
        this.f22205a.mo47912a();
    }
}
