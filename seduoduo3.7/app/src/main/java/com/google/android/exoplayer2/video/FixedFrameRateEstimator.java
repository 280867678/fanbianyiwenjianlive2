package com.google.android.exoplayer2.video;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class FixedFrameRateEstimator {

    /* renamed from: c */
    public boolean f19653c;

    /* renamed from: d */
    public boolean f19654d;

    /* renamed from: f */
    public int f19656f;

    /* renamed from: a */
    public Matcher f19651a = new Matcher();

    /* renamed from: b */
    public Matcher f19652b = new Matcher();

    /* renamed from: e */
    public long f19655e = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Matcher {

        /* renamed from: a */
        public long f19657a;

        /* renamed from: b */
        public long f19658b;

        /* renamed from: c */
        public long f19659c;

        /* renamed from: d */
        public long f19660d;

        /* renamed from: e */
        public long f19661e;

        /* renamed from: f */
        public long f19662f;

        /* renamed from: g */
        public final boolean[] f19663g = new boolean[15];

        /* renamed from: h */
        public int f19664h;

        /* renamed from: a */
        public long m25198a() {
            long j = this.f19661e;
            if (j == 0) {
                return 0L;
            }
            return this.f19662f / j;
        }

        /* renamed from: b */
        public long m25196b() {
            return this.f19662f;
        }

        /* renamed from: c */
        public boolean m25194c() {
            long j = this.f19660d;
            if (j == 0) {
                return false;
            }
            return this.f19663g[m25197a(j - 1)];
        }

        /* renamed from: d */
        public boolean m25193d() {
            return this.f19660d > 15 && this.f19664h == 0;
        }

        /* renamed from: e */
        public void m25192e() {
            this.f19660d = 0L;
            this.f19661e = 0L;
            this.f19662f = 0L;
            this.f19664h = 0;
            Arrays.fill(this.f19663g, false);
        }

        /* renamed from: a */
        public static int m25197a(long j) {
            return (int) (j % 15);
        }

        /* renamed from: b */
        public void m25195b(long j) {
            long j2 = this.f19660d;
            if (j2 == 0) {
                this.f19657a = j;
            } else if (j2 == 1) {
                this.f19658b = j - this.f19657a;
                this.f19662f = this.f19658b;
                this.f19661e = 1L;
            } else {
                long j3 = j - this.f19659c;
                int a = m25197a(j2);
                if (Math.abs(j3 - this.f19658b) <= 1000000) {
                    this.f19661e++;
                    this.f19662f += j3;
                    boolean[] zArr = this.f19663g;
                    if (zArr[a]) {
                        zArr[a] = false;
                        this.f19664h--;
                    }
                } else {
                    boolean[] zArr2 = this.f19663g;
                    if (!zArr2[a]) {
                        zArr2[a] = true;
                        this.f19664h++;
                    }
                }
            }
            this.f19660d++;
            this.f19659c = j;
        }
    }

    /* renamed from: a */
    public void m25204a(long j) {
        this.f19651a.m25195b(j);
        int i = 0;
        if (this.f19651a.m25193d() && !this.f19654d) {
            this.f19653c = false;
        } else if (this.f19655e != -9223372036854775807L) {
            if (!this.f19653c || this.f19652b.m25194c()) {
                this.f19652b.m25192e();
                this.f19652b.m25195b(this.f19655e);
            }
            this.f19653c = true;
            this.f19652b.m25195b(j);
        }
        if (this.f19653c && this.f19652b.m25193d()) {
            Matcher matcher = this.f19651a;
            this.f19651a = this.f19652b;
            this.f19652b = matcher;
            this.f19653c = false;
            this.f19654d = false;
        }
        this.f19655e = j;
        if (!this.f19651a.m25193d()) {
            i = this.f19656f + 1;
        }
        this.f19656f = i;
    }

    /* renamed from: b */
    public float m25203b() {
        if (m25200e()) {
            return (float) (1.0E9d / this.f19651a.m25198a());
        }
        return -1.0f;
    }

    /* renamed from: c */
    public int m25202c() {
        return this.f19656f;
    }

    /* renamed from: d */
    public long m25201d() {
        if (m25200e()) {
            return this.f19651a.m25196b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: e */
    public boolean m25200e() {
        return this.f19651a.m25193d();
    }

    /* renamed from: f */
    public void m25199f() {
        this.f19651a.m25192e();
        this.f19652b.m25192e();
        this.f19653c = false;
        this.f19655e = -9223372036854775807L;
        this.f19656f = 0;
    }

    /* renamed from: a */
    public long m25205a() {
        if (m25200e()) {
            return this.f19651a.m25198a();
        }
        return -9223372036854775807L;
    }
}
