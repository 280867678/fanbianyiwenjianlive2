package p067e.p170j.p171a.p172a;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p217v0.DefaultAllocator;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.g */
/* loaded from: classes.dex */
public class DefaultLoadControl implements LoadControl {

    /* renamed from: a */
    public final DefaultAllocator f13400a;

    /* renamed from: b */
    public final long f13401b;

    /* renamed from: c */
    public final long f13402c;

    /* renamed from: d */
    public final long f13403d;

    /* renamed from: e */
    public final long f13404e;

    /* renamed from: f */
    public final int f13405f;

    /* renamed from: g */
    public final boolean f13406g;

    /* renamed from: h */
    public final PriorityTaskManager f13407h;

    /* renamed from: i */
    public final long f13408i;

    /* renamed from: j */
    public final boolean f13409j;

    /* renamed from: k */
    public int f13410k;

    /* renamed from: l */
    public boolean f13411l;

    public DefaultLoadControl() {
        this(new DefaultAllocator(true, 65536));
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    /* renamed from: a */
    public void mo7718a(Renderer[] a0VarArr, TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        int i = this.f13405f;
        if (i == -1) {
            i = m8765a(a0VarArr, gVar);
        }
        this.f13410k = i;
        this.f13400a.m6456a(this.f13410k);
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    /* renamed from: b */
    public long mo7717b() {
        return this.f13408i;
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    /* renamed from: c */
    public void mo7716c() {
        m8766a(true);
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    /* renamed from: d */
    public Allocator mo7715d() {
        return this.f13400a;
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    /* renamed from: e */
    public void mo7714e() {
        m8766a(true);
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    public void onPrepared() {
        m8766a(false);
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator mVar) {
        this(mVar, 15000, 50000, 2500, 5000, -1, true);
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator mVar, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(mVar, i, i2, i3, i4, i5, z, null);
    }

    @Deprecated
    public DefaultLoadControl(DefaultAllocator mVar, int i, int i2, int i3, int i4, int i5, boolean z, PriorityTaskManager priorityTaskManager) {
        this(mVar, i, i2, i3, i4, i5, z, priorityTaskManager, 0, false);
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    /* renamed from: a */
    public boolean mo7721a() {
        return this.f13409j;
    }

    public DefaultLoadControl(DefaultAllocator mVar, int i, int i2, int i3, int i4, int i5, boolean z, PriorityTaskManager priorityTaskManager, int i6, boolean z2) {
        m8767a(i3, 0, "bufferForPlaybackMs", "0");
        m8767a(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m8767a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m8767a(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m8767a(i2, i, "maxBufferMs", "minBufferMs");
        m8767a(i6, 0, "backBufferDurationMs", "0");
        this.f13400a = mVar;
        this.f13401b = C.m8807a(i);
        this.f13402c = C.m8807a(i2);
        this.f13403d = C.m8807a(i3);
        this.f13404e = C.m8807a(i4);
        this.f13405f = i5;
        this.f13406g = z;
        this.f13407h = priorityTaskManager;
        this.f13408i = C.m8807a(i6);
        this.f13409j = z2;
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    /* renamed from: a */
    public boolean mo7720a(long j, float f) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.f13400a.m6451d() >= this.f13410k;
        boolean z4 = this.f13411l;
        long j2 = this.f13401b;
        if (f > 1.0f) {
            j2 = Math.min(C4643i0.m6282a(j2, f), this.f13402c);
        }
        if (j < j2) {
            if (!this.f13406g && z3) {
                z2 = false;
            }
            this.f13411l = z2;
        } else if (j >= this.f13402c || z3) {
            this.f13411l = false;
        }
        PriorityTaskManager priorityTaskManager = this.f13407h;
        if (priorityTaskManager == null || (z = this.f13411l) == z4) {
            return this.f13411l;
        }
        if (z) {
            priorityTaskManager.m18865a(0);
            throw null;
        }
        priorityTaskManager.m18864b(0);
        throw null;
    }

    @Override // p067e.p170j.p171a.p172a.LoadControl
    /* renamed from: a */
    public boolean mo7719a(long j, float f, boolean z) {
        long b = C4643i0.m6243b(j, f);
        long j2 = z ? this.f13404e : this.f13403d;
        return j2 <= 0 || b >= j2 || (!this.f13406g && this.f13400a.m6451d() >= this.f13410k);
    }

    /* renamed from: a */
    public int m8765a(Renderer[] a0VarArr, TrackSelectionArray gVar) {
        int i = 0;
        for (int i2 = 0; i2 < a0VarArr.length; i2++) {
            if (gVar.m6635a(i2) != null) {
                i += C4643i0.m6245b(a0VarArr[i2].getTrackType());
            }
        }
        return i;
    }

    /* renamed from: a */
    public final void m8766a(boolean z) {
        this.f13410k = 0;
        PriorityTaskManager priorityTaskManager = this.f13407h;
        if (priorityTaskManager == null || !this.f13411l) {
            this.f13411l = false;
            if (z) {
                this.f13400a.m6450e();
                return;
            }
            return;
        }
        priorityTaskManager.m18864b(0);
        throw null;
    }

    /* renamed from: a */
    public static void m8767a(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        Assertions.m6342a(z, str + " cannot be less than " + str2);
    }
}
