package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Longs;

/* loaded from: classes.dex */
public final class DefaultLivePlaybackSpeedControl implements LivePlaybackSpeedControl {

    /* renamed from: a */
    public final float f13736a;

    /* renamed from: b */
    public final float f13737b;

    /* renamed from: c */
    public final long f13738c;

    /* renamed from: d */
    public final float f13739d;

    /* renamed from: e */
    public final long f13740e;

    /* renamed from: f */
    public final long f13741f;

    /* renamed from: g */
    public final float f13742g;

    /* renamed from: h */
    public long f13743h;

    /* renamed from: i */
    public long f13744i;

    /* renamed from: j */
    public long f13745j;

    /* renamed from: k */
    public long f13746k;

    /* renamed from: l */
    public long f13747l;

    /* renamed from: m */
    public long f13748m;

    /* renamed from: n */
    public float f13749n;

    /* renamed from: o */
    public float f13750o;

    /* renamed from: p */
    public float f13751p;

    /* renamed from: q */
    public long f13752q;

    /* renamed from: r */
    public long f13753r;

    /* renamed from: s */
    public long f13754s;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public float f13755a = 0.97f;

        /* renamed from: b */
        public float f13756b = 1.03f;

        /* renamed from: c */
        public long f13757c = 1000;

        /* renamed from: d */
        public float f13758d = 1.0E-7f;

        /* renamed from: e */
        public long f13759e = C2980C.m30775a(20L);

        /* renamed from: f */
        public long f13760f = C2980C.m30775a(500L);

        /* renamed from: g */
        public float f13761g = 0.999f;

        /* renamed from: a */
        public DefaultLivePlaybackSpeedControl m30750a() {
            return new DefaultLivePlaybackSpeedControl(this.f13755a, this.f13756b, this.f13757c, this.f13758d, this.f13759e, this.f13760f, this.f13761g);
        }
    }

    /* renamed from: a */
    public static long m30754a(long j, long j2, float f) {
        return (((float) j) * f) + ((1.0f - f) * ((float) j2));
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* renamed from: a */
    public void mo30469a(MediaItem.LiveConfiguration liveConfiguration) {
        this.f13743h = C2980C.m30775a(liveConfiguration.f14037c);
        this.f13746k = C2980C.m30775a(liveConfiguration.f14038d);
        this.f13747l = C2980C.m30775a(liveConfiguration.f14039e);
        float f = liveConfiguration.f14040f;
        if (f == -3.4028235E38f) {
            f = this.f13736a;
        }
        this.f13750o = f;
        float f2 = liveConfiguration.f14041g;
        if (f2 == -3.4028235E38f) {
            f2 = this.f13737b;
        }
        this.f13749n = f2;
        m30751c();
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* renamed from: b */
    public void mo30468b() {
        long j = this.f13748m;
        if (j != -9223372036854775807L) {
            this.f13748m = j + this.f13741f;
            long j2 = this.f13747l;
            if (j2 != -9223372036854775807L && this.f13748m > j2) {
                this.f13748m = j2;
            }
            this.f13752q = -9223372036854775807L;
        }
    }

    /* renamed from: c */
    public final void m30751c() {
        long j = this.f13743h;
        if (j != -9223372036854775807L) {
            long j2 = this.f13744i;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.f13746k;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j4 = this.f13747l;
            if (j4 != -9223372036854775807L && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f13745j != j) {
            this.f13745j = j;
            this.f13748m = j;
            this.f13753r = -9223372036854775807L;
            this.f13754s = -9223372036854775807L;
            this.f13752q = -9223372036854775807L;
        }
    }

    public DefaultLivePlaybackSpeedControl(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.f13736a = f;
        this.f13737b = f2;
        this.f13738c = j;
        this.f13739d = f3;
        this.f13740e = j2;
        this.f13741f = j3;
        this.f13742g = f4;
        this.f13743h = -9223372036854775807L;
        this.f13744i = -9223372036854775807L;
        this.f13746k = -9223372036854775807L;
        this.f13747l = -9223372036854775807L;
        this.f13750o = f;
        this.f13749n = f2;
        this.f13751p = 1.0f;
        this.f13752q = -9223372036854775807L;
        this.f13745j = -9223372036854775807L;
        this.f13748m = -9223372036854775807L;
        this.f13753r = -9223372036854775807L;
        this.f13754s = -9223372036854775807L;
    }

    /* renamed from: b */
    public final void m30752b(long j, long j2) {
        long j3 = j - j2;
        long j4 = this.f13753r;
        if (j4 == -9223372036854775807L) {
            this.f13753r = j3;
            this.f13754s = 0L;
            return;
        }
        this.f13753r = Math.max(j3, m30754a(j4, j3, this.f13742g));
        this.f13754s = m30754a(this.f13754s, Math.abs(j3 - this.f13753r), this.f13742g);
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* renamed from: a */
    public void mo30471a(long j) {
        this.f13744i = j;
        m30751c();
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* renamed from: a */
    public float mo30470a(long j, long j2) {
        if (this.f13743h == -9223372036854775807L) {
            return 1.0f;
        }
        m30752b(j, j2);
        if (this.f13752q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f13752q < this.f13738c) {
            return this.f13751p;
        }
        this.f13752q = SystemClock.elapsedRealtime();
        m30753b(j);
        long j3 = j - this.f13748m;
        if (Math.abs(j3) < this.f13740e) {
            this.f13751p = 1.0f;
        } else {
            this.f13751p = Util.m25364a((this.f13739d * ((float) j3)) + 1.0f, this.f13750o, this.f13749n);
        }
        return this.f13751p;
    }

    /* renamed from: b */
    public final void m30753b(long j) {
        long j2 = this.f13753r + (this.f13754s * 3);
        if (this.f13748m > j2) {
            float a = (float) C2980C.m30775a(this.f13738c);
            this.f13748m = Longs.m17112a(j2, this.f13745j, this.f13748m - (((this.f13751p - 1.0f) * a) + ((this.f13749n - 1.0f) * a)));
            return;
        }
        this.f13748m = Util.m25302b(j - (Math.max(0.0f, this.f13751p - 1.0f) / this.f13739d), this.f13748m, j2);
        long j3 = this.f13747l;
        if (j3 != -9223372036854775807L && this.f13748m > j3) {
            this.f13748m = j3;
        }
    }

    @Override // com.google.android.exoplayer2.LivePlaybackSpeedControl
    /* renamed from: a */
    public long mo30472a() {
        return this.f13748m;
    }
}
