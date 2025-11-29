package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.C6787k;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* renamed from: com.google.android.exoplayer2.f */
/* loaded from: classes4.dex */
public class C6236f implements AbstractC6301o {

    /* renamed from: a */
    public static final int f19299a = 15000;

    /* renamed from: b */
    public static final int f19300b = 50000;

    /* renamed from: c */
    public static final int f19301c = 2500;

    /* renamed from: d */
    public static final int f19302d = 5000;

    /* renamed from: e */
    public static final int f19303e = -1;

    /* renamed from: f */
    public static final boolean f19304f = true;

    /* renamed from: g */
    private final C6787k f19305g;

    /* renamed from: h */
    private final long f19306h;

    /* renamed from: i */
    private final long f19307i;

    /* renamed from: j */
    private final long f19308j;

    /* renamed from: k */
    private final long f19309k;

    /* renamed from: l */
    private final int f19310l;

    /* renamed from: m */
    private final boolean f19311m;

    /* renamed from: n */
    private final PriorityTaskManager f19312n;

    /* renamed from: o */
    private int f19313o;

    /* renamed from: p */
    private boolean f19314p;

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: e */
    public long mo49843e() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: f */
    public boolean mo49842f() {
        return false;
    }

    /* renamed from: com.google.android.exoplayer2.f$a */
    /* loaded from: classes4.dex */
    public static final class C6237a {

        /* renamed from: a */
        private C6787k f19315a = null;

        /* renamed from: b */
        private int f19316b = 15000;

        /* renamed from: c */
        private int f19317c = C6236f.f19300b;

        /* renamed from: d */
        private int f19318d = 2500;

        /* renamed from: e */
        private int f19319e = 5000;

        /* renamed from: f */
        private int f19320f = -1;

        /* renamed from: g */
        private boolean f19321g = true;

        /* renamed from: h */
        private PriorityTaskManager f19322h = null;

        /* renamed from: a */
        public C6237a m50144a(C6787k kVar) {
            this.f19315a = kVar;
            return this;
        }

        /* renamed from: a */
        public C6237a m50145a(int i, int i2, int i3, int i4) {
            this.f19316b = i;
            this.f19317c = i2;
            this.f19318d = i3;
            this.f19319e = i4;
            return this;
        }

        /* renamed from: a */
        public C6237a m50146a(int i) {
            this.f19320f = i;
            return this;
        }

        /* renamed from: a */
        public C6237a m50142a(boolean z) {
            this.f19321g = z;
            return this;
        }

        /* renamed from: a */
        public C6237a m50143a(PriorityTaskManager priorityTaskManager) {
            this.f19322h = priorityTaskManager;
            return this;
        }

        /* renamed from: a */
        public C6236f m50147a() {
            if (this.f19315a == null) {
                this.f19315a = new C6787k(true, 65536);
            }
            return new C6236f(this.f19315a, this.f19316b, this.f19317c, this.f19318d, this.f19319e, this.f19320f, this.f19321g, this.f19322h);
        }
    }

    public C6236f() {
        this(new C6787k(true, 65536));
    }

    @Deprecated
    public C6236f(C6787k kVar) {
        this(kVar, 15000, f19300b, 2500, 5000, -1, true);
    }

    @Deprecated
    public C6236f(C6787k kVar, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(kVar, i, i2, i3, i4, i5, z, null);
    }

    @Deprecated
    public C6236f(C6787k kVar, int i, int i2, int i3, int i4, int i5, boolean z, PriorityTaskManager priorityTaskManager) {
        m50150a(i3, 0, "bufferForPlaybackMs", "0");
        m50150a(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m50150a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m50150a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m50150a(i2, i, "maxBufferMs", "minBufferMs");
        this.f19305g = kVar;
        this.f19306h = i * 1000;
        this.f19307i = i2 * 1000;
        this.f19308j = i3 * 1000;
        this.f19309k = i4 * 1000;
        this.f19310l = i5;
        this.f19311m = z;
        this.f19312n = priorityTaskManager;
    }

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: a */
    public void mo49850a() {
        m50149a(false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: a */
    public void mo49847a(AbstractC6884z[] zVarArr, TrackGroupArray trackGroupArray, C6689g gVar) {
        int i = this.f19310l;
        if (i == -1) {
            i = m50148a(zVarArr, gVar);
        }
        this.f19313o = i;
        this.f19305g.m47900a(this.f19313o);
    }

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: b */
    public void mo49846b() {
        m50149a(true);
    }

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: c */
    public void mo49845c() {
        m50149a(true);
    }

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: d */
    public AbstractC6750b mo49844d() {
        return this.f19305g;
    }

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: a */
    public boolean mo49849a(long j, float f) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.f19305g.mo47896c() >= this.f19313o;
        boolean z4 = this.f19314p;
        long j2 = this.f19306h;
        if (f > 1.0f) {
            j2 = Math.min(C6812ad.m47796a(j2, f), this.f19307i);
        }
        if (j < j2) {
            if (!this.f19311m && z3) {
                z2 = false;
            }
            this.f19314p = z2;
        } else if (j > this.f19307i || z3) {
            this.f19314p = false;
        }
        PriorityTaskManager priorityTaskManager = this.f19312n;
        if (!(priorityTaskManager == null || (z = this.f19314p) == z4)) {
            if (z) {
                priorityTaskManager.m47835a(0);
            } else {
                priorityTaskManager.m47831e(0);
            }
        }
        return this.f19314p;
    }

    @Override // com.google.android.exoplayer2.AbstractC6301o
    /* renamed from: a */
    public boolean mo49848a(long j, float f, boolean z) {
        long b = C6812ad.m47756b(j, f);
        long j2 = z ? this.f19309k : this.f19308j;
        return j2 <= 0 || b >= j2 || (!this.f19311m && this.f19305g.mo47896c() >= this.f19313o);
    }

    /* renamed from: a */
    protected int m50148a(AbstractC6884z[] zVarArr, C6689g gVar) {
        int i = 0;
        for (int i2 = 0; i2 < zVarArr.length; i2++) {
            if (gVar.m48320a(i2) != null) {
                i += C6812ad.m47730h(zVarArr[i2].mo47358a());
            }
        }
        return i;
    }

    /* renamed from: a */
    private void m50149a(boolean z) {
        this.f19313o = 0;
        PriorityTaskManager priorityTaskManager = this.f19312n;
        if (priorityTaskManager != null && this.f19314p) {
            priorityTaskManager.m47831e(0);
        }
        this.f19314p = false;
        if (z) {
            this.f19305g.m47894e();
        }
    }

    /* renamed from: a */
    private static void m50150a(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        C6808a.m47823a(z, str + " cannot be less than " + str2);
    }
}
