package com.google.android.exoplayer2.video;

import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.video.n */
/* loaded from: classes.dex */
final class C4619n {

    /* renamed from: c */
    private boolean f17718c;

    /* renamed from: d */
    private boolean f17719d;

    /* renamed from: f */
    private int f17721f;

    /* renamed from: a */
    private C4620a f17716a = new C4620a();

    /* renamed from: b */
    private C4620a f17717b = new C4620a();

    /* renamed from: e */
    private long f17720e = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.n$a */
    /* loaded from: classes.dex */
    public static final class C4620a {

        /* renamed from: a */
        private long f17722a;

        /* renamed from: b */
        private long f17723b;

        /* renamed from: c */
        private long f17724c;

        /* renamed from: d */
        private long f17725d;

        /* renamed from: e */
        private long f17726e;

        /* renamed from: f */
        private long f17727f;

        /* renamed from: g */
        private final boolean[] f17728g = new boolean[15];

        /* renamed from: h */
        private int f17729h;

        /* renamed from: c */
        private static int m10898c(long j) {
            return (int) (j % 15);
        }

        /* renamed from: a */
        public long m10900a() {
            long j = this.f17726e;
            if (j == 0) {
                return 0L;
            }
            return this.f17727f / j;
        }

        /* renamed from: b */
        public long m10899b() {
            return this.f17727f;
        }

        /* renamed from: d */
        public boolean m10897d() {
            long j = this.f17725d;
            if (j == 0) {
                return false;
            }
            return this.f17728g[m10898c(j - 1)];
        }

        /* renamed from: e */
        public boolean m10896e() {
            return this.f17725d > 15 && this.f17729h == 0;
        }

        /* renamed from: f */
        public void m10895f(long j) {
            int i;
            long j2 = this.f17725d;
            if (j2 == 0) {
                this.f17722a = j;
            } else if (j2 == 1) {
                long j3 = j - this.f17722a;
                this.f17723b = j3;
                this.f17727f = j3;
                this.f17726e = 1L;
            } else {
                long j4 = j - this.f17724c;
                int m10898c = m10898c(j2);
                if (Math.abs(j4 - this.f17723b) <= 1000000) {
                    this.f17726e++;
                    this.f17727f += j4;
                    boolean[] zArr = this.f17728g;
                    if (zArr[m10898c]) {
                        zArr[m10898c] = false;
                        i = this.f17729h - 1;
                        this.f17729h = i;
                    }
                } else {
                    boolean[] zArr2 = this.f17728g;
                    if (!zArr2[m10898c]) {
                        zArr2[m10898c] = true;
                        i = this.f17729h + 1;
                        this.f17729h = i;
                    }
                }
            }
            this.f17725d++;
            this.f17724c = j;
        }

        /* renamed from: g */
        public void m10894g() {
            this.f17725d = 0L;
            this.f17726e = 0L;
            this.f17727f = 0L;
            this.f17729h = 0;
            Arrays.fill(this.f17728g, false);
        }
    }

    /* renamed from: a */
    public long m10907a() {
        if (m10903e()) {
            return this.f17716a.m10900a();
        }
        return -9223372036854775807L;
    }

    /* renamed from: b */
    public float m10906b() {
        if (m10903e()) {
            return (float) (1.0E9d / this.f17716a.m10900a());
        }
        return -1.0f;
    }

    /* renamed from: c */
    public int m10905c() {
        return this.f17721f;
    }

    /* renamed from: d */
    public long m10904d() {
        if (m10903e()) {
            return this.f17716a.m10899b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: e */
    public boolean m10903e() {
        return this.f17716a.m10896e();
    }

    /* renamed from: f */
    public void m10902f(long j) {
        this.f17716a.m10895f(j);
        int i = 0;
        if (this.f17716a.m10896e() && !this.f17719d) {
            this.f17718c = false;
        } else if (this.f17720e != -9223372036854775807L) {
            if (!this.f17718c || this.f17717b.m10897d()) {
                this.f17717b.m10894g();
                this.f17717b.m10895f(this.f17720e);
            }
            this.f17718c = true;
            this.f17717b.m10895f(j);
        }
        if (this.f17718c && this.f17717b.m10896e()) {
            C4620a c4620a = this.f17716a;
            this.f17716a = this.f17717b;
            this.f17717b = c4620a;
            this.f17718c = false;
            this.f17719d = false;
        }
        this.f17720e = j;
        if (!this.f17716a.m10896e()) {
            i = this.f17721f + 1;
        }
        this.f17721f = i;
    }

    /* renamed from: g */
    public void m10901g() {
        this.f17716a.m10894g();
        this.f17717b.m10894g();
        this.f17718c = false;
        this.f17720e = -9223372036854775807L;
        this.f17721f = 0;
    }
}
