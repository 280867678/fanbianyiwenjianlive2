package com.google.android.exoplayer2.trackselection;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.trackselection.d */
/* loaded from: classes.dex */
public abstract class MappingTrackSelector extends TrackSelector {
    @Nullable

    /* renamed from: a */
    private C2436a f17681a;

    /* renamed from: a */
    protected abstract Pair<RendererConfiguration[], TrackSelection[]> mo20933a(C2436a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    /* compiled from: MappingTrackSelector.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.d$a */
    /* loaded from: classes.dex */
    public static final class C2436a {

        /* renamed from: a */
        public static final int f17682a = 0;

        /* renamed from: b */
        public static final int f17683b = 1;

        /* renamed from: c */
        public static final int f17684c = 2;

        /* renamed from: d */
        public static final int f17685d = 3;
        @Deprecated

        /* renamed from: e */
        public final int f17686e;

        /* renamed from: f */
        private final int f17687f;

        /* renamed from: g */
        private final int[] f17688g;

        /* renamed from: h */
        private final TrackGroupArray[] f17689h;

        /* renamed from: i */
        private final int[] f17690i;

        /* renamed from: j */
        private final int[][][] f17691j;

        /* renamed from: k */
        private final TrackGroupArray f17692k;

        C2436a(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f17688g = iArr;
            this.f17689h = trackGroupArrayArr;
            this.f17691j = iArr3;
            this.f17690i = iArr2;
            this.f17692k = trackGroupArray;
            this.f17687f = iArr.length;
            this.f17686e = this.f17687f;
        }

        /* renamed from: a */
        public int m20928a() {
            return this.f17687f;
        }

        /* renamed from: a */
        public int m20927a(int i) {
            return this.f17688g[i];
        }

        /* renamed from: b */
        public TrackGroupArray m20922b(int i) {
            return this.f17689h[i];
        }

        /* renamed from: c */
        public int m20919c(int i) {
            int i2;
            int[][] iArr = this.f17691j[i];
            int i3 = 0;
            int i4 = 0;
            while (i3 < iArr.length) {
                int i5 = i4;
                for (int i6 = 0; i6 < iArr[i3].length; i6++) {
                    switch (iArr[i3][i6] & 7) {
                        case 3:
                            i2 = 2;
                            break;
                        case 4:
                            return 3;
                        default:
                            i2 = 1;
                            break;
                    }
                    i5 = Math.max(i5, i2);
                }
                i3++;
                i4 = i5;
            }
            return i4;
        }

        @Deprecated
        /* renamed from: d */
        public int m20918d(int i) {
            return m20917e(i);
        }

        /* renamed from: e */
        public int m20917e(int i) {
            int i2 = 0;
            for (int i3 = 0; i3 < this.f17687f; i3++) {
                if (this.f17688g[i3] == i) {
                    i2 = Math.max(i2, m20919c(i3));
                }
            }
            return i2;
        }

        @Deprecated
        /* renamed from: a */
        public int m20926a(int i, int i2, int i3) {
            return m20921b(i, i2, i3);
        }

        /* renamed from: b */
        public int m20921b(int i, int i2, int i3) {
            return this.f17691j[i][i2][i3] & 7;
        }

        /* renamed from: a */
        public int m20925a(int i, int i2, boolean z) {
            int i3 = this.f17689h[i].m22210a(i2).f15751a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int b = m20921b(i, i2, i5);
                if (b == 4 || (z && b == 3)) {
                    i4++;
                    iArr[i4] = i5;
                }
            }
            return m20924a(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: a */
        public int m20924a(int i, int i2, int[] iArr) {
            String str = null;
            boolean z = false;
            int i3 = 0;
            int i4 = 16;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                String str2 = this.f17689h[i].m22210a(i2).m22215a(iArr[i5]).f13187h;
                i3++;
                if (i3 == 0) {
                    str = str2;
                } else {
                    z |= !C2493ab.m20370a((Object) str, (Object) str2);
                }
                i4 = Math.min(i4, this.f17691j[i][i2][i5] & 24);
            }
            return z ? Math.min(i4, this.f17690i[i]) : i4;
        }

        @Deprecated
        /* renamed from: b */
        public TrackGroupArray m20923b() {
            return m20920c();
        }

        /* renamed from: c */
        public TrackGroupArray m20920c() {
            return this.f17692k;
        }
    }

    @Nullable
    /* renamed from: d */
    public final C2436a m20929d() {
        return this.f17681a;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* renamed from: a */
    public final void mo20894a(Object obj) {
        this.f17681a = (C2436a) obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* renamed from: a */
    public final TrackSelectorResult mo20893a(RendererCapabilities[] xVarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException {
        int[] iArr = new int[xVarArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[xVarArr.length + 1];
        int[][][] iArr2 = new int[xVarArr.length + 1][];
        for (int i = 0; i < trackGroupArr.length; i++) {
            trackGroupArr[i] = new TrackGroup[trackGroupArray.f15755b];
            iArr2[i] = new int[trackGroupArray.f15755b];
        }
        int[] a = m20931a(xVarArr);
        for (int i2 = 0; i2 < trackGroupArray.f15755b; i2++) {
            TrackGroup a2 = trackGroupArray.m22210a(i2);
            int a3 = m20930a(xVarArr, a2);
            int[] a4 = a3 == xVarArr.length ? new int[a2.f15751a] : m20932a(xVarArr[a3], a2);
            int i3 = iArr[a3];
            trackGroupArr[a3][i3] = a2;
            iArr2[a3][i3] = a4;
            iArr[a3] = iArr[a3] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[xVarArr.length];
        int[] iArr3 = new int[xVarArr.length];
        for (int i4 = 0; i4 < xVarArr.length; i4++) {
            int i5 = iArr[i4];
            trackGroupArrayArr[i4] = new TrackGroupArray((TrackGroup[]) C2493ab.m20352a(trackGroupArr[i4], i5));
            iArr2[i4] = (int[][]) C2493ab.m20352a(iArr2[i4], i5);
            iArr3[i4] = xVarArr[i4].mo19997a();
        }
        C2436a aVar = new C2436a(iArr3, trackGroupArrayArr, a, iArr2, new TrackGroupArray((TrackGroup[]) C2493ab.m20352a(trackGroupArr[xVarArr.length], iArr[xVarArr.length])));
        Pair<RendererConfiguration[], TrackSelection[]> a5 = mo20933a(aVar, iArr2, a);
        return new TrackSelectorResult((RendererConfiguration[]) a5.first, (TrackSelection[]) a5.second, aVar);
    }

    /* renamed from: a */
    private static int m20930a(RendererCapabilities[] xVarArr, TrackGroup trackGroup) throws ExoPlaybackException {
        int length = xVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < xVarArr.length) {
            RendererCapabilities xVar = xVarArr[i];
            int i3 = length;
            for (int i4 = 0; i4 < trackGroup.f15751a; i4++) {
                int a = xVar.mo19996a(trackGroup.m22215a(i4)) & 7;
                if (a > i2) {
                    if (a == 4) {
                        return i;
                    }
                    i3 = i;
                    i2 = a;
                }
            }
            i++;
            length = i3;
            i2 = i2;
        }
        return length;
    }

    /* renamed from: a */
    private static int[] m20932a(RendererCapabilities xVar, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.f15751a];
        for (int i = 0; i < trackGroup.f15751a; i++) {
            iArr[i] = xVar.mo19996a(trackGroup.m22215a(i));
        }
        return iArr;
    }

    /* renamed from: a */
    private static int[] m20931a(RendererCapabilities[] xVarArr) throws ExoPlaybackException {
        int[] iArr = new int[xVarArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = xVarArr[i].mo19995m();
        }
        return iArr;
    }
}
