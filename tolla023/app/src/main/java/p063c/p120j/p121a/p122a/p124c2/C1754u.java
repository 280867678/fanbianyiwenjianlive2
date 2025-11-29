package p063c.p120j.p121a.p122a.p124c2;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.u */
/* loaded from: classes.dex */
final class C1754u {

    /* renamed from: a */
    private final C1755a f7566a;

    /* renamed from: b */
    private int f7567b;

    /* renamed from: c */
    private long f7568c;

    /* renamed from: d */
    private long f7569d;

    /* renamed from: e */
    private long f7570e;

    /* renamed from: f */
    private long f7571f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.c2.u$a */
    /* loaded from: classes.dex */
    public static final class C1755a {

        /* renamed from: a */
        private final AudioTrack f7572a;

        /* renamed from: b */
        private final AudioTimestamp f7573b = new AudioTimestamp();

        /* renamed from: c */
        private long f7574c;

        /* renamed from: d */
        private long f7575d;

        /* renamed from: e */
        private long f7576e;

        public C1755a(AudioTrack audioTrack) {
            this.f7572a = audioTrack;
        }

        /* renamed from: a */
        public long m21040a() {
            return this.f7576e;
        }

        /* renamed from: b */
        public long m21039b() {
            return this.f7573b.nanoTime / 1000;
        }

        /* renamed from: c */
        public boolean m21038c() {
            boolean timestamp = this.f7572a.getTimestamp(this.f7573b);
            if (timestamp) {
                long j = this.f7573b.framePosition;
                if (this.f7575d > j) {
                    this.f7574c++;
                }
                this.f7575d = j;
                this.f7576e = j + (this.f7574c << 32);
            }
            return timestamp;
        }
    }

    public C1754u(AudioTrack audioTrack) {
        if (C2500p0.f10500a >= 19) {
            this.f7566a = new C1755a(audioTrack);
            m21042g();
            return;
        }
        this.f7566a = null;
        m21041h(3);
    }

    /* renamed from: h */
    private void m21041h(int i) {
        this.f7567b = i;
        long j = 10000;
        if (i == 0) {
            this.f7570e = 0L;
            this.f7571f = -1L;
            this.f7568c = System.nanoTime() / 1000;
        } else if (i != 1) {
            if (i == 2 || i == 3) {
                j = 10000000;
            } else if (i != 4) {
                throw new IllegalStateException();
            } else {
                j = 500000;
            }
        }
        this.f7569d = j;
    }

    /* renamed from: a */
    public void m21048a() {
        if (this.f7567b == 4) {
            m21042g();
        }
    }

    @TargetApi(19)
    /* renamed from: b */
    public long m21047b() {
        C1755a c1755a = this.f7566a;
        if (c1755a != null) {
            return c1755a.m21040a();
        }
        return -1L;
    }

    @TargetApi(19)
    /* renamed from: c */
    public long m21046c() {
        C1755a c1755a = this.f7566a;
        if (c1755a != null) {
            return c1755a.m21039b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: d */
    public boolean m21045d() {
        return this.f7567b == 2;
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
    public boolean m21044e(long j) {
        C1755a c1755a = this.f7566a;
        if (c1755a == null || j - this.f7570e < this.f7569d) {
            return false;
        }
        this.f7570e = j;
        boolean m21038c = c1755a.m21038c();
        int i = this.f7567b;
        if (i != 0) {
            if (i == 1) {
                if (m21038c) {
                    if (this.f7566a.m21040a() > this.f7571f) {
                        m21041h(2);
                    }
                }
                m21042g();
            } else if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                }
            }
        } else if (m21038c) {
            if (this.f7566a.m21039b() < this.f7568c) {
                return false;
            }
            this.f7571f = this.f7566a.m21040a();
            m21041h(1);
        } else if (j - this.f7568c > 500000) {
            m21041h(3);
        }
        return m21038c;
    }

    /* renamed from: f */
    public void m21043f() {
        m21041h(4);
    }

    /* renamed from: g */
    public void m21042g() {
        if (this.f7566a != null) {
            m21041h(0);
        }
    }
}
