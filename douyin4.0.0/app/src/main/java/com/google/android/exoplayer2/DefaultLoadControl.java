package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* renamed from: com.google.android.exoplayer2.f */
/* loaded from: classes.dex */
public class DefaultLoadControl implements LoadControl {

    /* renamed from: a */
    public static final int f17181a = 15000;

    /* renamed from: b */
    public static final int f17182b = 50000;

    /* renamed from: c */
    public static final int f17183c = 2500;

    /* renamed from: d */
    public static final int f17184d = 5000;

    /* renamed from: e */
    public static final int f17185e = -1;

    /* renamed from: f */
    public static final boolean f17186f = true;

    /* renamed from: g */
    private final DefaultAllocator f17187g;

    /* renamed from: h */
    private final long f17188h;

    /* renamed from: i */
    private final long f17189i;

    /* renamed from: j */
    private final long f17190j;

    /* renamed from: k */
    private final long f17191k;

    /* renamed from: l */
    private final int f17192l;

    /* renamed from: m */
    private final boolean f17193m;

    /* renamed from: n */
    private final PriorityTaskManager f17194n;

    /* renamed from: o */
    private int f17195o;

    /* renamed from: p */
    private boolean f17196p;

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: e */
    public long mo25027e() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: f */
    public boolean mo25026f() {
        return false;
    }

    /* compiled from: DefaultLoadControl.java */
    /* renamed from: com.google.android.exoplayer2.f$a */
    /* loaded from: classes.dex */
    public static final class C2564a {

        /* renamed from: a */
        private DefaultAllocator f17197a = null;

        /* renamed from: b */
        private int f17198b = 15000;

        /* renamed from: c */
        private int f17199c = DefaultLoadControl.f17182b;

        /* renamed from: d */
        private int f17200d = DefaultLoadControl.f17183c;

        /* renamed from: e */
        private int f17201e = 5000;

        /* renamed from: f */
        private int f17202f = -1;

        /* renamed from: g */
        private boolean f17203g = true;

        /* renamed from: h */
        private PriorityTaskManager f17204h = null;

        /* renamed from: a */
        public C2564a m25364a(DefaultAllocator jVar) {
            this.f17197a = jVar;
            return this;
        }

        /* renamed from: a */
        public C2564a m25365a(int i, int i2, int i3, int i4) {
            this.f17198b = i;
            this.f17199c = i2;
            this.f17200d = i3;
            this.f17201e = i4;
            return this;
        }

        /* renamed from: a */
        public C2564a m25366a(int i) {
            this.f17202f = i;
            return this;
        }

        /* renamed from: a */
        public C2564a m25362a(boolean z) {
            this.f17203g = z;
            return this;
        }

        /* renamed from: a */
        public C2564a m25363a(PriorityTaskManager priorityTaskManager) {
            this.f17204h = priorityTaskManager;
            return this;
        }

        /* renamed from: a */
        public DefaultLoadControl m25367a() {
            if (this.f17197a == null) {
                this.f17197a = new DefaultAllocator(true, 65536);
            }
            return new DefaultLoadControl(this.f17197a, this.f17198b, this.f17199c, this.f17200d, this.f17201e, this.f17202f, this.f17203g, this.f17204h);
        }
    }

    public DefaultLoadControl() {
        this(new DefaultAllocator(true, 65536));
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator jVar) {
        this(jVar, 15000, f17182b, f17183c, 5000, -1, true);
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator jVar, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(jVar, i, i2, i3, i4, i5, z, null);
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator jVar, int i, int i2, int i3, int i4, int i5, boolean z, PriorityTaskManager priorityTaskManager) {
        m25370a(i3, 0, "bufferForPlaybackMs", "0");
        m25370a(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m25370a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m25370a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m25370a(i2, i, "maxBufferMs", "minBufferMs");
        this.f17187g = jVar;
        this.f17188h = i * 1000;
        this.f17189i = i2 * 1000;
        this.f17190j = i3 * 1000;
        this.f17191k = i4 * 1000;
        this.f17192l = i5;
        this.f17193m = z;
        this.f17194n = priorityTaskManager;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public void mo25034a() {
        m25369a(false);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public void mo25031a(Renderer[] rendererArr, TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        int i = this.f17192l;
        if (i == -1) {
            i = m25368a(rendererArr, gVar);
        }
        this.f17195o = i;
        this.f17187g.m23058a(this.f17195o);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: b */
    public void mo25030b() {
        m25369a(true);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: c */
    public void mo25029c() {
        m25369a(true);
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: d */
    public Allocator mo25028d() {
        return this.f17187g;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public boolean mo25033a(long j, float f) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.f17187g.mo23054c() >= this.f17195o;
        boolean z4 = this.f17196p;
        long j2 = this.f17188h;
        if (f > 1.0f) {
            j2 = Math.min(C2855ab.m22973a(j2, f), this.f17189i);
        }
        if (j < j2) {
            if (!this.f17193m && z3) {
                z2 = false;
            }
            this.f17196p = z2;
        } else if (j > this.f17189i || z3) {
            this.f17196p = false;
        }
        PriorityTaskManager priorityTaskManager = this.f17194n;
        if (!(priorityTaskManager == null || (z = this.f17196p) == z4)) {
            if (z) {
                priorityTaskManager.m23000a(0);
            } else {
                priorityTaskManager.m22996e(0);
            }
        }
        return this.f17196p;
    }

    @Override // com.google.android.exoplayer2.LoadControl
    /* renamed from: a */
    public boolean mo25032a(long j, float f, boolean z) {
        long b = C2855ab.m22933b(j, f);
        long j2 = z ? this.f17191k : this.f17190j;
        return j2 <= 0 || b >= j2 || (!this.f17193m && this.f17187g.mo23054c() >= this.f17195o);
    }

    /* renamed from: a */
    protected int m25368a(Renderer[] rendererArr, TrackSelectionArray gVar) {
        int i = 0;
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            if (gVar.m23481a(i2) != null) {
                i += C2855ab.m22907h(rendererArr[i2].mo22582a());
            }
        }
        return i;
    }

    /* renamed from: a */
    private void m25369a(boolean z) {
        this.f17195o = 0;
        PriorityTaskManager priorityTaskManager = this.f17194n;
        if (priorityTaskManager != null && this.f17196p) {
            priorityTaskManager.m22996e(0);
        }
        this.f17196p = false;
        if (z) {
            this.f17187g.m23052e();
        }
    }

    /* renamed from: a */
    private static void m25370a(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        Assertions.m22986a(z, str + " cannot be less than " + str2);
    }
}
