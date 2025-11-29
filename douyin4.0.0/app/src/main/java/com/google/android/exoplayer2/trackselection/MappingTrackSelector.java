package com.google.android.exoplayer2.trackselection;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.trackselection.d */
/* loaded from: classes.dex */
public abstract class MappingTrackSelector extends TrackSelector {
    @Nullable

    /* renamed from: a */
    private C2798a f19707a;

    /* renamed from: a */
    protected abstract Pair<RendererConfiguration[], TrackSelection[]> mo23518a(C2798a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    /* compiled from: MappingTrackSelector.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.d$a */
    /* loaded from: classes.dex */
    public static final class C2798a {

        /* renamed from: a */
        public static final int f19708a = 0;

        /* renamed from: b */
        public static final int f19709b = 1;

        /* renamed from: c */
        public static final int f19710c = 2;

        /* renamed from: d */
        public static final int f19711d = 3;
        @Deprecated

        /* renamed from: e */
        public final int f19712e;

        /* renamed from: f */
        private final int f19713f;

        /* renamed from: g */
        private final int[] f19714g;

        /* renamed from: h */
        private final TrackGroupArray[] f19715h;

        /* renamed from: i */
        private final int[] f19716i;

        /* renamed from: j */
        private final int[][][] f19717j;

        /* renamed from: k */
        private final TrackGroupArray f19718k;

        C2798a(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f19714g = iArr;
            this.f19715h = trackGroupArrayArr;
            this.f19717j = iArr3;
            this.f19716i = iArr2;
            this.f19718k = trackGroupArray;
            this.f19713f = iArr.length;
            this.f19712e = this.f19713f;
        }

        /* renamed from: a */
        public int m23513a() {
            return this.f19713f;
        }

        /* renamed from: a */
        public int m23512a(int i) {
            return this.f19714g[i];
        }

        /* renamed from: b */
        public TrackGroupArray m23507b(int i) {
            return this.f19715h[i];
        }

        /* renamed from: c */
        public int m23504c(int i) {
            int i2;
            int[][] iArr = this.f19717j[i];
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
        public int m23503d(int i) {
            return m23502e(i);
        }

        /* renamed from: e */
        public int m23502e(int i) {
            int i2 = 0;
            for (int i3 = 0; i3 < this.f19713f; i3++) {
                if (this.f19714g[i3] == i) {
                    i2 = Math.max(i2, m23504c(i3));
                }
            }
            return i2;
        }

        @Deprecated
        /* renamed from: a */
        public int m23511a(int i, int i2, int i3) {
            return m23506b(i, i2, i3);
        }

        /* renamed from: b */
        public int m23506b(int i, int i2, int i3) {
            return this.f19717j[i][i2][i3] & 7;
        }

        /* renamed from: a */
        public int m23510a(int i, int i2, boolean z) {
            int i3 = this.f19715h[i].m24795a(i2).f17777a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int b = m23506b(i, i2, i5);
                if (b == 4 || (z && b == 3)) {
                    i4++;
                    iArr[i4] = i5;
                }
            }
            return m23509a(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: a */
        public int m23509a(int i, int i2, int[] iArr) {
            String str = null;
            boolean z = false;
            int i3 = 0;
            int i4 = 16;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                String str2 = this.f19715h[i].m24795a(i2).m24800a(iArr[i5]).f15213h;
                i3++;
                if (i3 == 0) {
                    str = str2;
                } else {
                    z |= !C2855ab.m22955a((Object) str, (Object) str2);
                }
                i4 = Math.min(i4, this.f19717j[i][i2][i5] & 24);
            }
            return z ? Math.min(i4, this.f19716i[i]) : i4;
        }

        @Deprecated
        /* renamed from: b */
        public TrackGroupArray m23508b() {
            return m23505c();
        }

        /* renamed from: c */
        public TrackGroupArray m23505c() {
            return this.f19718k;
        }
    }

    @Nullable
    /* renamed from: d */
    public final C2798a m23514d() {
        return this.f19707a;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* renamed from: a */
    public final void mo23479a(Object obj) {
        this.f19707a = (C2798a) obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* renamed from: a */
    public final TrackSelectorResult mo23478a(RendererCapabilities[] xVarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException {
        int[] iArr = new int[xVarArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[xVarArr.length + 1];
        int[][][] iArr2 = new int[xVarArr.length + 1][];
        for (int i = 0; i < trackGroupArr.length; i++) {
            trackGroupArr[i] = new TrackGroup[trackGroupArray.f17781b];
            iArr2[i] = new int[trackGroupArray.f17781b];
        }
        int[] a = m23516a(xVarArr);
        for (int i2 = 0; i2 < trackGroupArray.f17781b; i2++) {
            TrackGroup a2 = trackGroupArray.m24795a(i2);
            int a3 = m23515a(xVarArr, a2);
            int[] a4 = a3 == xVarArr.length ? new int[a2.f17777a] : m23517a(xVarArr[a3], a2);
            int i3 = iArr[a3];
            trackGroupArr[a3][i3] = a2;
            iArr2[a3][i3] = a4;
            iArr[a3] = iArr[a3] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[xVarArr.length];
        int[] iArr3 = new int[xVarArr.length];
        for (int i4 = 0; i4 < xVarArr.length; i4++) {
            int i5 = iArr[i4];
            trackGroupArrayArr[i4] = new TrackGroupArray((TrackGroup[]) C2855ab.m22937a(trackGroupArr[i4], i5));
            iArr2[i4] = (int[][]) C2855ab.m22937a(iArr2[i4], i5);
            iArr3[i4] = xVarArr[i4].mo22582a();
        }
        C2798a aVar = new C2798a(iArr3, trackGroupArrayArr, a, iArr2, new TrackGroupArray((TrackGroup[]) C2855ab.m22937a(trackGroupArr[xVarArr.length], iArr[xVarArr.length])));
        Pair<RendererConfiguration[], TrackSelection[]> a5 = mo23518a(aVar, iArr2, a);
        return new TrackSelectorResult((RendererConfiguration[]) a5.first, (TrackSelection[]) a5.second, aVar);
    }

    /* renamed from: a */
    private static int m23515a(RendererCapabilities[] xVarArr, TrackGroup trackGroup) throws ExoPlaybackException {
        int length = xVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < xVarArr.length) {
            RendererCapabilities xVar = xVarArr[i];
            int i3 = length;
            for (int i4 = 0; i4 < trackGroup.f17777a; i4++) {
                int a = xVar.mo22581a(trackGroup.m24800a(i4)) & 7;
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
    private static int[] m23517a(RendererCapabilities xVar, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.f17777a];
        for (int i = 0; i < trackGroup.f17777a; i++) {
            iArr[i] = xVar.mo22581a(trackGroup.m24800a(i));
        }
        return iArr;
    }

    /* renamed from: a */
    private static int[] m23516a(RendererCapabilities[] xVarArr) throws ExoPlaybackException {
        int[] iArr = new int[xVarArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = xVarArr[i].mo22580m();
        }
        return iArr;
    }
}
