package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* compiled from: TrackFragment.java */
/* loaded from: classes.dex */
final class h {

    /* renamed from: a  reason: collision with root package name */
    public b f4811a;

    /* renamed from: b  reason: collision with root package name */
    public long f4812b;

    /* renamed from: c  reason: collision with root package name */
    public long f4813c;

    /* renamed from: d  reason: collision with root package name */
    public long f4814d;
    public int e;
    public int f;
    public long[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public long[] k;
    public boolean[] l;
    public boolean m;
    public boolean[] n;
    public g o;
    public int p;
    public q q;
    public boolean r;
    public long s;

    public void a() {
        this.e = 0;
        this.s = 0L;
        this.m = false;
        this.r = false;
        this.o = null;
    }

    public void b(int i) {
        q qVar = this.q;
        if (qVar == null || qVar.d() < i) {
            this.q = new q(i);
        }
        this.p = i;
        this.m = true;
        this.r = true;
    }

    public void a(int i, int i2) {
        this.e = i;
        this.f = i2;
        int[] iArr = this.h;
        if (iArr == null || iArr.length < i) {
            this.g = new long[i];
            this.h = new int[i];
        }
        int[] iArr2 = this.i;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.i = new int[i3];
            this.j = new int[i3];
            this.k = new long[i3];
            this.l = new boolean[i3];
            this.n = new boolean[i3];
        }
    }

    public void a(f fVar) throws IOException, InterruptedException {
        fVar.readFully(this.q.f5683a, 0, this.p);
        this.q.e(0);
        this.r = false;
    }

    public void a(q qVar) {
        qVar.a(this.q.f5683a, 0, this.p);
        this.q.e(0);
        this.r = false;
    }

    public long a(int i) {
        return this.k[i] + this.j[i];
    }
}
