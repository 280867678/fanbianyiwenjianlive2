package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.d0.l;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* compiled from: BaseTrackSelection.java */
/* loaded from: classes.dex */
public abstract class b implements f {

    /* renamed from: a  reason: collision with root package name */
    protected final TrackGroup f5452a;

    /* renamed from: b  reason: collision with root package name */
    protected final int f5453b;

    /* renamed from: c  reason: collision with root package name */
    protected final int[] f5454c;

    /* renamed from: d  reason: collision with root package name */
    private final Format[] f5455d;
    private final long[] e;
    private int f;

    /* compiled from: BaseTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0209b implements Comparator<Format> {
        private C0209b() {
        }

        /* renamed from: a */
        public int compare(Format format, Format format2) {
            return format2.p0 - format.p0;
        }
    }

    public b(TrackGroup trackGroup, int... iArr) {
        int i = 0;
        com.google.android.exoplayer2.util.a.b(iArr.length > 0);
        this.f5452a = (TrackGroup) com.google.android.exoplayer2.util.a.a(trackGroup);
        this.f5453b = iArr.length;
        this.f5455d = new Format[this.f5453b];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f5455d[i2] = trackGroup.a(iArr[i2]);
        }
        Arrays.sort(this.f5455d, new C0209b());
        this.f5454c = new int[this.f5453b];
        while (true) {
            int i3 = this.f5453b;
            if (i < i3) {
                this.f5454c[i] = trackGroup.a(this.f5455d[i]);
                i++;
            } else {
                this.e = new long[i3];
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final TrackGroup a() {
        return this.f5452a;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public void a(float f) {
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final int b(int i) {
        return this.f5454c[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final int c(int i) {
        for (int i2 = 0; i2 < this.f5453b; i2++) {
            if (this.f5454c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public void c() {
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final int d() {
        return this.f5454c[b()];
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public void e() {
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5452a == bVar.f5452a && Arrays.equals(this.f5454c, bVar.f5454c);
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final Format f() {
        return this.f5455d[b()];
    }

    public int hashCode() {
        if (this.f == 0) {
            this.f = (System.identityHashCode(this.f5452a) * 31) + Arrays.hashCode(this.f5454c);
        }
        return this.f;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final int length() {
        return this.f5454c.length;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final Format a(int i) {
        return this.f5455d[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean b(int i, long j) {
        return this.e[i] > j;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final int a(Format format) {
        for (int i = 0; i < this.f5453b; i++) {
            if (this.f5455d[i] == format) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public int a(long j, List<? extends l> list) {
        return list.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public final boolean a(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b2 = b(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f5453b && !b2) {
            b2 = i2 != i && !b(i2, elapsedRealtime);
            i2++;
        }
        if (!b2) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], elapsedRealtime + j);
        return true;
    }
}
