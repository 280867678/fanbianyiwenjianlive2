package p063c.p118i.p119a.p120a.p122c2;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.u */
/* loaded from: classes.dex */
final class C1712u {

    /* renamed from: a */
    private final C1713a f7532a;

    /* renamed from: b */
    private int f7533b;

    /* renamed from: c */
    private long f7534c;

    /* renamed from: d */
    private long f7535d;

    /* renamed from: e */
    private long f7536e;

    /* renamed from: f */
    private long f7537f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.c2.u$a */
    /* loaded from: classes.dex */
    public static final class C1713a {

        /* renamed from: a */
        private final AudioTrack f7538a;

        /* renamed from: b */
        private final AudioTimestamp f7539b = new AudioTimestamp();

        /* renamed from: c */
        private long f7540c;

        /* renamed from: d */
        private long f7541d;

        /* renamed from: e */
        private long f7542e;

        public C1713a(AudioTrack audioTrack) {
            this.f7538a = audioTrack;
        }

        /* renamed from: a */
        public long mo7287a() {
            return this.f7542e;
        }

        /* renamed from: b */
        public long mo7288b() {
            return this.f7539b.nanoTime / 1000;
        }

        /* renamed from: c */
        public boolean mo7289c() {
            boolean timestamp = this.f7538a.getTimestamp(this.f7539b);
            if (timestamp) {
                long j = this.f7539b.framePosition;
                if (this.f7541d > j) {
                    this.f7540c++;
                }
                this.f7541d = j;
                this.f7542e = j + (this.f7540c << 32);
            }
            return timestamp;
        }
    }

    public C1712u(AudioTrack audioTrack) {
        if (C2458p0.f10466a >= 19) {
            this.f7532a = new C1713a(audioTrack);
            mo7286g();
            return;
        }
        this.f7532a = null;
        m8220h(3);
    }

    /* renamed from: h */
    private void m8220h(int i) {
        this.f7533b = i;
        long j = 10000;
        if (i == 0) {
            this.f7536e = 0L;
            this.f7537f = -1L;
            this.f7534c = System.nanoTime() / 1000;
        } else if (i != 1) {
            if (i == 2 || i == 3) {
                j = 10000000;
            } else if (i != 4) {
                throw new IllegalStateException();
            } else {
                j = 500000;
            }
        }
        this.f7535d = j;
    }

    /* renamed from: a */
    public void mo7280a() {
        if (this.f7533b == 4) {
            mo7286g();
        }
    }

    @TargetApi(19)
    /* renamed from: b */
    public long mo7281b() {
        C1713a c1713a = this.f7532a;
        if (c1713a != null) {
            return c1713a.mo7287a();
        }
        return -1L;
    }

    @TargetApi(19)
    /* renamed from: c */
    public long mo7282c() {
        C1713a c1713a = this.f7532a;
        if (c1713a != null) {
            return c1713a.mo7288b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: d */
    public boolean mo7283d() {
        return this.f7533b == 2;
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
    public boolean mo7284e(long j) {
        C1713a c1713a = this.f7532a;
        if (c1713a == null || j - this.f7536e < this.f7535d) {
            return false;
        }
        this.f7536e = j;
        boolean mo7289c = c1713a.mo7289c();
        int i = this.f7533b;
        if (i != 0) {
            if (i == 1) {
                if (mo7289c) {
                    if (this.f7532a.mo7287a() > this.f7537f) {
                        m8220h(2);
                    }
                }
                mo7286g();
            } else if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                }
            }
        } else if (mo7289c) {
            if (this.f7532a.mo7288b() < this.f7534c) {
                return false;
            }
            this.f7537f = this.f7532a.mo7287a();
            m8220h(1);
        } else if (j - this.f7534c > 500000) {
            m8220h(3);
        }
        return mo7289c;
    }

    /* renamed from: f */
    public void mo7285f() {
        m8220h(4);
    }

    /* renamed from: g */
    public void mo7286g() {
        if (this.f7532a != null) {
            m8220h(0);
        }
    }
}
