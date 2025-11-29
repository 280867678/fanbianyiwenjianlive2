package com.google.android.exoplayer2.video;

import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.video.n */
/* loaded from: classes.dex */
final class C4692n {

    /* renamed from: c */
    private boolean f17891c;

    /* renamed from: d */
    private boolean f17892d;

    /* renamed from: f */
    private int f17894f;

    /* renamed from: a */
    private C4693a f17889a = new C4693a();

    /* renamed from: b */
    private C4693a f17890b = new C4693a();

    /* renamed from: e */
    private long f17893e = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.n$a */
    /* loaded from: classes.dex */
    public static final class C4693a {

        /* renamed from: a */
        private long f17895a;

        /* renamed from: b */
        private long f17896b;

        /* renamed from: c */
        private long f17897c;

        /* renamed from: d */
        private long f17898d;

        /* renamed from: e */
        private long f17899e;

        /* renamed from: f */
        private long f17900f;

        /* renamed from: g */
        private final boolean[] f17901g = new boolean[15];

        /* renamed from: h */
        private int f17902h;

        /* renamed from: c */
        private static int m11808c(long j) {
            return (int) (j % 15);
        }

        /* renamed from: a */
        public long m11810a() {
            long j = this.f17899e;
            if (j == 0) {
                return 0L;
            }
            return this.f17900f / j;
        }

        /* renamed from: b */
        public long m11809b() {
            return this.f17900f;
        }

        /* renamed from: d */
        public boolean m11807d() {
            long j = this.f17898d;
            if (j == 0) {
                return false;
            }
            return this.f17901g[m11808c(j - 1)];
        }

        /* renamed from: e */
        public boolean m11806e() {
            return this.f17898d > 15 && this.f17902h == 0;
        }

        /* renamed from: f */
        public void m11805f(long j) {
            int i;
            long j2 = this.f17898d;
            if (j2 == 0) {
                this.f17895a = j;
            } else if (j2 == 1) {
                long j3 = j - this.f17895a;
                this.f17896b = j3;
                this.f17900f = j3;
                this.f17899e = 1L;
            } else {
                long j4 = j - this.f17897c;
                int m11808c = m11808c(j2);
                if (Math.abs(j4 - this.f17896b) <= 1000000) {
                    this.f17899e++;
                    this.f17900f += j4;
                    boolean[] zArr = this.f17901g;
                    if (zArr[m11808c]) {
                        zArr[m11808c] = false;
                        i = this.f17902h - 1;
                        this.f17902h = i;
                    }
                } else {
                    boolean[] zArr2 = this.f17901g;
                    if (!zArr2[m11808c]) {
                        zArr2[m11808c] = true;
                        i = this.f17902h + 1;
                        this.f17902h = i;
                    }
                }
            }
            this.f17898d++;
            this.f17897c = j;
        }

        /* renamed from: g */
        public void m11804g() {
            this.f17898d = 0L;
            this.f17899e = 0L;
            this.f17900f = 0L;
            this.f17902h = 0;
            Arrays.fill(this.f17901g, false);
        }
    }

    /* renamed from: a */
    public long m11817a() {
        if (m11813e()) {
            return this.f17889a.m11810a();
        }
        return -9223372036854775807L;
    }

    /* renamed from: b */
    public float m11816b() {
        if (m11813e()) {
            return (float) (1.0E9d / this.f17889a.m11810a());
        }
        return -1.0f;
    }

    /* renamed from: c */
    public int m11815c() {
        return this.f17894f;
    }

    /* renamed from: d */
    public long m11814d() {
        if (m11813e()) {
            return this.f17889a.m11809b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: e */
    public boolean m11813e() {
        return this.f17889a.m11806e();
    }

    /* renamed from: f */
    public void m11812f(long j) {
        this.f17889a.m11805f(j);
        int i = 0;
        if (this.f17889a.m11806e() && !this.f17892d) {
            this.f17891c = false;
        } else if (this.f17893e != -9223372036854775807L) {
            if (!this.f17891c || this.f17890b.m11807d()) {
                this.f17890b.m11804g();
                this.f17890b.m11805f(this.f17893e);
            }
            this.f17891c = true;
            this.f17890b.m11805f(j);
        }
        if (this.f17891c && this.f17890b.m11806e()) {
            C4693a c4693a = this.f17889a;
            this.f17889a = this.f17890b;
            this.f17890b = c4693a;
            this.f17891c = false;
            this.f17892d = false;
        }
        this.f17893e = j;
        if (!this.f17889a.m11806e()) {
            i = this.f17894f + 1;
        }
        this.f17894f = i;
    }

    /* renamed from: g */
    public void m11811g() {
        this.f17889a.m11804g();
        this.f17890b.m11804g();
        this.f17891c = false;
        this.f17893e = -9223372036854775807L;
        this.f17894f = 0;
    }
}
