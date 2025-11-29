package com.google.android.exoplayer2.trackselection;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import de.robv.android.xposed.callbacks.XCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class AdaptiveTrackSelection extends BaseTrackSelection {

    /* renamed from: h */
    public final BandwidthMeter f18418h;

    /* renamed from: i */
    public final long f18419i;

    /* renamed from: j */
    public final long f18420j;

    /* renamed from: k */
    public final long f18421k;

    /* renamed from: l */
    public final float f18422l;

    /* renamed from: m */
    public final float f18423m;

    /* renamed from: n */
    public final ImmutableList<AdaptationCheckpoint> f18424n;

    /* renamed from: o */
    public final Clock f18425o;

    /* renamed from: p */
    public float f18426p;

    /* renamed from: q */
    public int f18427q;

    /* renamed from: r */
    public int f18428r;

    /* renamed from: s */
    public long f18429s;
    @Nullable

    /* renamed from: t */
    public MediaChunk f18430t;

    /* loaded from: classes.dex */
    public static final class AdaptationCheckpoint {

        /* renamed from: a */
        public final long f18431a;

        /* renamed from: b */
        public final long f18432b;

        public AdaptationCheckpoint(long j, long j2) {
            this.f18431a = j;
            this.f18432b = j2;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdaptationCheckpoint)) {
                return false;
            }
            AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) obj;
            return this.f18431a == adaptationCheckpoint.f18431a && this.f18432b == adaptationCheckpoint.f18432b;
        }

        public int hashCode() {
            return (((int) this.f18431a) * 31) + ((int) this.f18432b);
        }
    }

    /* loaded from: classes.dex */
    public static class Factory implements ExoTrackSelection.Factory {

        /* renamed from: a */
        public final int f18433a;

        /* renamed from: b */
        public final int f18434b;

        /* renamed from: c */
        public final int f18435c;

        /* renamed from: d */
        public final float f18436d;

        /* renamed from: e */
        public final float f18437e;

        /* renamed from: f */
        public final Clock f18438f;

        public Factory() {
            this(XCallback.PRIORITY_HIGHEST, 25000, 25000, 0.7f, 0.75f, Clock.f19436a);
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory
        /* renamed from: a */
        public final ExoTrackSelection[] mo26513a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            ExoTrackSelection exoTrackSelection;
            ImmutableList b = AdaptiveTrackSelection.m26601b(definitionArr);
            ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
            for (int i = 0; i < definitionArr.length; i++) {
                ExoTrackSelection.Definition definition = definitionArr[i];
                if (definition != null) {
                    int[] iArr = definition.f18547b;
                    if (iArr.length != 0) {
                        if (iArr.length == 1) {
                            exoTrackSelection = new FixedTrackSelection(definition.f18546a, iArr[0], definition.f18548c);
                        } else {
                            exoTrackSelection = m26597a(definition.f18546a, iArr, definition.f18548c, bandwidthMeter, (ImmutableList) b.get(i));
                        }
                        exoTrackSelectionArr[i] = exoTrackSelection;
                    }
                }
            }
            return exoTrackSelectionArr;
        }

        public Factory(int i, int i2, int i3, float f, float f2, Clock clock) {
            this.f18433a = i;
            this.f18434b = i2;
            this.f18435c = i3;
            this.f18436d = f;
            this.f18437e = f2;
            this.f18438f = clock;
        }

        /* renamed from: a */
        public AdaptiveTrackSelection m26597a(TrackGroup trackGroup, int[] iArr, int i, BandwidthMeter bandwidthMeter, ImmutableList<AdaptationCheckpoint> immutableList) {
            return new AdaptiveTrackSelection(trackGroup, iArr, i, bandwidthMeter, this.f18433a, this.f18434b, this.f18435c, this.f18436d, this.f18437e, immutableList, this.f18438f);
        }
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i, BandwidthMeter bandwidthMeter, long j, long j2, long j3, float f, float f2, List<AdaptationCheckpoint> list, Clock clock) {
        super(trackGroup, iArr, i);
        if (j3 < j) {
            Log.m25592d("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.f18418h = bandwidthMeter;
        this.f18419i = j * 1000;
        this.f18420j = j2 * 1000;
        this.f18421k = j3 * 1000;
        this.f18422l = f;
        this.f18423m = f2;
        this.f18424n = ImmutableList.m18421a((Collection) list);
        this.f18425o = clock;
        this.f18426p = 1.0f;
        this.f18428r = 0;
        this.f18429s = -9223372036854775807L;
    }

    /* renamed from: a */
    public boolean m26609a(Format format, int i, long j) {
        return ((long) i) <= j;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    @Nullable
    /* renamed from: b */
    public Object mo26516b() {
        return null;
    }

    /* renamed from: b */
    public boolean m26602b(long j, List<? extends MediaChunk> list) {
        long j2 = this.f18429s;
        return j2 == -9223372036854775807L || j - j2 >= 1000 || (!list.isEmpty() && !((MediaChunk) Iterables.m18298b(list)).equals(this.f18430t));
    }

    /* renamed from: c */
    public final long m26600c(long j) {
        if (j != -9223372036854775807L && j <= this.f18419i) {
            return ((float) j) * this.f18423m;
        }
        return this.f18419i;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    @CallSuper
    /* renamed from: d */
    public void mo26536d() {
        this.f18430t = null;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    @CallSuper
    /* renamed from: f */
    public void mo26535f() {
        this.f18429s = -9223372036854775807L;
        this.f18430t = null;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: i */
    public int mo26515i() {
        return this.f18428r;
    }

    /* renamed from: k */
    public long m26598k() {
        return this.f18421k;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public void mo26542a(float f) {
        this.f18426p = f;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public void mo26517a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
        long a = this.f18425o.mo25418a();
        long a2 = m26606a(mediaChunkIteratorArr, list);
        int i = this.f18428r;
        if (i == 0) {
            this.f18428r = 1;
            this.f18427q = m26610a(a, a2);
            return;
        }
        int i2 = this.f18427q;
        int a3 = list.isEmpty() ? -1 : mo26511a(((MediaChunk) Iterables.m18298b(list)).f16951d);
        if (a3 != -1) {
            i = ((MediaChunk) Iterables.m18298b(list)).f16952e;
            i2 = a3;
        }
        int a4 = m26610a(a, a2);
        if (!m26595b(i2, a)) {
            Format a5 = mo26512a(i2);
            Format a6 = mo26512a(a4);
            if ((a6.f13928h > a5.f13928h && j2 < m26600c(j3)) || (a6.f13928h < a5.f13928h && j2 >= this.f18420j)) {
                a4 = i2;
            }
        }
        if (a4 != i2) {
            i = 3;
        }
        this.f18428r = i;
        this.f18427q = a4;
    }

    /* renamed from: b */
    public final long m26603b(long j) {
        long a;
        long c = ((float) this.f18418h.mo25980c()) * this.f18422l;
        if (this.f18418h.mo25989a() == -9223372036854775807L || j == -9223372036854775807L) {
            return ((float) c) / this.f18426p;
        }
        float f = (float) j;
        return (((float) c) * Math.max((f / this.f18426p) - ((float) a), 0.0f)) / f;
    }

    /* renamed from: c */
    public static long[][] m26599c(ExoTrackSelection.Definition[] definitionArr) {
        long[][] jArr = new long[definitionArr.length];
        for (int i = 0; i < definitionArr.length; i++) {
            ExoTrackSelection.Definition definition = definitionArr[i];
            if (definition == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[definition.f18547b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = definition.f18547b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    jArr[i][i2] = definition.f18546a.m27966a(iArr[i2]).f13928h;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    /* renamed from: b */
    public static ImmutableList<ImmutableList<AdaptationCheckpoint>> m26601b(ExoTrackSelection.Definition[] definitionArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < definitionArr.length; i++) {
            if (definitionArr[i] == null || definitionArr[i].f18547b.length <= 1) {
                arrayList.add(null);
            } else {
                ImmutableList.Builder n = ImmutableList.m18413n();
                n.mo18319a((ImmutableList.Builder) new AdaptationCheckpoint(0L, 0L));
                arrayList.add(n);
            }
        }
        long[][] c = m26599c(definitionArr);
        int[] iArr = new int[c.length];
        long[] jArr = new long[c.length];
        for (int i2 = 0; i2 < c.length; i2++) {
            jArr[i2] = c[i2].length == 0 ? 0L : c[i2][0];
        }
        m26607a(arrayList, jArr);
        ImmutableList<Integer> a = m26604a(c);
        for (int i3 = 0; i3 < a.size(); i3++) {
            int intValue = a.get(i3).intValue();
            int i4 = iArr[intValue] + 1;
            iArr[intValue] = i4;
            jArr[intValue] = c[intValue][i4];
            m26607a(arrayList, jArr);
        }
        for (int i5 = 0; i5 < definitionArr.length; i5++) {
            if (arrayList.get(i5) != null) {
                jArr[i5] = jArr[i5] * 2;
            }
        }
        m26607a(arrayList, jArr);
        ImmutableList.Builder n2 = ImmutableList.m18413n();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ImmutableList.Builder builder = (ImmutableList.Builder) arrayList.get(i6);
            n2.mo18319a((ImmutableList.Builder) (builder == null ? ImmutableList.m18412o() : builder.m18411a()));
        }
        return n2.m18411a();
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public int mo26518a() {
        return this.f18427q;
    }

    @Override // com.google.android.exoplayer2.trackselection.BaseTrackSelection, com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public int mo26539a(long j, List<? extends MediaChunk> list) {
        int i;
        int i2;
        long a = this.f18425o.mo25418a();
        if (!m26602b(a, list)) {
            return list.size();
        }
        this.f18429s = a;
        this.f18430t = list.isEmpty() ? null : (MediaChunk) Iterables.m18298b(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long b = Util.m25304b(list.get(size - 1).f16954g - j, this.f18426p);
        long k = m26598k();
        if (b < k) {
            return size;
        }
        Format a2 = mo26512a(m26610a(a, m26608a(list)));
        for (int i3 = 0; i3 < size; i3++) {
            MediaChunk mediaChunk = list.get(i3);
            Format format = mediaChunk.f16951d;
            if (Util.m25304b(mediaChunk.f16954g - j, this.f18426p) >= k && format.f13928h < a2.f13928h && (i = format.f13938r) != -1 && i < 720 && (i2 = format.f13937q) != -1 && i2 < 1280 && i < a2.f13938r) {
                return i3;
            }
        }
        return size;
    }

    /* renamed from: a */
    public final int m26610a(long j, long j2) {
        long a = m26611a(j2);
        int i = 0;
        for (int i2 = 0; i2 < this.f18440b; i2++) {
            if (j == Long.MIN_VALUE || !m26595b(i2, j)) {
                Format a2 = mo26512a(i2);
                if (m26609a(a2, a2.f13928h, a)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* renamed from: a */
    public final long m26606a(MediaChunkIterator[] mediaChunkIteratorArr, List<? extends MediaChunk> list) {
        int i = this.f18427q;
        if (i >= mediaChunkIteratorArr.length || !mediaChunkIteratorArr[i].next()) {
            for (MediaChunkIterator mediaChunkIterator : mediaChunkIteratorArr) {
                if (mediaChunkIterator.next()) {
                    return mediaChunkIterator.mo27039b() - mediaChunkIterator.mo27040a();
                }
            }
            return m26608a(list);
        }
        MediaChunkIterator mediaChunkIterator2 = mediaChunkIteratorArr[this.f18427q];
        return mediaChunkIterator2.mo27039b() - mediaChunkIterator2.mo27040a();
    }

    /* renamed from: a */
    public final long m26608a(List<? extends MediaChunk> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        MediaChunk mediaChunk = (MediaChunk) Iterables.m18298b(list);
        long j = mediaChunk.f16954g;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = mediaChunk.f16955h;
        if (j2 != -9223372036854775807L) {
            return j2 - j;
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public final long m26611a(long j) {
        long b = m26603b(j);
        if (this.f18424n.isEmpty()) {
            return b;
        }
        int i = 1;
        while (i < this.f18424n.size() - 1 && this.f18424n.get(i).f18431a < b) {
            i++;
        }
        AdaptationCheckpoint adaptationCheckpoint = this.f18424n.get(i - 1);
        AdaptationCheckpoint adaptationCheckpoint2 = this.f18424n.get(i);
        long j2 = adaptationCheckpoint.f18431a;
        long j3 = adaptationCheckpoint.f18432b;
        return j3 + ((((float) (b - j2)) / ((float) (adaptationCheckpoint2.f18431a - j2))) * ((float) (adaptationCheckpoint2.f18432b - j3)));
    }

    /* renamed from: a */
    public static ImmutableList<Integer> m26604a(long[][] jArr) {
        Multimap c = MultimapBuilder.m17954b().m17952a().mo17947c();
        for (int i = 0; i < jArr.length; i++) {
            if (jArr[i].length > 1) {
                double[] dArr = new double[jArr[i].length];
                int i2 = 0;
                while (true) {
                    double d = 0.0d;
                    if (i2 >= jArr[i].length) {
                        break;
                    }
                    if (jArr[i][i2] != -1) {
                        d = Math.log(jArr[i][i2]);
                    }
                    dArr[i2] = d;
                    i2++;
                }
                double d2 = dArr[dArr.length - 1] - dArr[0];
                int i3 = 0;
                while (i3 < dArr.length - 1) {
                    double d3 = dArr[i3];
                    i3++;
                    c.put(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i3]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i));
                }
            }
        }
        return ImmutableList.m18421a(c.values());
    }

    /* renamed from: a */
    public static void m26607a(List<ImmutableList.Builder<AdaptationCheckpoint>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            ImmutableList.Builder<AdaptationCheckpoint> builder = list.get(i);
            if (builder != null) {
                builder.mo18319a((ImmutableList.Builder<AdaptationCheckpoint>) new AdaptationCheckpoint(j, jArr[i]));
            }
        }
    }
}
