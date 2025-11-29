package e.j.a.a;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import e.j.a.a.v0.d;
import e.j.a.a.v0.m;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;

/* compiled from: DefaultLoadControl.java */
/* loaded from: classes.dex */
public class g implements p {

    /* renamed from: a  reason: collision with root package name */
    public final m f8896a;

    /* renamed from: b  reason: collision with root package name */
    public final long f8897b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8898c;

    /* renamed from: d  reason: collision with root package name */
    public final long f8899d;

    /* renamed from: e  reason: collision with root package name */
    public final long f8900e;

    /* renamed from: f  reason: collision with root package name */
    public final int f8901f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f8902g;

    /* renamed from: h  reason: collision with root package name */
    public final PriorityTaskManager f8903h;

    /* renamed from: i  reason: collision with root package name */
    public final long f8904i;
    public final boolean j;
    public int k;
    public boolean l;

    public g() {
        this(new m(true, 65536));
    }

    @Override // e.j.a.a.p
    public void a(a0[] a0VarArr, TrackGroupArray trackGroupArray, e.j.a.a.t0.g gVar) {
        int i2 = this.f8901f;
        if (i2 == -1) {
            i2 = a(a0VarArr, gVar);
        }
        this.k = i2;
        this.f8896a.a(this.k);
    }

    @Override // e.j.a.a.p
    public long b() {
        return this.f8904i;
    }

    @Override // e.j.a.a.p
    public void c() {
        a(true);
    }

    @Override // e.j.a.a.p
    public d d() {
        return this.f8896a;
    }

    @Override // e.j.a.a.p
    public void e() {
        a(true);
    }

    @Override // e.j.a.a.p
    public void onPrepared() {
        a(false);
    }

    @Deprecated
    public g(m mVar) {
        this(mVar, 15000, 50000, 2500, 5000, -1, true);
    }

    @Deprecated
    public g(m mVar, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this(mVar, i2, i3, i4, i5, i6, z, null);
    }

    @Deprecated
    public g(m mVar, int i2, int i3, int i4, int i5, int i6, boolean z, PriorityTaskManager priorityTaskManager) {
        this(mVar, i2, i3, i4, i5, i6, z, priorityTaskManager, 0, false);
    }

    @Override // e.j.a.a.p
    public boolean a() {
        return this.j;
    }

    public g(m mVar, int i2, int i3, int i4, int i5, int i6, boolean z, PriorityTaskManager priorityTaskManager, int i7, boolean z2) {
        a(i4, 0, "bufferForPlaybackMs", "0");
        a(i5, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i2, i4, "minBufferMs", "bufferForPlaybackMs");
        a(i2, i5, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i3, i2, "maxBufferMs", "minBufferMs");
        a(i7, 0, "backBufferDurationMs", "0");
        this.f8896a = mVar;
        this.f8897b = d.a(i2);
        this.f8898c = d.a(i3);
        this.f8899d = d.a(i4);
        this.f8900e = d.a(i5);
        this.f8901f = i6;
        this.f8902g = z;
        this.f8903h = priorityTaskManager;
        this.f8904i = d.a(i7);
        this.j = z2;
    }

    @Override // e.j.a.a.p
    public boolean a(long j, float f2) {
        boolean z;
        boolean z2 = true;
        boolean z3 = this.f8896a.d() >= this.k;
        boolean z4 = this.l;
        long j2 = this.f8897b;
        if (f2 > 1.0f) {
            j2 = Math.min(i0.a(j2, f2), this.f8898c);
        }
        if (j < j2) {
            if (!this.f8902g && z3) {
                z2 = false;
            }
            this.l = z2;
        } else if (j >= this.f8898c || z3) {
            this.l = false;
        }
        PriorityTaskManager priorityTaskManager = this.f8903h;
        if (priorityTaskManager == null || (z = this.l) == z4) {
            return this.l;
        }
        if (z) {
            priorityTaskManager.a(0);
            throw null;
        }
        priorityTaskManager.b(0);
        throw null;
    }

    @Override // e.j.a.a.p
    public boolean a(long j, float f2, boolean z) {
        long b2 = i0.b(j, f2);
        long j2 = z ? this.f8900e : this.f8899d;
        return j2 <= 0 || b2 >= j2 || (!this.f8902g && this.f8896a.d() >= this.k);
    }

    public int a(a0[] a0VarArr, e.j.a.a.t0.g gVar) {
        int i2 = 0;
        for (int i3 = 0; i3 < a0VarArr.length; i3++) {
            if (gVar.a(i3) != null) {
                i2 += i0.b(a0VarArr[i3].getTrackType());
            }
        }
        return i2;
    }

    public final void a(boolean z) {
        this.k = 0;
        PriorityTaskManager priorityTaskManager = this.f8903h;
        if (priorityTaskManager == null || !this.l) {
            this.l = false;
            if (z) {
                this.f8896a.e();
                return;
            }
            return;
        }
        priorityTaskManager.b(0);
        throw null;
    }

    public static void a(int i2, int i3, String str, String str2) {
        boolean z = i2 >= i3;
        e.a(z, str + " cannot be less than " + str2);
    }
}
