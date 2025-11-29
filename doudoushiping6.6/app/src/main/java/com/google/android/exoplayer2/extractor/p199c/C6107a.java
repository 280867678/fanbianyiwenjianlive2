package com.google.android.exoplayer2.extractor.p199c;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6197k;
import com.google.android.exoplayer2.extractor.C6233n;
import com.google.android.exoplayer2.extractor.p199c.C6108b;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.extractor.c.a */
/* loaded from: classes4.dex */
final class C6107a implements C6108b.AbstractC6111b {

    /* renamed from: a */
    private static final int f18285a = 8;

    /* renamed from: b */
    private final long f18286b;

    /* renamed from: c */
    private final int f18287c;

    /* renamed from: d */
    private final long f18288d;

    /* renamed from: e */
    private final int f18289e;

    /* renamed from: f */
    private final long f18290f;

    public C6107a(long j, long j2, C6197k kVar) {
        this.f18286b = j2;
        this.f18287c = kVar.f18959d;
        this.f18289e = kVar.f18962g;
        if (j == -1) {
            this.f18288d = -1L;
            this.f18290f = C6011c.f17743b;
            return;
        }
        this.f18288d = j - j2;
        this.f18290f = mo50522a(j);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: a */
    public boolean mo50192a() {
        return this.f18288d != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public AbstractC6199m.C6200a mo50181b(long j) {
        long j2 = this.f18288d;
        if (j2 == -1) {
            return new AbstractC6199m.C6200a(new C6233n(0L, this.f18286b));
        }
        int i = this.f18287c;
        long a = C6812ad.m47794a((((this.f18289e * j) / 8000000) / i) * i, 0L, j2 - i);
        long j3 = this.f18286b + a;
        long a2 = mo50522a(j3);
        C6233n nVar = new C6233n(a2, j3);
        if (a2 < j) {
            long j4 = this.f18288d;
            int i2 = this.f18287c;
            if (a != j4 - i2) {
                long j5 = j3 + i2;
                return new AbstractC6199m.C6200a(nVar, new C6233n(mo50522a(j5), j5));
            }
        }
        return new AbstractC6199m.C6200a(nVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p199c.C6108b.AbstractC6111b
    /* renamed from: a */
    public long mo50522a(long j) {
        return ((Math.max(0L, j - this.f18286b) * 1000000) * 8) / this.f18289e;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public long mo50183b() {
        return this.f18290f;
    }
}
