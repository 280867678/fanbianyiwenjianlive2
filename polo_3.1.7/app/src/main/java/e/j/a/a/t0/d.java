package e.j.a.a.t0;

import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.b0;
import e.j.a.a.c0;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* compiled from: MappingTrackSelector.java */
/* loaded from: classes.dex */
public abstract class d extends h {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public a f10604b;

    /* compiled from: MappingTrackSelector.java */
    /* loaded from: classes.dex */
    public static final class a {
        @Deprecated

        /* renamed from: a  reason: collision with root package name */
        public final int f10605a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10606b;

        /* renamed from: c  reason: collision with root package name */
        public final int[] f10607c;

        /* renamed from: d  reason: collision with root package name */
        public final TrackGroupArray[] f10608d;

        /* renamed from: e  reason: collision with root package name */
        public final int[] f10609e;

        /* renamed from: f  reason: collision with root package name */
        public final int[][][] f10610f;

        /* renamed from: g  reason: collision with root package name */
        public final TrackGroupArray f10611g;

        public a(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f10607c = iArr;
            this.f10608d = trackGroupArrayArr;
            this.f10610f = iArr3;
            this.f10609e = iArr2;
            this.f10611g = trackGroupArray;
            this.f10606b = iArr.length;
            this.f10605a = this.f10606b;
        }

        public int a() {
            return this.f10606b;
        }

        public TrackGroupArray b(int i2) {
            return this.f10608d[i2];
        }

        public TrackGroupArray c() {
            return this.f10611g;
        }

        public int a(int i2) {
            return this.f10607c[i2];
        }

        public int b(int i2, int i3, int i4) {
            return this.f10610f[i2][i3][i4] & 7;
        }

        @Deprecated
        public int a(int i2, int i3, int i4) {
            return b(i2, i3, i4);
        }

        @Deprecated
        public TrackGroupArray b() {
            return c();
        }

        public int a(int i2, int i3, boolean z) {
            int i4 = this.f10608d[i2].a(i3).f2518b;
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
                String str2 = this.f10608d[i2].a(i3).a(iArr[i6]).f2379h;
                i4++;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !i0.a((Object) str, (Object) str2);
                }
                i5 = Math.min(i5, this.f10610f[i2][i3][i6] & 24);
            }
            return z ? Math.min(i5, this.f10609e[i2]) : i5;
        }
    }

    public abstract Pair<c0[], f[]> a(a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    @Override // e.j.a.a.t0.h
    public final void a(Object obj) {
        this.f10604b = (a) obj;
    }

    @Nullable
    public final a b() {
        return this.f10604b;
    }

    @Override // e.j.a.a.t0.h
    public final i a(b0[] b0VarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException {
        int[] iArr = new int[b0VarArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[b0VarArr.length + 1];
        int[][][] iArr2 = new int[b0VarArr.length + 1][];
        for (int i2 = 0; i2 < trackGroupArr.length; i2++) {
            int i3 = trackGroupArray.f2522b;
            trackGroupArr[i2] = new TrackGroup[i3];
            iArr2[i2] = new int[i3];
        }
        int[] a2 = a(b0VarArr);
        for (int i4 = 0; i4 < trackGroupArray.f2522b; i4++) {
            TrackGroup a3 = trackGroupArray.a(i4);
            int a4 = a(b0VarArr, a3);
            int[] a5 = a4 == b0VarArr.length ? new int[a3.f2518b] : a(b0VarArr[a4], a3);
            int i5 = iArr[a4];
            trackGroupArr[a4][i5] = a3;
            iArr2[a4][i5] = a5;
            iArr[a4] = iArr[a4] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[b0VarArr.length];
        int[] iArr3 = new int[b0VarArr.length];
        for (int i6 = 0; i6 < b0VarArr.length; i6++) {
            int i7 = iArr[i6];
            trackGroupArrayArr[i6] = new TrackGroupArray((TrackGroup[]) i0.a(trackGroupArr[i6], i7));
            iArr2[i6] = (int[][]) i0.a(iArr2[i6], i7);
            iArr3[i6] = b0VarArr[i6].getTrackType();
        }
        a aVar = new a(iArr3, trackGroupArrayArr, a2, iArr2, new TrackGroupArray((TrackGroup[]) i0.a(trackGroupArr[b0VarArr.length], iArr[b0VarArr.length])));
        Pair<c0[], f[]> a6 = a(aVar, iArr2, a2);
        return new i((c0[]) a6.first, (f[]) a6.second, aVar);
    }

    public static int a(b0[] b0VarArr, TrackGroup trackGroup) throws ExoPlaybackException {
        int length = b0VarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b0VarArr.length) {
            b0 b0Var = b0VarArr[i2];
            int i4 = length;
            for (int i5 = 0; i5 < trackGroup.f2518b; i5++) {
                int a2 = b0Var.a(trackGroup.a(i5)) & 7;
                if (a2 > i3) {
                    if (a2 == 4) {
                        return i2;
                    }
                    i4 = i2;
                    i3 = a2;
                }
            }
            i2++;
            length = i4;
            i3 = i3;
        }
        return length;
    }

    public static int[] a(b0 b0Var, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.f2518b];
        for (int i2 = 0; i2 < trackGroup.f2518b; i2++) {
            iArr[i2] = b0Var.a(trackGroup.a(i2));
        }
        return iArr;
    }

    public static int[] a(b0[] b0VarArr) throws ExoPlaybackException {
        int[] iArr = new int[b0VarArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr[i2] = b0VarArr[i2].l();
        }
        return iArr;
    }
}
