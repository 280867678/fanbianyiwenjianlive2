package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.h */
/* loaded from: classes.dex */
final class TrackFragment {

    /* renamed from: a */
    public DefaultSampleValues f16749a;

    /* renamed from: b */
    public long f16750b;

    /* renamed from: c */
    public long f16751c;

    /* renamed from: d */
    public long f16752d;

    /* renamed from: e */
    public int f16753e;

    /* renamed from: f */
    public int f16754f;

    /* renamed from: g */
    public long[] f16755g;

    /* renamed from: h */
    public int[] f16756h;

    /* renamed from: i */
    public int[] f16757i;

    /* renamed from: j */
    public int[] f16758j;

    /* renamed from: k */
    public long[] f16759k;

    /* renamed from: l */
    public boolean[] f16760l;

    /* renamed from: m */
    public boolean f16761m;

    /* renamed from: n */
    public boolean[] f16762n;

    /* renamed from: o */
    public TrackEncryptionBox f16763o;

    /* renamed from: p */
    public int f16764p;

    /* renamed from: q */
    public ParsableByteArray f16765q;

    /* renamed from: r */
    public boolean f16766r;

    /* renamed from: s */
    public long f16767s;

    /* renamed from: a */
    public void m25489a() {
        this.f16753e = 0;
        this.f16767s = 0L;
        this.f16761m = false;
        this.f16766r = false;
        this.f16763o = null;
    }

    /* renamed from: a */
    public void m25487a(int i, int i2) {
        this.f16753e = i;
        this.f16754f = i2;
        int[] iArr = this.f16756h;
        if (iArr == null || iArr.length < i) {
            this.f16755g = new long[i];
            this.f16756h = new int[i];
        }
        int[] iArr2 = this.f16757i;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f16757i = new int[i3];
            this.f16758j = new int[i3];
            this.f16759k = new long[i3];
            this.f16760l = new boolean[i3];
            this.f16762n = new boolean[i3];
        }
    }

    /* renamed from: a */
    public void m25488a(int i) {
        ParsableByteArray qVar = this.f16765q;
        if (qVar == null || qVar.m22776c() < i) {
            this.f16765q = new ParsableByteArray(i);
        }
        this.f16764p = i;
        this.f16761m = true;
        this.f16766r = true;
    }

    /* renamed from: a */
    public void m25486a(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo25715b(this.f16765q.f20508a, 0, this.f16764p);
        this.f16765q.m22775c(0);
        this.f16766r = false;
    }

    /* renamed from: a */
    public void m25485a(ParsableByteArray qVar) {
        qVar.m22779a(this.f16765q.f20508a, 0, this.f16764p);
        this.f16765q.m22775c(0);
        this.f16766r = false;
    }

    /* renamed from: b */
    public long m25484b(int i) {
        return this.f16759k[i] + this.f16758j[i];
    }
}
