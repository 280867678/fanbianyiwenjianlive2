package com.google.android.exoplayer2.e0.q;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StreamReader.java */
/* loaded from: classes.dex */
public abstract class h {
    private static final int n = 0;
    private static final int o = 1;
    private static final int p = 2;
    private static final int q = 3;

    /* renamed from: a  reason: collision with root package name */
    private final d f4664a = new d();

    /* renamed from: b  reason: collision with root package name */
    private o f4665b;

    /* renamed from: c  reason: collision with root package name */
    private g f4666c;

    /* renamed from: d  reason: collision with root package name */
    private f f4667d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private b j;
    private long k;
    private boolean l;
    private boolean m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamReader.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        Format f4668a;

        /* renamed from: b  reason: collision with root package name */
        f f4669b;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StreamReader.java */
    /* loaded from: classes.dex */
    public static final class c implements f {
        private c() {
        }

        @Override // com.google.android.exoplayer2.e0.q.f
        public long a(f fVar) throws IOException, InterruptedException {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.e0.q.f
        public long c(long j) {
            return 0L;
        }

        @Override // com.google.android.exoplayer2.e0.q.f
        public m c() {
            return new m.b(C.f4435b);
        }
    }

    private int b(f fVar, l lVar) throws IOException, InterruptedException {
        long a2 = this.f4667d.a(fVar);
        if (a2 >= 0) {
            lVar.f4640a = a2;
            return 1;
        }
        if (a2 < -1) {
            c(-(a2 + 2));
        }
        if (!this.l) {
            this.f4666c.a(this.f4667d.c());
            this.l = true;
        }
        if (this.k > 0 || this.f4664a.a(fVar)) {
            this.k = 0L;
            q b2 = this.f4664a.b();
            long a3 = a(b2);
            if (a3 >= 0) {
                long j = this.g;
                if (j + a3 >= this.e) {
                    long a4 = a(j);
                    this.f4665b.a(b2, b2.d());
                    this.f4665b.a(a4, 1, b2.d(), 0, null);
                    this.e = -1L;
                }
            }
            this.g += a3;
            return 0;
        }
        this.h = 3;
        return -1;
    }

    protected abstract long a(q qVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(g gVar, o oVar) {
        this.f4666c = gVar;
        this.f4665b = oVar;
        a(true);
    }

    protected abstract boolean a(q qVar, long j, b bVar) throws IOException, InterruptedException;

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(long j) {
        this.g = j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(boolean z) {
        if (z) {
            this.j = new b();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(long j, long j2) {
        this.f4664a.c();
        if (j == 0) {
            a(!this.l);
        } else if (this.h != 0) {
            this.e = this.f4667d.c(j2);
            this.h = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a(f fVar, l lVar) throws IOException, InterruptedException {
        int i = this.h;
        if (i == 0) {
            return a(fVar);
        }
        if (i == 1) {
            fVar.c((int) this.f);
            this.h = 2;
            return 0;
        } else if (i == 2) {
            return b(fVar, lVar);
        } else {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long b(long j) {
        return (this.i * j) / 1000000;
    }

    private int a(f fVar) throws IOException, InterruptedException {
        boolean z = true;
        while (z) {
            if (!this.f4664a.a(fVar)) {
                this.h = 3;
                return -1;
            }
            this.k = fVar.getPosition() - this.f;
            z = a(this.f4664a.b(), this.f, this.j);
            if (z) {
                this.f = fVar.getPosition();
            }
        }
        Format format = this.j.f4668a;
        this.i = format.H0;
        if (!this.m) {
            this.f4665b.a(format);
            this.m = true;
        }
        f fVar2 = this.j.f4669b;
        if (fVar2 != null) {
            this.f4667d = fVar2;
        } else if (fVar.a() == -1) {
            this.f4667d = new c();
        } else {
            e a2 = this.f4664a.a();
            this.f4667d = new com.google.android.exoplayer2.e0.q.a(this.f, fVar.a(), this, a2.h + a2.i, a2.f4662c);
        }
        this.j = null;
        this.h = 2;
        this.f4664a.d();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long a(long j) {
        return (j * 1000000) / this.i;
    }
}
