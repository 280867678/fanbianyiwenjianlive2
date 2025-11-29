package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p189a.MediaChunk;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.b */
/* loaded from: classes.dex */
public abstract class BaseTrackSelection implements TrackSelection {

    /* renamed from: a */
    private final Format[] f19697a;

    /* renamed from: b */
    private final long[] f19698b;

    /* renamed from: c */
    private int f19699c;

    /* renamed from: g */
    protected final TrackGroup f19700g;

    /* renamed from: h */
    protected final int f19701h;

    /* renamed from: i */
    protected final int[] f19702i;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public void mo23499a(float f) {
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: d */
    public void mo23489d() {
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: e */
    public void mo23488e() {
    }

    public BaseTrackSelection(TrackGroup trackGroup, int... iArr) {
        int i = 0;
        Assertions.m22985b(iArr.length > 0);
        this.f19700g = (TrackGroup) Assertions.m22991a(trackGroup);
        this.f19701h = iArr.length;
        this.f19697a = new Format[this.f19701h];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f19697a[i2] = trackGroup.m24800a(iArr[i2]);
        }
        Arrays.sort(this.f19697a, new C2796a());
        this.f19702i = new int[this.f19701h];
        while (true) {
            int i3 = this.f19701h;
            if (i < i3) {
                this.f19702i[i] = trackGroup.m24799a(this.f19697a[i]);
                i++;
            } else {
                this.f19698b = new long[i3];
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: f */
    public final TrackGroup mo23487f() {
        return this.f19700g;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: g */
    public final int mo23486g() {
        return this.f19702i.length;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public final Format mo23498a(int i) {
        return this.f19697a[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public final int mo23492b(int i) {
        return this.f19702i[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public final int mo23494a(Format format) {
        for (int i = 0; i < this.f19701h; i++) {
            if (this.f19697a[i] == format) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: c */
    public final int mo23490c(int i) {
        for (int i2 = 0; i2 < this.f19701h; i2++) {
            if (this.f19702i[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: h */
    public final Format mo23485h() {
        return this.f19697a[mo23500a()];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: i */
    public final int mo23484i() {
        return this.f19702i[mo23500a()];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public int mo23495a(long j, List<? extends MediaChunk> list) {
        return list.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public final boolean mo23497a(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b = m23521b(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f19701h && !b) {
            b = i2 != i && !m23521b(i2, elapsedRealtime);
            i2++;
        }
        if (!b) {
            return false;
        }
        long[] jArr = this.f19698b;
        jArr[i] = Math.max(jArr[i], elapsedRealtime + j);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m23521b(int i, long j) {
        return this.f19698b[i] > j;
    }

    public int hashCode() {
        if (this.f19699c == 0) {
            this.f19699c = (System.identityHashCode(this.f19700g) * 31) + Arrays.hashCode(this.f19702i);
        }
        return this.f19699c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseTrackSelection bVar = (BaseTrackSelection) obj;
        return this.f19700g == bVar.f19700g && Arrays.equals(this.f19702i, bVar.f19702i);
    }

    /* compiled from: BaseTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.b$a */
    /* loaded from: classes.dex */
    private static final class C2796a implements Comparator<Format> {
        private C2796a() {
        }

        /* renamed from: a */
        public int compare(Format format, Format format2) {
            return format2.f15209d - format.f15209d;
        }
    }
}
