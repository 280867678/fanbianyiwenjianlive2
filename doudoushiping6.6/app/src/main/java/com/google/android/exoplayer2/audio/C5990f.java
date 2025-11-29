package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.audio.f */
/* loaded from: classes4.dex */
final class C5990f {

    /* renamed from: a */
    private static final int f17445a = 0;

    /* renamed from: b */
    private static final int f17446b = 1;

    /* renamed from: c */
    private static final int f17447c = 2;

    /* renamed from: d */
    private static final int f17448d = 3;

    /* renamed from: e */
    private static final int f17449e = 4;

    /* renamed from: f */
    private static final int f17450f = 5000;

    /* renamed from: g */
    private static final int f17451g = 10000000;

    /* renamed from: h */
    private static final int f17452h = 500000;

    /* renamed from: i */
    private static final int f17453i = 500000;
    @AbstractC0209ag

    /* renamed from: j */
    private final C5991a f17454j;

    /* renamed from: k */
    private int f17455k;

    /* renamed from: l */
    private long f17456l;

    /* renamed from: m */
    private long f17457m;

    /* renamed from: n */
    private long f17458n;

    /* renamed from: o */
    private long f17459o;

    public C5990f(AudioTrack audioTrack) {
        if (C6812ad.f22479a >= 19) {
            this.f17454j = new C5991a(audioTrack);
            m50906e();
            return;
        }
        this.f17454j = null;
        m50911a(3);
    }

    /* renamed from: a */
    public boolean m50910a(long j) {
        C5991a aVar = this.f17454j;
        if (aVar == null || j - this.f17458n < this.f17457m) {
            return false;
        }
        this.f17458n = j;
        boolean a = aVar.m50903a();
        int i = this.f17455k;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return a;
                        }
                        throw new IllegalStateException();
                    } else if (!a) {
                        return a;
                    } else {
                        m50906e();
                        return a;
                    }
                } else if (a) {
                    return a;
                } else {
                    m50906e();
                    return a;
                }
            } else if (!a) {
                m50906e();
                return a;
            } else if (this.f17454j.m50901c() <= this.f17459o) {
                return a;
            } else {
                m50911a(2);
                return a;
            }
        } else if (a) {
            if (this.f17454j.m50902b() < this.f17456l) {
                return false;
            }
            this.f17459o = this.f17454j.m50901c();
            m50911a(1);
            return a;
        } else if (j - this.f17456l <= 500000) {
            return a;
        } else {
            m50911a(3);
            return a;
        }
    }

    /* renamed from: a */
    public void m50912a() {
        m50911a(4);
    }

    /* renamed from: b */
    public void m50909b() {
        if (this.f17455k == 4) {
            m50906e();
        }
    }

    /* renamed from: c */
    public boolean m50908c() {
        int i = this.f17455k;
        return i == 1 || i == 2;
    }

    /* renamed from: d */
    public boolean m50907d() {
        return this.f17455k == 2;
    }

    /* renamed from: e */
    public void m50906e() {
        if (this.f17454j != null) {
            m50911a(0);
        }
    }

    /* renamed from: f */
    public long m50905f() {
        C5991a aVar = this.f17454j;
        return aVar != null ? aVar.m50902b() : C6011c.f17743b;
    }

    /* renamed from: g */
    public long m50904g() {
        C5991a aVar = this.f17454j;
        if (aVar != null) {
            return aVar.m50901c();
        }
        return -1L;
    }

    /* renamed from: a */
    private void m50911a(int i) {
        this.f17455k = i;
        if (i == 0) {
            this.f17458n = 0L;
            this.f17459o = -1L;
            this.f17456l = System.nanoTime() / 1000;
            this.f17457m = C6240h.f19327a;
        } else if (i == 1) {
            this.f17457m = C6240h.f19327a;
        } else if (i == 2 || i == 3) {
            this.f17457m = 10000000L;
        } else if (i == 4) {
            this.f17457m = 500000L;
        } else {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(19)
    /* renamed from: com.google.android.exoplayer2.audio.f$a */
    /* loaded from: classes4.dex */
    public static final class C5991a {

        /* renamed from: a */
        private final AudioTrack f17460a;

        /* renamed from: b */
        private final AudioTimestamp f17461b = new AudioTimestamp();

        /* renamed from: c */
        private long f17462c;

        /* renamed from: d */
        private long f17463d;

        /* renamed from: e */
        private long f17464e;

        public C5991a(AudioTrack audioTrack) {
            this.f17460a = audioTrack;
        }

        /* renamed from: a */
        public boolean m50903a() {
            boolean timestamp = this.f17460a.getTimestamp(this.f17461b);
            if (timestamp) {
                long j = this.f17461b.framePosition;
                if (this.f17463d > j) {
                    this.f17462c++;
                }
                this.f17463d = j;
                this.f17464e = j + (this.f17462c << 32);
            }
            return timestamp;
        }

        /* renamed from: b */
        public long m50902b() {
            return this.f17461b.nanoTime / 1000;
        }

        /* renamed from: c */
        public long m50901c() {
            return this.f17464e;
        }
    }
}
