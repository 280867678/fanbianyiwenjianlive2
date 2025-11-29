package e.j.a.a.i0;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;

/* compiled from: AudioTimestampPoller.java */
/* loaded from: classes.dex */
public final class m {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final a f8991a;

    /* renamed from: b  reason: collision with root package name */
    public int f8992b;

    /* renamed from: c  reason: collision with root package name */
    public long f8993c;

    /* renamed from: d  reason: collision with root package name */
    public long f8994d;

    /* renamed from: e  reason: collision with root package name */
    public long f8995e;

    /* renamed from: f  reason: collision with root package name */
    public long f8996f;

    /* compiled from: AudioTimestampPoller.java */
    @TargetApi(19)
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final AudioTrack f8997a;

        /* renamed from: b  reason: collision with root package name */
        public final AudioTimestamp f8998b = new AudioTimestamp();

        /* renamed from: c  reason: collision with root package name */
        public long f8999c;

        /* renamed from: d  reason: collision with root package name */
        public long f9000d;

        /* renamed from: e  reason: collision with root package name */
        public long f9001e;

        public a(AudioTrack audioTrack) {
            this.f8997a = audioTrack;
        }

        public long a() {
            return this.f9001e;
        }

        public long b() {
            return this.f8998b.nanoTime / 1000;
        }

        public boolean c() {
            boolean timestamp = this.f8997a.getTimestamp(this.f8998b);
            if (timestamp) {
                long j = this.f8998b.framePosition;
                if (this.f9000d > j) {
                    this.f8999c++;
                }
                this.f9000d = j;
                this.f9001e = j + (this.f8999c << 32);
            }
            return timestamp;
        }
    }

    public m(AudioTrack audioTrack) {
        if (i0.f10860a >= 19) {
            this.f8991a = new a(audioTrack);
            g();
            return;
        }
        this.f8991a = null;
        a(3);
    }

    public boolean a(long j) {
        a aVar = this.f8991a;
        if (aVar == null || j - this.f8995e < this.f8994d) {
            return false;
        }
        this.f8995e = j;
        boolean c2 = aVar.c();
        int i2 = this.f8992b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            return c2;
                        }
                        throw new IllegalStateException();
                    } else if (!c2) {
                        return c2;
                    } else {
                        g();
                        return c2;
                    }
                } else if (c2) {
                    return c2;
                } else {
                    g();
                    return c2;
                }
            } else if (!c2) {
                g();
                return c2;
            } else if (this.f8991a.a() <= this.f8996f) {
                return c2;
            } else {
                a(2);
                return c2;
            }
        } else if (c2) {
            if (this.f8991a.b() < this.f8993c) {
                return false;
            }
            this.f8996f = this.f8991a.a();
            a(1);
            return c2;
        } else if (j - this.f8993c <= 500000) {
            return c2;
        } else {
            a(3);
            return c2;
        }
    }

    public long b() {
        a aVar = this.f8991a;
        if (aVar != null) {
            return aVar.a();
        }
        return -1L;
    }

    public long c() {
        a aVar = this.f8991a;
        if (aVar != null) {
            return aVar.b();
        }
        return -9223372036854775807L;
    }

    public boolean d() {
        int i2 = this.f8992b;
        return i2 == 1 || i2 == 2;
    }

    public boolean e() {
        return this.f8992b == 2;
    }

    public void f() {
        a(4);
    }

    public void g() {
        if (this.f8991a != null) {
            a(0);
        }
    }

    public void a() {
        if (this.f8992b == 4) {
            g();
        }
    }

    public final void a(int i2) {
        this.f8992b = i2;
        if (i2 == 0) {
            this.f8995e = 0L;
            this.f8996f = -1L;
            this.f8993c = System.nanoTime() / 1000;
            this.f8994d = 5000L;
        } else if (i2 == 1) {
            this.f8994d = 5000L;
        } else if (i2 == 2 || i2 == 3) {
            this.f8994d = 10000000L;
        } else if (i2 == 4) {
            this.f8994d = 500000L;
        } else {
            throw new IllegalStateException();
        }
    }
}
