package com.google.android.exoplayer2.video;

import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.video.n */
/* loaded from: classes.dex */
final class C4597n {

    /* renamed from: c */
    private boolean f17705c;

    /* renamed from: d */
    private boolean f17706d;

    /* renamed from: f */
    private int f17708f;

    /* renamed from: a */
    private C4598a f17703a = new C4598a();

    /* renamed from: b */
    private C4598a f17704b = new C4598a();

    /* renamed from: e */
    private long f17707e = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.n$a */
    /* loaded from: classes.dex */
    public static final class C4598a {

        /* renamed from: a */
        private long f17709a;

        /* renamed from: b */
        private long f17710b;

        /* renamed from: c */
        private long f17711c;

        /* renamed from: d */
        private long f17712d;

        /* renamed from: e */
        private long f17713e;

        /* renamed from: f */
        private long f17714f;

        /* renamed from: g */
        private final boolean[] f17715g = new boolean[15];

        /* renamed from: h */
        private int f17716h;

        /* renamed from: c */
        private static int m19882c(long j) {
            return (int) (j % 15);
        }

        /* renamed from: a */
        public long mo15926a() {
            long j = this.f17713e;
            if (j == 0) {
                return 0L;
            }
            return this.f17714f / j;
        }

        /* renamed from: b */
        public long mo15927b() {
            return this.f17714f;
        }

        /* renamed from: d */
        public boolean mo15928d() {
            long j = this.f17712d;
            if (j == 0) {
                return false;
            }
            return this.f17715g[m19882c(j - 1)];
        }

        /* renamed from: e */
        public boolean mo15929e() {
            return this.f17712d > 15 && this.f17716h == 0;
        }

        /* renamed from: f */
        public void mo15930f(long j) {
            int i;
            long j2 = this.f17712d;
            if (j2 == 0) {
                this.f17709a = j;
            } else if (j2 == 1) {
                long j3 = j - this.f17709a;
                this.f17710b = j3;
                this.f17714f = j3;
                this.f17713e = 1L;
            } else {
                long j4 = j - this.f17711c;
                int m19882c = m19882c(j2);
                if (Math.abs(j4 - this.f17710b) <= 1000000) {
                    this.f17713e++;
                    this.f17714f += j4;
                    boolean[] zArr = this.f17715g;
                    if (zArr[m19882c]) {
                        zArr[m19882c] = false;
                        i = this.f17716h - 1;
                        this.f17716h = i;
                    }
                } else {
                    boolean[] zArr2 = this.f17715g;
                    if (!zArr2[m19882c]) {
                        zArr2[m19882c] = true;
                        i = this.f17716h + 1;
                        this.f17716h = i;
                    }
                }
            }
            this.f17712d++;
            this.f17711c = j;
        }

        /* renamed from: g */
        public void mo15931g() {
            this.f17712d = 0L;
            this.f17713e = 0L;
            this.f17714f = 0L;
            this.f17716h = 0;
            Arrays.fill(this.f17715g, false);
        }
    }

    /* renamed from: a */
    public long mo15919a() {
        if (mo15923e()) {
            return this.f17703a.mo15926a();
        }
        return -9223372036854775807L;
    }

    /* renamed from: b */
    public float mo15920b() {
        if (mo15923e()) {
            return (float) (1.0E9d / this.f17703a.mo15926a());
        }
        return -1.0f;
    }

    /* renamed from: c */
    public int mo15921c() {
        return this.f17708f;
    }

    /* renamed from: d */
    public long mo15922d() {
        if (mo15923e()) {
            return this.f17703a.mo15927b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: e */
    public boolean mo15923e() {
        return this.f17703a.mo15929e();
    }

    /* renamed from: f */
    public void mo15924f(long j) {
        this.f17703a.mo15930f(j);
        int i = 0;
        if (this.f17703a.mo15929e() && !this.f17706d) {
            this.f17705c = false;
        } else if (this.f17707e != -9223372036854775807L) {
            if (!this.f17705c || this.f17704b.mo15928d()) {
                this.f17704b.mo15931g();
                this.f17704b.mo15930f(this.f17707e);
            }
            this.f17705c = true;
            this.f17704b.mo15930f(j);
        }
        if (this.f17705c && this.f17704b.mo15929e()) {
            C4598a c4598a = this.f17703a;
            this.f17703a = this.f17704b;
            this.f17704b = c4598a;
            this.f17705c = false;
            this.f17706d = false;
        }
        this.f17707e = j;
        if (!this.f17703a.mo15929e()) {
            i = this.f17708f + 1;
        }
        this.f17708f = i;
    }

    /* renamed from: g */
    public void mo15925g() {
        this.f17703a.mo15931g();
        this.f17704b.mo15931g();
        this.f17705c = false;
        this.f17707e = -9223372036854775807L;
        this.f17708f = 0;
    }
}
