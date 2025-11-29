package p067e.p170j.p171a.p172a.p174i0;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.i0.m */
/* loaded from: classes.dex */
public final class AudioTimestampPoller {
    @Nullable

    /* renamed from: a */
    public final C4374a f13498a;

    /* renamed from: b */
    public int f13499b;

    /* renamed from: c */
    public long f13500c;

    /* renamed from: d */
    public long f13501d;

    /* renamed from: e */
    public long f13502e;

    /* renamed from: f */
    public long f13503f;

    /* compiled from: AudioTimestampPoller.java */
    @TargetApi(19)
    /* renamed from: e.j.a.a.i0.m$a */
    /* loaded from: classes.dex */
    public static final class C4374a {

        /* renamed from: a */
        public final AudioTrack f13504a;

        /* renamed from: b */
        public final AudioTimestamp f13505b = new AudioTimestamp();

        /* renamed from: c */
        public long f13506c;

        /* renamed from: d */
        public long f13507d;

        /* renamed from: e */
        public long f13508e;

        public C4374a(AudioTrack audioTrack) {
            this.f13504a = audioTrack;
        }

        /* renamed from: a */
        public long m8626a() {
            return this.f13508e;
        }

        /* renamed from: b */
        public long m8625b() {
            return this.f13505b.nanoTime / 1000;
        }

        /* renamed from: c */
        public boolean m8624c() {
            boolean timestamp = this.f13504a.getTimestamp(this.f13505b);
            if (timestamp) {
                long j = this.f13505b.framePosition;
                if (this.f13507d > j) {
                    this.f13506c++;
                }
                this.f13507d = j;
                this.f13508e = j + (this.f13506c << 32);
            }
            return timestamp;
        }
    }

    public AudioTimestampPoller(AudioTrack audioTrack) {
        if (C4643i0.f16423a >= 19) {
            this.f13498a = new C4374a(audioTrack);
            m8627g();
            return;
        }
        this.f13498a = null;
        m8634a(3);
    }

    /* renamed from: a */
    public boolean m8633a(long j) {
        C4374a aVar = this.f13498a;
        if (aVar == null || j - this.f13502e < this.f13501d) {
            return false;
        }
        this.f13502e = j;
        boolean c = aVar.m8624c();
        int i = this.f13499b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return c;
                        }
                        throw new IllegalStateException();
                    } else if (!c) {
                        return c;
                    } else {
                        m8627g();
                        return c;
                    }
                } else if (c) {
                    return c;
                } else {
                    m8627g();
                    return c;
                }
            } else if (!c) {
                m8627g();
                return c;
            } else if (this.f13498a.m8626a() <= this.f13503f) {
                return c;
            } else {
                m8634a(2);
                return c;
            }
        } else if (c) {
            if (this.f13498a.m8625b() < this.f13500c) {
                return false;
            }
            this.f13503f = this.f13498a.m8626a();
            m8634a(1);
            return c;
        } else if (j - this.f13500c <= 500000) {
            return c;
        } else {
            m8634a(3);
            return c;
        }
    }

    /* renamed from: b */
    public long m8632b() {
        C4374a aVar = this.f13498a;
        if (aVar != null) {
            return aVar.m8626a();
        }
        return -1L;
    }

    /* renamed from: c */
    public long m8631c() {
        C4374a aVar = this.f13498a;
        if (aVar != null) {
            return aVar.m8625b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: d */
    public boolean m8630d() {
        int i = this.f13499b;
        return i == 1 || i == 2;
    }

    /* renamed from: e */
    public boolean m8629e() {
        return this.f13499b == 2;
    }

    /* renamed from: f */
    public void m8628f() {
        m8634a(4);
    }

    /* renamed from: g */
    public void m8627g() {
        if (this.f13498a != null) {
            m8634a(0);
        }
    }

    /* renamed from: a */
    public void m8635a() {
        if (this.f13499b == 4) {
            m8627g();
        }
    }

    /* renamed from: a */
    public final void m8634a(int i) {
        this.f13499b = i;
        if (i == 0) {
            this.f13502e = 0L;
            this.f13503f = -1L;
            this.f13500c = System.nanoTime() / 1000;
            this.f13501d = 5000L;
        } else if (i == 1) {
            this.f13501d = 5000L;
        } else if (i == 2 || i == 3) {
            this.f13501d = 10000000L;
        } else if (i == 4) {
            this.f13501d = 500000L;
        } else {
            throw new IllegalStateException();
        }
    }
}
