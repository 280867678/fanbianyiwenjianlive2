package com.google.android.exoplayer2;

import android.net.Uri;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.tencent.smtt.sdk.TbsListener;
import p013c.p017b.p018a.p019a.C0772N;
import p013c.p017b.p018a.p019a.C0776S;
import p013c.p017b.p018a.p019a.C0778a;

/* loaded from: classes.dex */
public abstract class Timeline implements Bundleable {

    /* renamed from: a */
    public static final Timeline f14324a = new Timeline() { // from class: com.google.android.exoplayer2.Timeline.1
        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27798a() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27794a(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Window mo27151a(int i, Window window, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo27793b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Period mo27152a(int i, Period period, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Object mo27797a(int i) {
            throw new IndexOutOfBoundsException();
        }
    };

    /* renamed from: b */
    public static final Bundleable.Creator<Timeline> f14325b = C0778a.f6561a;

    /* loaded from: classes.dex */
    public static final class Period implements Bundleable {

        /* renamed from: a */
        public static final Bundleable.Creator<Period> f14326a = C0776S.f6560a;
        @Nullable

        /* renamed from: b */
        public Object f14327b;
        @Nullable

        /* renamed from: c */
        public Object f14328c;

        /* renamed from: d */
        public int f14329d;

        /* renamed from: e */
        public long f14330e;

        /* renamed from: f */
        public long f14331f;

        /* renamed from: g */
        public boolean f14332g;

        /* renamed from: h */
        public AdPlaybackState f14333h = AdPlaybackState.f16885a;

        /* renamed from: b */
        public long m30072b(int i) {
            return this.f14333h.f16889e[i];
        }

        /* renamed from: c */
        public long m30069c() {
            return C2980C.m30773b(this.f14330e);
        }

        /* renamed from: d */
        public long m30067d() {
            return this.f14330e;
        }

        /* renamed from: e */
        public long m30065e() {
            return C2980C.m30773b(this.f14331f);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Period.class.equals(obj.getClass())) {
                return false;
            }
            Period period = (Period) obj;
            return Util.m25334a(this.f14327b, period.f14327b) && Util.m25334a(this.f14328c, period.f14328c) && this.f14329d == period.f14329d && this.f14330e == period.f14330e && this.f14331f == period.f14331f && this.f14332g == period.f14332g && Util.m25334a(this.f14333h, period.f14333h);
        }

        /* renamed from: f */
        public long m30064f() {
            return this.f14331f;
        }

        public int hashCode() {
            Object obj = this.f14327b;
            int i = 0;
            int hashCode = (TbsListener.ErrorCode.INCR_UPDATE_FAIL + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f14328c;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            long j = this.f14330e;
            long j2 = this.f14331f;
            return ((((((((((hashCode + i) * 31) + this.f14329d) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f14332g ? 1 : 0)) * 31) + this.f14333h.hashCode();
        }

        /* renamed from: a */
        public Period m30075a(@Nullable Object obj, @Nullable Object obj2, int i, long j, long j2) {
            return m30074a(obj, obj2, i, j, j2, AdPlaybackState.f16885a, false);
        }

        /* renamed from: b */
        public int m30071b(int i, int i2) {
            return this.f14333h.f16890f[i].m27953a(i2);
        }

        /* renamed from: c */
        public int m30068c(int i) {
            return this.f14333h.f16890f[i].m27954a();
        }

        /* renamed from: d */
        public boolean m30066d(int i) {
            return !this.f14333h.f16890f[i].m27950b();
        }

        /* renamed from: a */
        public Period m30074a(@Nullable Object obj, @Nullable Object obj2, int i, long j, long j2, AdPlaybackState adPlaybackState, boolean z) {
            this.f14327b = obj;
            this.f14328c = obj2;
            this.f14329d = i;
            this.f14330e = j;
            this.f14331f = j2;
            this.f14333h = adPlaybackState;
            this.f14332g = z;
            return this;
        }

        /* renamed from: b */
        public int m30070b(long j) {
            return this.f14333h.m27955b(j, this.f14330e);
        }

        /* renamed from: b */
        public long m30073b() {
            return this.f14333h.f16891g;
        }

        /* renamed from: a */
        public int m30080a() {
            return this.f14333h.f16888d;
        }

        /* renamed from: a */
        public int m30077a(long j) {
            return this.f14333h.m27958a(j, this.f14330e);
        }

        /* renamed from: a */
        public int m30079a(int i) {
            return this.f14333h.f16890f[i].f16894b;
        }

        /* renamed from: a */
        public long m30078a(int i, int i2) {
            AdPlaybackState.AdGroup adGroup = this.f14333h.f16890f[i];
            if (adGroup.f16894b != -1) {
                return adGroup.f16897e[i2];
            }
            return -9223372036854775807L;
        }
    }

    /* loaded from: classes.dex */
    private static final class RemotableTimeline extends Timeline {

        /* renamed from: c */
        public final ImmutableList<Window> f14334c;

        /* renamed from: d */
        public final ImmutableList<Period> f14335d;

        /* renamed from: e */
        public final int[] f14336e;

        /* renamed from: f */
        public final int[] f14337f;

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Window mo27151a(int i, Window window, long j) {
            Window window2 = this.f14334c.get(i);
            window.m30062a(window2.f14342e, window2.f14344g, window2.f14345h, window2.f14346i, window2.f14347j, window2.f14348k, window2.f14349l, window2.f14350m, window2.f14352o, window2.f14354q, window2.f14355r, window2.f14356s, window2.f14357t, window2.f14358u);
            window.f14353p = window2.f14353p;
            return window;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo27793b() {
            return this.f14334c.size();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo28204b(int i, int i2, boolean z) {
            if (i2 == 1) {
                return i;
            }
            if (i != mo28211a(z)) {
                return z ? this.f14336e[this.f14337f[i] - 1] : i - 1;
            }
            if (i2 == 2) {
                return mo28210b(z);
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo28205a(int i, int i2, boolean z) {
            if (i2 == 1) {
                return i;
            }
            if (i != mo28210b(z)) {
                return z ? this.f14336e[this.f14337f[i] + 1] : i + 1;
            }
            if (i2 == 2) {
                return mo28211a(z);
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo28210b(boolean z) {
            if (m30081c()) {
                return -1;
            }
            if (z) {
                return this.f14336e[mo27793b() - 1];
            }
            return mo27793b() - 1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo28211a(boolean z) {
            if (m30081c()) {
                return -1;
            }
            if (z) {
                return this.f14336e[0];
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27798a() {
            return this.f14335d.size();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Period mo27152a(int i, Period period, boolean z) {
            Period period2 = this.f14335d.get(i);
            period.m30074a(period2.f14327b, period2.f14328c, period2.f14329d, period2.f14330e, period2.f14331f, period2.f14333h, period2.f14332g);
            return period;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27794a(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Object mo27797a(int i) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: a */
    public abstract int mo27798a();

    /* renamed from: a */
    public int mo28205a(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == mo28210b(z)) {
                return mo28211a(z);
            } else {
                return i + 1;
            }
        } else if (i == mo28210b(z)) {
            return -1;
        } else {
            return i + 1;
        }
    }

    /* renamed from: a */
    public abstract int mo27794a(Object obj);

    /* renamed from: a */
    public abstract Period mo27152a(int i, Period period, boolean z);

    /* renamed from: a */
    public abstract Window mo27151a(int i, Window window, long j);

    /* renamed from: a */
    public abstract Object mo27797a(int i);

    /* renamed from: b */
    public abstract int mo27793b();

    /* renamed from: b */
    public int mo28204b(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == mo28211a(z)) {
                return mo28210b(z);
            } else {
                return i - 1;
            }
        } else if (i == mo28211a(z)) {
            return -1;
        } else {
            return i - 1;
        }
    }

    /* renamed from: c */
    public final boolean m30081c() {
        return mo27793b() == 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) obj;
        if (!(timeline.mo27793b() == mo27793b() && timeline.mo27798a() == mo27798a())) {
            return false;
        }
        Window window = new Window();
        Period period = new Period();
        Window window2 = new Window();
        Period period2 = new Period();
        for (int i = 0; i < mo27793b(); i++) {
            if (!m30086a(i, window).equals(timeline.m30086a(i, window2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < mo27798a(); i2++) {
            if (!mo27152a(i2, period, true).equals(timeline.mo27152a(i2, period2, true))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Window window = new Window();
        Period period = new Period();
        int b = TbsListener.ErrorCode.INCR_UPDATE_FAIL + mo27793b();
        for (int i = 0; i < mo27793b(); i++) {
            b = (b * 31) + m30086a(i, window).hashCode();
        }
        int a = (b * 31) + mo27798a();
        for (int i2 = 0; i2 < mo27798a(); i2++) {
            a = (a * 31) + mo27152a(i2, period, true).hashCode();
        }
        return a;
    }

    /* renamed from: a */
    public int mo28211a(boolean z) {
        return m30081c() ? -1 : 0;
    }

    /* renamed from: b */
    public int mo28210b(boolean z) {
        if (m30081c()) {
            return -1;
        }
        return mo27793b() - 1;
    }

    /* renamed from: a */
    public final Window m30086a(int i, Window window) {
        return mo27151a(i, window, 0L);
    }

    /* renamed from: b */
    public final boolean m30082b(int i, Period period, Window window, int i2, boolean z) {
        return m30087a(i, period, window, i2, z) == -1;
    }

    /* renamed from: a */
    public final int m30087a(int i, Period period, Window window, int i2, boolean z) {
        int i3 = m30088a(i, period).f14329d;
        if (m30086a(i3, window).f14357t != i) {
            return i + 1;
        }
        int a = mo28205a(i3, i2, z);
        if (a == -1) {
            return -1;
        }
        return m30086a(a, window).f14356s;
    }

    /* renamed from: a */
    public final Pair<Object, Long> m30085a(Window window, Period period, int i, long j) {
        Pair<Object, Long> a = m30084a(window, period, i, j, 0L);
        Assertions.m25717a(a);
        return a;
    }

    @Nullable
    /* renamed from: a */
    public final Pair<Object, Long> m30084a(Window window, Period period, int i, long j, long j2) {
        Assertions.m25718a(i, 0, mo27793b());
        mo27151a(i, window, j2);
        if (j == -9223372036854775807L) {
            j = window.m30060c();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = window.f14356s;
        m30088a(i2, period);
        while (i2 < window.f14357t && period.f14331f != j) {
            int i3 = i2 + 1;
            if (m30088a(i3, period).f14331f > j) {
                break;
            }
            i2 = i3;
        }
        mo27152a(i2, period, true);
        Object obj = period.f14328c;
        Assertions.m25717a(obj);
        return Pair.create(obj, Long.valueOf(j - period.f14331f));
    }

    /* loaded from: classes.dex */
    public static final class Window implements Bundleable {

        /* renamed from: a */
        public static final Object f14338a = new Object();

        /* renamed from: b */
        public static final Object f14339b = new Object();

        /* renamed from: c */
        public static final MediaItem f14340c = new MediaItem.Builder().m30443b("com.google.android.exoplayer2.Timeline").m30444b(Uri.EMPTY).m30457a();

        /* renamed from: d */
        public static final Bundleable.Creator<Window> f14341d = C0772N.f6556a;
        @Nullable
        @Deprecated

        /* renamed from: f */
        public Object f14343f;
        @Nullable

        /* renamed from: h */
        public Object f14345h;

        /* renamed from: i */
        public long f14346i;

        /* renamed from: j */
        public long f14347j;

        /* renamed from: k */
        public long f14348k;

        /* renamed from: l */
        public boolean f14349l;

        /* renamed from: m */
        public boolean f14350m;
        @Deprecated

        /* renamed from: n */
        public boolean f14351n;
        @Nullable

        /* renamed from: o */
        public MediaItem.LiveConfiguration f14352o;

        /* renamed from: p */
        public boolean f14353p;

        /* renamed from: q */
        public long f14354q;

        /* renamed from: r */
        public long f14355r;

        /* renamed from: s */
        public int f14356s;

        /* renamed from: t */
        public int f14357t;

        /* renamed from: u */
        public long f14358u;

        /* renamed from: e */
        public Object f14342e = f14338a;

        /* renamed from: g */
        public MediaItem f14344g = f14340c;

        /* renamed from: a */
        public Window m30062a(Object obj, @Nullable MediaItem mediaItem, @Nullable Object obj2, long j, long j2, long j3, boolean z, boolean z2, @Nullable MediaItem.LiveConfiguration liveConfiguration, long j4, long j5, int i, int i2, long j6) {
            MediaItem.PlaybackProperties playbackProperties;
            this.f14342e = obj;
            this.f14344g = mediaItem != null ? mediaItem : f14340c;
            this.f14343f = (mediaItem == null || (playbackProperties = mediaItem.f13987c) == null) ? null : playbackProperties.f14049h;
            this.f14345h = obj2;
            this.f14346i = j;
            this.f14347j = j2;
            this.f14348k = j3;
            this.f14349l = z;
            this.f14350m = z2;
            this.f14351n = liveConfiguration != null;
            this.f14352o = liveConfiguration;
            this.f14354q = j4;
            this.f14355r = j5;
            this.f14356s = i;
            this.f14357t = i2;
            this.f14358u = j6;
            this.f14353p = false;
            return this;
        }

        /* renamed from: b */
        public long m30061b() {
            return C2980C.m30773b(this.f14354q);
        }

        /* renamed from: c */
        public long m30060c() {
            return this.f14354q;
        }

        /* renamed from: d */
        public long m30059d() {
            return C2980C.m30773b(this.f14355r);
        }

        /* renamed from: e */
        public long m30058e() {
            return this.f14358u;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Window.class.equals(obj.getClass())) {
                return false;
            }
            Window window = (Window) obj;
            return Util.m25334a(this.f14342e, window.f14342e) && Util.m25334a(this.f14344g, window.f14344g) && Util.m25334a(this.f14345h, window.f14345h) && Util.m25334a(this.f14352o, window.f14352o) && this.f14346i == window.f14346i && this.f14347j == window.f14347j && this.f14348k == window.f14348k && this.f14349l == window.f14349l && this.f14350m == window.f14350m && this.f14353p == window.f14353p && this.f14354q == window.f14354q && this.f14355r == window.f14355r && this.f14356s == window.f14356s && this.f14357t == window.f14357t && this.f14358u == window.f14358u;
        }

        /* renamed from: f */
        public boolean m30057f() {
            Assertions.m25710b(this.f14351n == (this.f14352o != null));
            return this.f14352o != null;
        }

        public int hashCode() {
            int hashCode = (((TbsListener.ErrorCode.INCR_UPDATE_FAIL + this.f14342e.hashCode()) * 31) + this.f14344g.hashCode()) * 31;
            Object obj = this.f14345h;
            int i = 0;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.LiveConfiguration liveConfiguration = this.f14352o;
            if (liveConfiguration != null) {
                i = liveConfiguration.hashCode();
            }
            long j = this.f14346i;
            long j2 = this.f14347j;
            long j3 = this.f14348k;
            long j4 = this.f14354q;
            long j5 = this.f14355r;
            long j6 = this.f14358u;
            return ((((((((((((((((((((((hashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f14349l ? 1 : 0)) * 31) + (this.f14350m ? 1 : 0)) * 31) + (this.f14353p ? 1 : 0)) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.f14356s) * 31) + this.f14357t) * 31) + ((int) (j6 ^ (j6 >>> 32)));
        }

        /* renamed from: a */
        public long m30063a() {
            return Util.m25360a(this.f14348k);
        }
    }

    /* renamed from: a */
    public Period mo30083a(Object obj, Period period) {
        return mo27152a(mo27794a(obj), period, true);
    }

    /* renamed from: a */
    public final Period m30088a(int i, Period period) {
        return mo27152a(i, period, false);
    }
}
