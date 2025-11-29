package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.k */
/* loaded from: classes4.dex */
final class C6231k {

    /* renamed from: a */
    public C6211b f19265a;

    /* renamed from: b */
    public long f19266b;

    /* renamed from: c */
    public long f19267c;

    /* renamed from: d */
    public long f19268d;

    /* renamed from: e */
    public int f19269e;

    /* renamed from: f */
    public int f19270f;

    /* renamed from: g */
    public long[] f19271g;

    /* renamed from: h */
    public int[] f19272h;

    /* renamed from: i */
    public int[] f19273i;

    /* renamed from: j */
    public int[] f19274j;

    /* renamed from: k */
    public long[] f19275k;

    /* renamed from: l */
    public boolean[] f19276l;

    /* renamed from: m */
    public boolean f19277m;

    /* renamed from: n */
    public boolean[] f19278n;

    /* renamed from: o */
    public C6230j f19279o;

    /* renamed from: p */
    public int f19280p;

    /* renamed from: q */
    public C6836r f19281q;

    /* renamed from: r */
    public boolean f19282r;

    /* renamed from: s */
    public long f19283s;

    /* renamed from: a */
    public void m50158a() {
        this.f19269e = 0;
        this.f19283s = 0L;
        this.f19277m = false;
        this.f19282r = false;
        this.f19279o = null;
    }

    /* renamed from: a */
    public void m50156a(int i, int i2) {
        this.f19269e = i;
        this.f19270f = i2;
        int[] iArr = this.f19272h;
        if (iArr == null || iArr.length < i) {
            this.f19271g = new long[i];
            this.f19272h = new int[i];
        }
        int[] iArr2 = this.f19273i;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f19273i = new int[i3];
            this.f19274j = new int[i3];
            this.f19275k = new long[i3];
            this.f19276l = new boolean[i3];
            this.f19278n = new boolean[i3];
        }
    }

    /* renamed from: a */
    public void m50157a(int i) {
        C6836r rVar = this.f19281q;
        if (rVar == null || rVar.m47597c() < i) {
            this.f19281q = new C6836r(i);
        }
        this.f19280p = i;
        this.f19277m = true;
        this.f19282r = true;
    }

    /* renamed from: a */
    public void m50155a(AbstractC6140f fVar) throws IOException, InterruptedException {
        fVar.mo50438b(this.f19281q.f22633a, 0, this.f19280p);
        this.f19281q.m47596c(0);
        this.f19282r = false;
    }

    /* renamed from: a */
    public void m50154a(C6836r rVar) {
        rVar.m47600a(this.f19281q.f22633a, 0, this.f19280p);
        this.f19281q.m47596c(0);
        this.f19282r = false;
    }

    /* renamed from: b */
    public long m50153b(int i) {
        return this.f19275k[i] + this.f19274j[i];
    }
}
