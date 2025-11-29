package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.List;
import p013c.p017b.p018a.p019a.p051l.C0962a;
import p013c.p017b.p018a.p019a.p051l.ExoTrackSelection;

/* loaded from: classes.dex */
public abstract class BaseTrackSelection implements ExoTrackSelection {

    /* renamed from: a */
    public final TrackGroup f18439a;

    /* renamed from: b */
    public final int f18440b;

    /* renamed from: c */
    public final int[] f18441c;

    /* renamed from: d */
    public final int f18442d;

    /* renamed from: e */
    public final Format[] f18443e;

    /* renamed from: f */
    public final long[] f18444f;

    /* renamed from: g */
    public int f18445g;

    public BaseTrackSelection(TrackGroup trackGroup, int... iArr) {
        this(trackGroup, iArr, 0);
    }

    /* renamed from: a */
    public static /* synthetic */ int m26596a(Format format, Format format2) {
        return format2.f13928h - format.f13928h;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public void mo26542a(float f) {
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public /* synthetic */ void mo26538a(boolean z) {
        ExoTrackSelection.m35937a(this, z);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public /* synthetic */ boolean mo26540a(long j, Chunk chunk, List<? extends MediaChunk> list) {
        return ExoTrackSelection.m35938a(this, j, chunk, list);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: b */
    public final int mo26510b(int i) {
        return this.f18441c[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: c */
    public final int mo26509c(int i) {
        for (int i2 = 0; i2 < this.f18440b; i2++) {
            if (this.f18441c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: c */
    public /* synthetic */ void mo26537c() {
        ExoTrackSelection.m35939a(this);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: d */
    public void mo26536d() {
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: e */
    public final TrackGroup mo26508e() {
        return this.f18439a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseTrackSelection baseTrackSelection = (BaseTrackSelection) obj;
        return this.f18439a == baseTrackSelection.f18439a && Arrays.equals(this.f18441c, baseTrackSelection.f18441c);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: f */
    public void mo26535f() {
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: g */
    public final int mo26534g() {
        return this.f18441c[mo26518a()];
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: h */
    public final Format mo26533h() {
        return this.f18443e[mo26518a()];
    }

    public int hashCode() {
        if (this.f18445g == 0) {
            this.f18445g = (System.identityHashCode(this.f18439a) * 31) + Arrays.hashCode(this.f18441c);
        }
        return this.f18445g;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: j */
    public /* synthetic */ void mo26532j() {
        ExoTrackSelection.m35936b(this);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int length() {
        return this.f18441c.length;
    }

    public BaseTrackSelection(TrackGroup trackGroup, int[] iArr, int i) {
        int i2 = 0;
        Assertions.m25710b(iArr.length > 0);
        this.f18442d = i;
        Assertions.m25717a(trackGroup);
        this.f18439a = trackGroup;
        this.f18440b = iArr.length;
        this.f18443e = new Format[this.f18440b];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.f18443e[i3] = trackGroup.m27966a(iArr[i3]);
        }
        Arrays.sort(this.f18443e, C0962a.f6884a);
        this.f18441c = new int[this.f18440b];
        while (true) {
            int i4 = this.f18440b;
            if (i2 < i4) {
                this.f18441c[i2] = trackGroup.m27965a(this.f18443e[i2]);
                i2++;
            } else {
                this.f18444f = new long[i4];
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public final Format mo26512a(int i) {
        return this.f18443e[i];
    }

    /* renamed from: b */
    public boolean m26595b(int i, long j) {
        return this.f18444f[i] > j;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    /* renamed from: a */
    public final int mo26511a(Format format) {
        for (int i = 0; i < this.f18440b; i++) {
            if (this.f18443e[i] == format) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public int mo26539a(long j, List<? extends MediaChunk> list) {
        return list.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public boolean mo26541a(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b = m26595b(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f18440b && !b) {
            b = i2 != i && !m26595b(i2, elapsedRealtime);
            i2++;
        }
        if (!b) {
            return false;
        }
        long[] jArr = this.f18444f;
        jArr[i] = Math.max(jArr[i], Util.m25357a(elapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }
}
