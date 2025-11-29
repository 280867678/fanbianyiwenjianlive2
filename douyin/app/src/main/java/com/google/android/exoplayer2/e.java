package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.g;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.b0;

/* compiled from: DefaultLoadControl.java */
/* loaded from: classes.dex */
public class e implements m {
    public static final int k = 15000;
    public static final int l = 50000;
    public static final int m = 2500;
    public static final int n = 5000;
    public static final int o = -1;
    public static final boolean p = true;

    /* renamed from: a  reason: collision with root package name */
    private final j f4611a;

    /* renamed from: b  reason: collision with root package name */
    private final long f4612b;

    /* renamed from: c  reason: collision with root package name */
    private final long f4613c;

    /* renamed from: d  reason: collision with root package name */
    private final long f4614d;
    private final long e;
    private final int f;
    private final boolean g;
    private final PriorityTaskManager h;
    private int i;
    private boolean j;

    /* compiled from: DefaultLoadControl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private j f4615a = null;

        /* renamed from: b  reason: collision with root package name */
        private int f4616b = 15000;

        /* renamed from: c  reason: collision with root package name */
        private int f4617c = e.l;

        /* renamed from: d  reason: collision with root package name */
        private int f4618d = e.m;
        private int e = 5000;
        private int f = -1;
        private boolean g = true;
        private PriorityTaskManager h = null;

        public a a(j jVar) {
            this.f4615a = jVar;
            return this;
        }

        public a a(int i, int i2, int i3, int i4) {
            this.f4616b = i;
            this.f4617c = i2;
            this.f4618d = i3;
            this.e = i4;
            return this;
        }

        public a a(int i) {
            this.f = i;
            return this;
        }

        public a a(boolean z) {
            this.g = z;
            return this;
        }

        public a a(PriorityTaskManager priorityTaskManager) {
            this.h = priorityTaskManager;
            return this;
        }

        public e a() {
            if (this.f4615a == null) {
                this.f4615a = new j(true, 65536);
            }
            return new e(this.f4615a, this.f4616b, this.f4617c, this.f4618d, this.e, this.f, this.g, this.h);
        }
    }

    public e() {
        this(new j(true, 65536));
    }

    @Override // com.google.android.exoplayer2.m
    public void a() {
        a(false);
    }

    @Override // com.google.android.exoplayer2.m
    public boolean b() {
        return false;
    }

    @Override // com.google.android.exoplayer2.m
    public long c() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.m
    public void d() {
        a(true);
    }

    @Override // com.google.android.exoplayer2.m
    public b e() {
        return this.f4611a;
    }

    @Override // com.google.android.exoplayer2.m
    public void f() {
        a(true);
    }

    @Deprecated
    public e(j jVar) {
        this(jVar, 15000, l, m, 5000, -1, true);
    }

    @Override // com.google.android.exoplayer2.m
    public void a(Renderer[] rendererArr, TrackGroupArray trackGroupArray, g gVar) {
        int i = this.f;
        if (i == -1) {
            i = a(rendererArr, gVar);
        }
        this.i = i;
        this.f4611a.a(this.i);
    }

    @Deprecated
    public e(j jVar, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(jVar, i, i2, i3, i4, i5, z, null);
    }

    @Deprecated
    public e(j jVar, int i, int i2, int i3, int i4, int i5, boolean z, PriorityTaskManager priorityTaskManager) {
        a(i3, 0, "bufferForPlaybackMs", "0");
        a(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i, "maxBufferMs", "minBufferMs");
        this.f4611a = jVar;
        this.f4612b = i * 1000;
        this.f4613c = i2 * 1000;
        this.f4614d = i3 * 1000;
        this.e = i4 * 1000;
        this.f = i5;
        this.g = z;
        this.h = priorityTaskManager;
    }

    @Override // com.google.android.exoplayer2.m
    public boolean a(long j, float f) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.f4611a.c() >= this.i;
        boolean z4 = this.j;
        long j2 = this.f4612b;
        if (f > 1.0f) {
            j2 = Math.min(b0.a(j2, f), this.f4613c);
        }
        if (j < j2) {
            if (!this.g && z3) {
                z2 = false;
            }
            this.j = z2;
        } else if (j > this.f4613c || z3) {
            this.j = false;
        }
        PriorityTaskManager priorityTaskManager = this.h;
        if (!(priorityTaskManager == null || (z = this.j) == z4)) {
            if (z) {
                priorityTaskManager.a(0);
            } else {
                priorityTaskManager.e(0);
            }
        }
        return this.j;
    }

    @Override // com.google.android.exoplayer2.m
    public boolean a(long j, float f, boolean z) {
        long b2 = b0.b(j, f);
        long j2 = z ? this.e : this.f4614d;
        return j2 <= 0 || b2 >= j2 || (!this.g && this.f4611a.c() >= this.i);
    }

    protected int a(Renderer[] rendererArr, g gVar) {
        int i = 0;
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            if (gVar.a(i2) != null) {
                i += b0.c(rendererArr[i2].d());
            }
        }
        return i;
    }

    private void a(boolean z) {
        this.i = 0;
        PriorityTaskManager priorityTaskManager = this.h;
        if (priorityTaskManager != null && this.j) {
            priorityTaskManager.e(0);
        }
        this.j = false;
        if (z) {
            this.f4611a.e();
        }
    }

    private static void a(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        com.google.android.exoplayer2.util.a.a(z, str + " cannot be less than " + str2);
    }
}
