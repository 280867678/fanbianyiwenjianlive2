package com.google.android.exoplayer2.trackselection;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.v;
import com.google.android.exoplayer2.w;
import java.util.Arrays;

/* compiled from: MappingTrackSelector.java */
/* loaded from: classes.dex */
public abstract class d extends h {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f5458b;

    /* compiled from: MappingTrackSelector.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static final int h = 0;
        public static final int i = 1;
        public static final int j = 2;
        public static final int k = 3;
        @Deprecated

        /* renamed from: a  reason: collision with root package name */
        public final int f5459a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5460b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f5461c;

        /* renamed from: d  reason: collision with root package name */
        private final TrackGroupArray[] f5462d;
        private final int[] e;
        private final int[][][] f;
        private final TrackGroupArray g;

        a(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f5461c = iArr;
            this.f5462d = trackGroupArrayArr;
            this.f = iArr3;
            this.e = iArr2;
            this.g = trackGroupArray;
            this.f5460b = iArr.length;
            this.f5459a = this.f5460b;
        }

        public int a() {
            return this.f5460b;
        }

        public int b(int i2) {
            return this.f5461c[i2];
        }

        public TrackGroupArray c(int i2) {
            return this.f5462d[i2];
        }

        @Deprecated
        public int d(int i2) {
            return e(i2);
        }

        public int e(int i2) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f5460b; i4++) {
                if (this.f5461c[i4] == i2) {
                    i3 = Math.max(i3, a(i4));
                }
            }
            return i3;
        }

        public int a(int i2) {
            int i3;
            int[][] iArr = this.f[i2];
            int i4 = 0;
            int i5 = 0;
            while (i4 < iArr.length) {
                int i6 = i5;
                for (int i7 = 0; i7 < iArr[i4].length; i7++) {
                    int i8 = iArr[i4][i7] & 7;
                    if (i8 == 3) {
                        i3 = 2;
                    } else if (i8 == 4) {
                        return 3;
                    } else {
                        i3 = 1;
                    }
                    i6 = Math.max(i6, i3);
                }
                i4++;
                i5 = i6;
            }
            return i5;
        }

        public int b(int i2, int i3, int i4) {
            return this.f[i2][i3][i4] & 7;
        }

        public TrackGroupArray c() {
            return this.g;
        }

        @Deprecated
        public TrackGroupArray b() {
            return c();
        }

        @Deprecated
        public int a(int i2, int i3, int i4) {
            return b(i2, i3, i4);
        }

        public int a(int i2, int i3, boolean z) {
            int i4 = this.f5462d[i2].a(i3).o0;
            int[] iArr = new int[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                int b2 = b(i2, i3, i6);
                if (b2 == 4 || (z && b2 == 3)) {
                    i5++;
                    iArr[i5] = i6;
                }
            }
            return a(i2, i3, Arrays.copyOf(iArr, i5));
        }

        public int a(int i2, int i3, int[] iArr) {
            String str = null;
            boolean z = false;
            int i4 = 0;
            int i5 = 16;
            for (int i6 = 0; i6 < iArr.length; i6++) {
                String str2 = this.f5462d[i2].a(i3).a(iArr[i6]).t0;
                i4++;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !b0.a((Object) str, (Object) str2);
                }
                i5 = Math.min(i5, this.f[i2][i3][i6] & 24);
            }
            return z ? Math.min(i5, this.e[i2]) : i5;
        }
    }

    protected abstract Pair<w[], f[]> a(a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    @Override // com.google.android.exoplayer2.trackselection.h
    public final void a(Object obj) {
        this.f5458b = (a) obj;
    }

    @Nullable
    public final a b() {
        return this.f5458b;
    }

    @Override // com.google.android.exoplayer2.trackselection.h
    public final i a(v[] vVarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException {
        int[] iArr = new int[vVarArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[vVarArr.length + 1];
        int[][][] iArr2 = new int[vVarArr.length + 1][];
        for (int i = 0; i < trackGroupArr.length; i++) {
            int i2 = trackGroupArray.o0;
            trackGroupArr[i] = new TrackGroup[i2];
            iArr2[i] = new int[i2];
        }
        int[] a2 = a(vVarArr);
        for (int i3 = 0; i3 < trackGroupArray.o0; i3++) {
            TrackGroup a3 = trackGroupArray.a(i3);
            int a4 = a(vVarArr, a3);
            int[] a5 = a4 == vVarArr.length ? new int[a3.o0] : a(vVarArr[a4], a3);
            int i4 = iArr[a4];
            trackGroupArr[a4][i4] = a3;
            iArr2[a4][i4] = a5;
            iArr[a4] = iArr[a4] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[vVarArr.length];
        int[] iArr3 = new int[vVarArr.length];
        for (int i5 = 0; i5 < vVarArr.length; i5++) {
            int i6 = iArr[i5];
            trackGroupArrayArr[i5] = new TrackGroupArray((TrackGroup[]) b0.a(trackGroupArr[i5], i6));
            iArr2[i5] = (int[][]) b0.a(iArr2[i5], i6);
            iArr3[i5] = vVarArr[i5].d();
        }
        a aVar = new a(iArr3, trackGroupArrayArr, a2, iArr2, new TrackGroupArray((TrackGroup[]) b0.a(trackGroupArr[vVarArr.length], iArr[vVarArr.length])));
        Pair<w[], f[]> a6 = a(aVar, iArr2, a2);
        return new i((w[]) a6.first, (f[]) a6.second, aVar);
    }

    private static int a(v[] vVarArr, TrackGroup trackGroup) throws ExoPlaybackException {
        int length = vVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < vVarArr.length) {
            v vVar = vVarArr[i];
            int i3 = length;
            for (int i4 = 0; i4 < trackGroup.o0; i4++) {
                int a2 = vVar.a(trackGroup.a(i4)) & 7;
                if (a2 > i2) {
                    if (a2 == 4) {
                        return i;
                    }
                    i3 = i;
                    i2 = a2;
                }
            }
            i++;
            length = i3;
            i2 = i2;
        }
        return length;
    }

    private static int[] a(v vVar, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.o0];
        for (int i = 0; i < trackGroup.o0; i++) {
            iArr[i] = vVar.a(trackGroup.a(i));
        }
        return iArr;
    }

    private static int[] a(v[] vVarArr) throws ExoPlaybackException {
        int[] iArr = new int[vVarArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = vVarArr[i].m();
        }
        return iArr;
    }
}
