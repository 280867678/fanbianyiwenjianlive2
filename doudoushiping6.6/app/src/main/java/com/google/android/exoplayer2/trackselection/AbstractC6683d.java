package com.google.android.exoplayer2.trackselection;

import android.support.annotation.AbstractC0209ag;
import android.util.Pair;
import com.google.android.exoplayer2.AbstractC5951aa;
import com.google.android.exoplayer2.C5952ab;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.trackselection.d */
/* loaded from: classes4.dex */
public abstract class AbstractC6683d extends AbstractC6690h {
    @AbstractC0209ag

    /* renamed from: a */
    private C6684a f21824a;

    /* renamed from: a */
    protected abstract Pair<C5952ab[], AbstractC6687f[]> mo48356a(C6684a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    /* renamed from: com.google.android.exoplayer2.trackselection.d$a */
    /* loaded from: classes4.dex */
    public static final class C6684a {

        /* renamed from: a */
        public static final int f21825a = 0;

        /* renamed from: b */
        public static final int f21826b = 1;

        /* renamed from: c */
        public static final int f21827c = 2;

        /* renamed from: d */
        public static final int f21828d = 3;
        @Deprecated

        /* renamed from: e */
        public final int f21829e;

        /* renamed from: f */
        private final int f21830f;

        /* renamed from: g */
        private final int[] f21831g;

        /* renamed from: h */
        private final TrackGroupArray[] f21832h;

        /* renamed from: i */
        private final int[] f21833i;

        /* renamed from: j */
        private final int[][][] f21834j;

        /* renamed from: k */
        private final TrackGroupArray f21835k;

        C6684a(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f21831g = iArr;
            this.f21832h = trackGroupArrayArr;
            this.f21834j = iArr3;
            this.f21833i = iArr2;
            this.f21835k = trackGroupArray;
            this.f21830f = iArr.length;
            this.f21829e = this.f21830f;
        }

        /* renamed from: a */
        public int m48352a() {
            return this.f21830f;
        }

        /* renamed from: a */
        public int m48351a(int i) {
            return this.f21831g[i];
        }

        /* renamed from: b */
        public TrackGroupArray m48346b(int i) {
            return this.f21832h[i];
        }

        /* renamed from: c */
        public int m48343c(int i) {
            int i2;
            int[][] iArr = this.f21834j[i];
            int i3 = 0;
            int i4 = 0;
            while (i3 < iArr.length) {
                int i5 = i4;
                for (int i6 = 0; i6 < iArr[i3].length; i6++) {
                    int i7 = iArr[i3][i6] & 7;
                    if (i7 == 3) {
                        i2 = 2;
                    } else if (i7 == 4) {
                        return 3;
                    } else {
                        i2 = 1;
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
        public int m48342d(int i) {
            return m48341e(i);
        }

        /* renamed from: e */
        public int m48341e(int i) {
            int i2 = 0;
            for (int i3 = 0; i3 < this.f21830f; i3++) {
                if (this.f21831g[i3] == i) {
                    i2 = Math.max(i2, m48343c(i3));
                }
            }
            return i2;
        }

        @Deprecated
        /* renamed from: a */
        public int m48350a(int i, int i2, int i3) {
            return m48345b(i, i2, i3);
        }

        /* renamed from: b */
        public int m48345b(int i, int i2, int i3) {
            return this.f21834j[i][i2][i3] & 7;
        }

        /* renamed from: a */
        public int m48349a(int i, int i2, boolean z) {
            int i3 = this.f21832h[i].m49634a(i2).f19900a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int b = m48345b(i, i2, i5);
                if (b == 4 || (z && b == 3)) {
                    i4++;
                    iArr[i4] = i5;
                }
            }
            return m48348a(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: a */
        public int m48348a(int i, int i2, int[] iArr) {
            String str = null;
            boolean z = false;
            int i3 = 0;
            int i4 = 16;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                String str2 = this.f21832h[i].m49634a(i2).m49639a(iArr[i5]).f17199h;
                i3++;
                if (i3 == 0) {
                    str = str2;
                } else {
                    z |= !C6812ad.m47778a((Object) str, (Object) str2);
                }
                i4 = Math.min(i4, this.f21834j[i][i2][i5] & 24);
            }
            return z ? Math.min(i4, this.f21833i[i]) : i4;
        }

        @Deprecated
        /* renamed from: b */
        public TrackGroupArray m48347b() {
            return m48344c();
        }

        /* renamed from: c */
        public TrackGroupArray m48344c() {
            return this.f21835k;
        }
    }

    @AbstractC0209ag
    /* renamed from: d */
    public final C6684a m48353d() {
        return this.f21824a;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6690h
    /* renamed from: a */
    public final void mo48318a(Object obj) {
        this.f21824a = (C6684a) obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6690h
    /* renamed from: a */
    public final C6692i mo48317a(AbstractC5951aa[] aaVarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException {
        int[] iArr = new int[aaVarArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[aaVarArr.length + 1];
        int[][][] iArr2 = new int[aaVarArr.length + 1][];
        for (int i = 0; i < trackGroupArr.length; i++) {
            trackGroupArr[i] = new TrackGroup[trackGroupArray.f19904b];
            iArr2[i] = new int[trackGroupArray.f19904b];
        }
        int[] a = m48355a(aaVarArr);
        for (int i2 = 0; i2 < trackGroupArray.f19904b; i2++) {
            TrackGroup a2 = trackGroupArray.m49634a(i2);
            int a3 = m48354a(aaVarArr, a2);
            int[] a4 = a3 == aaVarArr.length ? new int[a2.f19900a] : m48357a(aaVarArr[a3], a2);
            int i3 = iArr[a3];
            trackGroupArr[a3][i3] = a2;
            iArr2[a3][i3] = a4;
            iArr[a3] = iArr[a3] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[aaVarArr.length];
        int[] iArr3 = new int[aaVarArr.length];
        for (int i4 = 0; i4 < aaVarArr.length; i4++) {
            int i5 = iArr[i4];
            trackGroupArrayArr[i4] = new TrackGroupArray((TrackGroup[]) C6812ad.m47760a(trackGroupArr[i4], i5));
            iArr2[i4] = (int[][]) C6812ad.m47760a(iArr2[i4], i5);
            iArr3[i4] = aaVarArr[i4].mo47358a();
        }
        C6684a aVar = new C6684a(iArr3, trackGroupArrayArr, a, iArr2, new TrackGroupArray((TrackGroup[]) C6812ad.m47760a(trackGroupArr[aaVarArr.length], iArr[aaVarArr.length])));
        Pair<C5952ab[], AbstractC6687f[]> a5 = mo48356a(aVar, iArr2, a);
        return new C6692i((C5952ab[]) a5.first, (AbstractC6687f[]) a5.second, aVar);
    }

    /* renamed from: a */
    private static int m48354a(AbstractC5951aa[] aaVarArr, TrackGroup trackGroup) throws ExoPlaybackException {
        int length = aaVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < aaVarArr.length) {
            AbstractC5951aa aaVar = aaVarArr[i];
            int i3 = i2;
            int i4 = length;
            for (int i5 = 0; i5 < trackGroup.f19900a; i5++) {
                int a = aaVar.mo48449a(trackGroup.m49639a(i5)) & 7;
                if (a > i3) {
                    if (a == 4) {
                        return i;
                    }
                    i4 = i;
                    i3 = a;
                }
            }
            i++;
            length = i4;
            i2 = i3;
        }
        return length;
    }

    /* renamed from: a */
    private static int[] m48357a(AbstractC5951aa aaVar, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.f19900a];
        for (int i = 0; i < trackGroup.f19900a; i++) {
            iArr[i] = aaVar.mo48449a(trackGroup.m49639a(i));
        }
        return iArr;
    }

    /* renamed from: a */
    private static int[] m48355a(AbstractC5951aa[] aaVarArr) throws ExoPlaybackException {
        int[] iArr = new int[aaVarArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = aaVarArr[i].mo48754m();
        }
        return iArr;
    }
}
