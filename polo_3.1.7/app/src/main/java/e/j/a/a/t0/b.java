package e.j.a.a.t0;

import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import e.j.a.a.r0.i0.l;
import e.j.a.a.r0.i0.m;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* compiled from: BaseTrackSelection.java */
/* loaded from: classes.dex */
public abstract class b implements f {

    /* renamed from: a  reason: collision with root package name */
    public final TrackGroup f10596a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10597b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f10598c;

    /* renamed from: d  reason: collision with root package name */
    public final Format[] f10599d;

    /* renamed from: e  reason: collision with root package name */
    public final long[] f10600e;

    /* renamed from: f  reason: collision with root package name */
    public int f10601f;

    /* compiled from: BaseTrackSelection.java */
    /* renamed from: e.j.a.a.t0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0109b implements Comparator<Format> {
        public C0109b() {
        }

        /* renamed from: a */
        public int compare(Format format, Format format2) {
            return format2.f2375d - format.f2375d;
        }
    }

    public b(TrackGroup trackGroup, int... iArr) {
        int i2 = 0;
        e.b(iArr.length > 0);
        e.a(trackGroup);
        this.f10596a = trackGroup;
        this.f10597b = iArr.length;
        this.f10599d = new Format[this.f10597b];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.f10599d[i3] = trackGroup.a(iArr[i3]);
        }
        Arrays.sort(this.f10599d, new C0109b());
        this.f10598c = new int[this.f10597b];
        while (true) {
            int i4 = this.f10597b;
            if (i2 < i4) {
                this.f10598c[i2] = trackGroup.a(this.f10599d[i2]);
                i2++;
            } else {
                this.f10600e = new long[i4];
                return;
            }
        }
    }

    @Override // e.j.a.a.t0.f
    public final TrackGroup a() {
        return this.f10596a;
    }

    @Override // e.j.a.a.t0.f
    public void a(float f2) {
    }

    @Override // e.j.a.a.t0.f
    @Deprecated
    public /* synthetic */ void a(long j, long j2, long j3) {
        e.a(this, j, j2, j3);
    }

    @Override // e.j.a.a.t0.f
    public /* synthetic */ void a(long j, long j2, long j3, List<? extends l> list, m[] mVarArr) {
        e.a(this, j, j2, j3, list, mVarArr);
    }

    @Override // e.j.a.a.t0.f
    public final int b(int i2) {
        return this.f10598c[i2];
    }

    @Override // e.j.a.a.t0.f
    public final int c(int i2) {
        for (int i3 = 0; i3 < this.f10597b; i3++) {
            if (this.f10598c[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    @Override // e.j.a.a.t0.f
    public void c() {
    }

    @Override // e.j.a.a.t0.f
    public void d() {
    }

    @Override // e.j.a.a.t0.f
    public final int e() {
        return this.f10598c[b()];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10596a == bVar.f10596a && Arrays.equals(this.f10598c, bVar.f10598c);
    }

    @Override // e.j.a.a.t0.f
    public final Format f() {
        return this.f10599d[b()];
    }

    public int hashCode() {
        if (this.f10601f == 0) {
            this.f10601f = (System.identityHashCode(this.f10596a) * 31) + Arrays.hashCode(this.f10598c);
        }
        return this.f10601f;
    }

    @Override // e.j.a.a.t0.f
    public final int length() {
        return this.f10598c.length;
    }

    @Override // e.j.a.a.t0.f
    public final Format a(int i2) {
        return this.f10599d[i2];
    }

    public final boolean b(int i2, long j) {
        return this.f10600e[i2] > j;
    }

    @Override // e.j.a.a.t0.f
    public final int a(Format format) {
        for (int i2 = 0; i2 < this.f10597b; i2++) {
            if (this.f10599d[i2] == format) {
                return i2;
            }
        }
        return -1;
    }

    @Override // e.j.a.a.t0.f
    public int a(long j, List<? extends l> list) {
        return list.size();
    }

    @Override // e.j.a.a.t0.f
    public final boolean a(int i2, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b2 = b(i2, elapsedRealtime);
        int i3 = 0;
        while (i3 < this.f10597b && !b2) {
            b2 = i3 != i2 && !b(i3, elapsedRealtime);
            i3++;
        }
        if (!b2) {
            return false;
        }
        long[] jArr = this.f10600e;
        jArr[i2] = Math.max(jArr[i2], i0.a(elapsedRealtime, j, (long) RecyclerView.FOREVER_NS));
        return true;
    }
}
