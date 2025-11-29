package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p169a.MediaChunk;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.b */
/* loaded from: classes.dex */
public abstract class BaseTrackSelection implements TrackSelection {

    /* renamed from: a */
    private final Format[] f17671a;

    /* renamed from: b */
    private final long[] f17672b;

    /* renamed from: c */
    private int f17673c;

    /* renamed from: g */
    protected final TrackGroup f17674g;

    /* renamed from: h */
    protected final int f17675h;

    /* renamed from: i */
    protected final int[] f17676i;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo20914a(float f) {
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: d */
    public void mo20904d() {
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: e */
    public void mo20903e() {
    }

    public BaseTrackSelection(TrackGroup trackGroup, int... iArr) {
        int i = 0;
        Assertions.m20400b(iArr.length > 0);
        this.f17674g = (TrackGroup) Assertions.m20406a(trackGroup);
        this.f17675h = iArr.length;
        this.f17671a = new Format[this.f17675h];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f17671a[i2] = trackGroup.m22215a(iArr[i2]);
        }
        Arrays.sort(this.f17671a, new C2434a());
        this.f17676i = new int[this.f17675h];
        while (true) {
            int i3 = this.f17675h;
            if (i < i3) {
                this.f17676i[i] = trackGroup.m22214a(this.f17671a[i]);
                i++;
            } else {
                this.f17672b = new long[i3];
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: f */
    public final TrackGroup mo20902f() {
        return this.f17674g;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: g */
    public final int mo20901g() {
        return this.f17676i.length;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public final Format mo20913a(int i) {
        return this.f17671a[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public final int mo20907b(int i) {
        return this.f17676i[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public final int mo20909a(Format format) {
        for (int i = 0; i < this.f17675h; i++) {
            if (this.f17671a[i] == format) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: c */
    public final int mo20905c(int i) {
        for (int i2 = 0; i2 < this.f17675h; i2++) {
            if (this.f17676i[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: h */
    public final Format mo20900h() {
        return this.f17671a[mo20915a()];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: i */
    public final int mo20899i() {
        return this.f17676i[mo20915a()];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo20910a(long j, List<? extends MediaChunk> list) {
        return list.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public final boolean mo20912a(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b = m20936b(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f17675h && !b) {
            b = i2 != i && !m20936b(i2, elapsedRealtime);
            i2++;
        }
        if (!b) {
            return false;
        }
        long[] jArr = this.f17672b;
        jArr[i] = Math.max(jArr[i], elapsedRealtime + j);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m20936b(int i, long j) {
        return this.f17672b[i] > j;
    }

    public int hashCode() {
        if (this.f17673c == 0) {
            this.f17673c = (System.identityHashCode(this.f17674g) * 31) + Arrays.hashCode(this.f17676i);
        }
        return this.f17673c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseTrackSelection bVar = (BaseTrackSelection) obj;
        return this.f17674g == bVar.f17674g && Arrays.equals(this.f17676i, bVar.f17676i);
    }

    /* compiled from: BaseTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.b$a */
    /* loaded from: classes.dex */
    private static final class C2434a implements Comparator<Format> {
        private C2434a() {
        }

        /* renamed from: a */
        public int compare(Format format, Format format2) {
            return format2.f13183d - format.f13183d;
        }
    }
}
