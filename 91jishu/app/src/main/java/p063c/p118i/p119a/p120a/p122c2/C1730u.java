package p063c.p118i.p119a.p120a.p122c2;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.u */
/* loaded from: classes.dex */
final class C1730u {

    /* renamed from: a */
    private final C1731a f7538a;

    /* renamed from: b */
    private int f7539b;

    /* renamed from: c */
    private long f7540c;

    /* renamed from: d */
    private long f7541d;

    /* renamed from: e */
    private long f7542e;

    /* renamed from: f */
    private long f7543f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.c2.u$a */
    /* loaded from: classes.dex */
    public static final class C1731a {

        /* renamed from: a */
        private final AudioTrack f7544a;

        /* renamed from: b */
        private final AudioTimestamp f7545b = new AudioTimestamp();

        /* renamed from: c */
        private long f7546c;

        /* renamed from: d */
        private long f7547d;

        /* renamed from: e */
        private long f7548e;

        public C1731a(AudioTrack audioTrack) {
            this.f7544a = audioTrack;
        }

        /* renamed from: a */
        public long m20033a() {
            return this.f7548e;
        }

        /* renamed from: b */
        public long m20032b() {
            return this.f7545b.nanoTime / 1000;
        }

        /* renamed from: c */
        public boolean m20031c() {
            boolean timestamp = this.f7544a.getTimestamp(this.f7545b);
            if (timestamp) {
                long j = this.f7545b.framePosition;
                if (this.f7547d > j) {
                    this.f7546c++;
                }
                this.f7547d = j;
                this.f7548e = j + (this.f7546c << 32);
            }
            return timestamp;
        }
    }

    public C1730u(AudioTrack audioTrack) {
        if (C2476p0.f10472a >= 19) {
            this.f7538a = new C1731a(audioTrack);
            m20035g();
            return;
        }
        this.f7538a = null;
        m20034h(3);
    }

    /* renamed from: h */
    private void m20034h(int i) {
        this.f7539b = i;
        long j = 10000;
        if (i == 0) {
            this.f7542e = 0L;
            this.f7543f = -1L;
            this.f7540c = System.nanoTime() / 1000;
        } else if (i != 1) {
            if (i == 2 || i == 3) {
                j = 10000000;
            } else if (i != 4) {
                throw new IllegalStateException();
            } else {
                j = 500000;
            }
        }
        this.f7541d = j;
    }

    /* renamed from: a */
    public void m20041a() {
        if (this.f7539b == 4) {
            m20035g();
        }
    }

    @TargetApi(19)
    /* renamed from: b */
    public long m20040b() {
        C1731a c1731a = this.f7538a;
        if (c1731a != null) {
            return c1731a.m20033a();
        }
        return -1L;
    }

    @TargetApi(19)
    /* renamed from: c */
    public long m20039c() {
        C1731a c1731a = this.f7538a;
        if (c1731a != null) {
            return c1731a.m20032b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: d */
    public boolean m20038d() {
        return this.f7539b == 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
        if (r0 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
        if (r0 == false) goto L19;
     */
    @TargetApi(19)
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m20037e(long j) {
        C1731a c1731a = this.f7538a;
        if (c1731a == null || j - this.f7542e < this.f7541d) {
            return false;
        }
        this.f7542e = j;
        boolean m20031c = c1731a.m20031c();
        int i = this.f7539b;
        if (i != 0) {
            if (i == 1) {
                if (m20031c) {
                    if (this.f7538a.m20033a() > this.f7543f) {
                        m20034h(2);
                    }
                }
                m20035g();
            } else if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                }
            }
        } else if (m20031c) {
            if (this.f7538a.m20032b() < this.f7540c) {
                return false;
            }
            this.f7543f = this.f7538a.m20033a();
            m20034h(1);
        } else if (j - this.f7540c > 500000) {
            m20034h(3);
        }
        return m20031c;
    }

    /* renamed from: f */
    public void m20036f() {
        m20034h(4);
    }

    /* renamed from: g */
    public void m20035g() {
        if (this.f7538a != null) {
            m20034h(0);
        }
    }
}
