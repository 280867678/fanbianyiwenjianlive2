package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.h */
/* loaded from: classes.dex */
final class TrackFragment {

    /* renamed from: a */
    public DefaultSampleValues f14723a;

    /* renamed from: b */
    public long f14724b;

    /* renamed from: c */
    public long f14725c;

    /* renamed from: d */
    public long f14726d;

    /* renamed from: e */
    public int f14727e;

    /* renamed from: f */
    public int f14728f;

    /* renamed from: g */
    public long[] f14729g;

    /* renamed from: h */
    public int[] f14730h;

    /* renamed from: i */
    public int[] f14731i;

    /* renamed from: j */
    public int[] f14732j;

    /* renamed from: k */
    public long[] f14733k;

    /* renamed from: l */
    public boolean[] f14734l;

    /* renamed from: m */
    public boolean f14735m;

    /* renamed from: n */
    public boolean[] f14736n;

    /* renamed from: o */
    public TrackEncryptionBox f14737o;

    /* renamed from: p */
    public int f14738p;

    /* renamed from: q */
    public ParsableByteArray f14739q;

    /* renamed from: r */
    public boolean f14740r;

    /* renamed from: s */
    public long f14741s;

    /* renamed from: a */
    public void m22904a() {
        this.f14727e = 0;
        this.f14741s = 0L;
        this.f14735m = false;
        this.f14740r = false;
        this.f14737o = null;
    }

    /* renamed from: a */
    public void m22902a(int i, int i2) {
        this.f14727e = i;
        this.f14728f = i2;
        int[] iArr = this.f14730h;
        if (iArr == null || iArr.length < i) {
            this.f14729g = new long[i];
            this.f14730h = new int[i];
        }
        int[] iArr2 = this.f14731i;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f14731i = new int[i3];
            this.f14732j = new int[i3];
            this.f14733k = new long[i3];
            this.f14734l = new boolean[i3];
            this.f14736n = new boolean[i3];
        }
    }

    /* renamed from: a */
    public void m22903a(int i) {
        ParsableByteArray qVar = this.f14739q;
        if (qVar == null || qVar.m20191c() < i) {
            this.f14739q = new ParsableByteArray(i);
        }
        this.f14738p = i;
        this.f14735m = true;
        this.f14740r = true;
    }

    /* renamed from: a */
    public void m22901a(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo23130b(this.f14739q.f18482a, 0, this.f14738p);
        this.f14739q.m20190c(0);
        this.f14740r = false;
    }

    /* renamed from: a */
    public void m22900a(ParsableByteArray qVar) {
        qVar.m20194a(this.f14739q.f18482a, 0, this.f14738p);
        this.f14739q.m20190c(0);
        this.f14740r = false;
    }

    /* renamed from: b */
    public long m22899b(int i) {
        return this.f14733k[i] + this.f14732j[i];
    }
}
