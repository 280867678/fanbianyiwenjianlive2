package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* renamed from: com.google.android.exoplayer2.f */
/* loaded from: classes.dex */
public class DefaultLoadControl implements LoadControl {

    /* renamed from: a */
    public static final int f15155a = 15000;

    /* renamed from: b */
    public static final int f15156b = 50000;

    /* renamed from: c */
    public static final int f15157c = 2500;

    /* renamed from: d */
    public static final int f15158d = 5000;

    /* renamed from: e */
    public static final int f15159e = -1;

    /* renamed from: f */
    public static final boolean f15160f = true;

    /* renamed from: g */
    private final DefaultAllocator f15161g;

    /* renamed from: h */
    private final long f15162h;

    /* renamed from: i */
    private final long f15163i;

    /* renamed from: j */
    private final long f15164j;

    /* renamed from: k */
    private final long f15165k;

    /* renamed from: l */
    private final int f15166l;

    /* renamed from: m */
    private final boolean f15167m;

    /* renamed from: n */
    private final PriorityTaskManager f15168n;

    /* renamed from: o */
    private int f15169o;

    /* renamed from: p */
    private boolean f15170p;

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: e */
    public long mo22442e() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: f */
    public boolean mo22441f() {
        return false;
    }

    /* compiled from: DefaultLoadControl.java */
    /* renamed from: com.google.android.exoplayer2.f$a */
    /* loaded from: classes.dex */
    public static final class C2202a {

        /* renamed from: a */
        private DefaultAllocator f15171a = null;

        /* renamed from: b */
        private int f15172b = 15000;

        /* renamed from: c */
        private int f15173c = DefaultLoadControl.f15156b;

        /* renamed from: d */
        private int f15174d = DefaultLoadControl.f15157c;

        /* renamed from: e */
        private int f15175e = 5000;

        /* renamed from: f */
        private int f15176f = -1;

        /* renamed from: g */
        private boolean f15177g = true;

        /* renamed from: h */
        private PriorityTaskManager f15178h = null;

        /* renamed from: a */
        public C2202a m22779a(DefaultAllocator jVar) {
            this.f15171a = jVar;
            return this;
        }

        /* renamed from: a */
        public C2202a m22780a(int i, int i2, int i3, int i4) {
            this.f15172b = i;
            this.f15173c = i2;
            this.f15174d = i3;
            this.f15175e = i4;
            return this;
        }

        /* renamed from: a */
        public C2202a m22781a(int i) {
            this.f15176f = i;
            return this;
        }

        /* renamed from: a */
        public C2202a m22777a(boolean z) {
            this.f15177g = z;
            return this;
        }

        /* renamed from: a */
        public C2202a m22778a(PriorityTaskManager priorityTaskManager) {
            this.f15178h = priorityTaskManager;
            return this;
        }

        /* renamed from: a */
        public DefaultLoadControl m22782a() {
            if (this.f15171a == null) {
                this.f15171a = new DefaultAllocator(true, 65536);
            }
            return new DefaultLoadControl(this.f15171a, this.f15172b, this.f15173c, this.f15174d, this.f15175e, this.f15176f, this.f15177g, this.f15178h);
        }
    }

    public DefaultLoadControl() {
        this(new DefaultAllocator(true, 65536));
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator jVar) {
        this(jVar, 15000, f15156b, f15157c, 5000, -1, true);
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator jVar, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(jVar, i, i2, i3, i4, i5, z, null);
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator jVar, int i, int i2, int i3, int i4, int i5, boolean z, PriorityTaskManager priorityTaskManager) {
        m22785a(i3, 0, "bufferForPlaybackMs", "0");
        m22785a(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m22785a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m22785a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m22785a(i2, i, "maxBufferMs", "minBufferMs");
        this.f15161g = jVar;
        this.f15162h = i * 1000;
        this.f15163i = i2 * 1000;
        this.f15164j = i3 * 1000;
        this.f15165k = i4 * 1000;
        this.f15166l = i5;
        this.f15167m = z;
        this.f15168n = priorityTaskManager;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public void mo22449a() {
        m22784a(false);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public void mo22446a(Renderer[] rendererArr, TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        int i = this.f15166l;
        if (i == -1) {
            i = m22783a(rendererArr, gVar);
        }
        this.f15169o = i;
        this.f15161g.m20473a(this.f15169o);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: b */
    public void mo22445b() {
        m22784a(true);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: c */
    public void mo22444c() {
        m22784a(true);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: d */
    public Allocator mo22443d() {
        return this.f15161g;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public boolean mo22448a(long j, float f) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.f15161g.mo20469c() >= this.f15169o;
        boolean z4 = this.f15170p;
        long j2 = this.f15162h;
        if (f > 1.0f) {
            j2 = Math.min(C2493ab.m20388a(j2, f), this.f15163i);
        }
        if (j < j2) {
            if (!this.f15167m && z3) {
                z2 = false;
            }
            this.f15170p = z2;
        } else if (j > this.f15163i || z3) {
            this.f15170p = false;
        }
        PriorityTaskManager priorityTaskManager = this.f15168n;
        if (!(priorityTaskManager == null || (z = this.f15170p) == z4)) {
            if (z) {
                priorityTaskManager.m20415a(0);
            } else {
                priorityTaskManager.m20411e(0);
            }
        }
        return this.f15170p;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public boolean mo22447a(long j, float f, boolean z) {
        long b = C2493ab.m20348b(j, f);
        long j2 = z ? this.f15165k : this.f15164j;
        return j2 <= 0 || b >= j2 || (!this.f15167m && this.f15161g.mo20469c() >= this.f15169o);
    }

    /* renamed from: a */
    protected int m22783a(Renderer[] rendererArr, TrackSelectionArray gVar) {
        int i = 0;
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            if (gVar.m20896a(i2) != null) {
                i += C2493ab.m20322h(rendererArr[i2].mo19997a());
            }
        }
        return i;
    }

    /* renamed from: a */
    private void m22784a(boolean z) {
        this.f15169o = 0;
        PriorityTaskManager priorityTaskManager = this.f15168n;
        if (priorityTaskManager != null && this.f15170p) {
            priorityTaskManager.m20411e(0);
        }
        this.f15170p = false;
        if (z) {
            this.f15161g.m20467e();
        }
    }

    /* renamed from: a */
    private static void m22785a(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        Assertions.m20401a(z, str + " cannot be less than " + str2);
    }
}
