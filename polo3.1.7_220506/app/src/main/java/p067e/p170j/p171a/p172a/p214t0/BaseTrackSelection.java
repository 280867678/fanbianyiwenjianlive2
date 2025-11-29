package p067e.p170j.p171a.p172a.p214t0;

import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunkIterator;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.t0.b */
/* loaded from: classes.dex */
public abstract class BaseTrackSelection implements AbstractC4604f {

    /* renamed from: a */
    public final TrackGroup f16088a;

    /* renamed from: b */
    public final int f16089b;

    /* renamed from: c */
    public final int[] f16090c;

    /* renamed from: d */
    public final Format[] f16091d;

    /* renamed from: e */
    public final long[] f16092e;

    /* renamed from: f */
    public int f16093f;

    /* compiled from: BaseTrackSelection.java */
    /* renamed from: e.j.a.a.t0.b$b */
    /* loaded from: classes.dex */
    public static final class C4602b implements Comparator<Format> {
        public C4602b() {
        }

        /* renamed from: a */
        public int compare(Format format, Format format2) {
            return format2.f3246d - format.f3246d;
        }
    }

    public BaseTrackSelection(TrackGroup trackGroup, int... iArr) {
        int i = 0;
        Assertions.m6341b(iArr.length > 0);
        Assertions.m6345a(trackGroup);
        this.f16088a = trackGroup;
        this.f16089b = iArr.length;
        this.f16091d = new Format[this.f16089b];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f16091d[i2] = trackGroup.m19095a(iArr[i2]);
        }
        Arrays.sort(this.f16091d, new C4602b());
        this.f16090c = new int[this.f16089b];
        while (true) {
            int i3 = this.f16089b;
            if (i < i3) {
                this.f16090c[i] = trackGroup.m19094a(this.f16091d[i]);
                i++;
            } else {
                this.f16092e = new long[i3];
                return;
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public final TrackGroup mo6654a() {
        return this.f16088a;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public void mo6653a(float f) {
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo6650a(long j, long j2, long j3) {
        TrackSelection.m6656a(this, j, j2, j3);
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public /* synthetic */ void mo6649a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mVarArr) {
        TrackSelection.m6655a(this, j, j2, j3, list, mVarArr);
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: b */
    public final int mo6645b(int i) {
        return this.f16090c[i];
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: c */
    public final int mo6643c(int i) {
        for (int i2 = 0; i2 < this.f16089b; i2++) {
            if (this.f16090c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: c */
    public void mo6644c() {
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: d */
    public void mo6642d() {
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: e */
    public final int mo6641e() {
        return this.f16090c[mo6646b()];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseTrackSelection bVar = (BaseTrackSelection) obj;
        return this.f16088a == bVar.f16088a && Arrays.equals(this.f16090c, bVar.f16090c);
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: f */
    public final Format mo6640f() {
        return this.f16091d[mo6646b()];
    }

    public int hashCode() {
        if (this.f16093f == 0) {
            this.f16093f = (System.identityHashCode(this.f16088a) * 31) + Arrays.hashCode(this.f16090c);
        }
        return this.f16093f;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    public final int length() {
        return this.f16090c.length;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public final Format mo6652a(int i) {
        return this.f16091d[i];
    }

    /* renamed from: b */
    public final boolean m6672b(int i, long j) {
        return this.f16092e[i] > j;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public final int mo6647a(Format format) {
        for (int i = 0; i < this.f16089b; i++) {
            if (this.f16091d[i] == format) {
                return i;
            }
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public int mo6648a(long j, List<? extends MediaChunk> list) {
        return list.size();
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public final boolean mo6651a(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b = m6672b(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f16089b && !b) {
            b = i2 != i && !m6672b(i2, elapsedRealtime);
            i2++;
        }
        if (!b) {
            return false;
        }
        long[] jArr = this.f16092e;
        jArr[i] = Math.max(jArr[i], C4643i0.m6280a(elapsedRealtime, j, (long) RecyclerView.FOREVER_NS));
        return true;
    }
}
