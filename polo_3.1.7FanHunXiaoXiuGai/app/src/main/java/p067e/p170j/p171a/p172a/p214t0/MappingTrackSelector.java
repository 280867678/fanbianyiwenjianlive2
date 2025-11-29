package p067e.p170j.p171a.p172a.p214t0;

import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.RendererCapabilities;
import p067e.p170j.p171a.p172a.RendererConfiguration;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.t0.d */
/* loaded from: classes.dex */
public abstract class MappingTrackSelector extends TrackSelector {
    @Nullable

    /* renamed from: b */
    public C4603a f16096b;

    /* compiled from: MappingTrackSelector.java */
    /* renamed from: e.j.a.a.t0.d$a */
    /* loaded from: classes.dex */
    public static final class C4603a {
        @Deprecated

        /* renamed from: a */
        public final int f16097a;

        /* renamed from: b */
        public final int f16098b;

        /* renamed from: c */
        public final int[] f16099c;

        /* renamed from: d */
        public final TrackGroupArray[] f16100d;

        /* renamed from: e */
        public final int[] f16101e;

        /* renamed from: f */
        public final int[][][] f16102f;

        /* renamed from: g */
        public final TrackGroupArray f16103g;

        public C4603a(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f16099c = iArr;
            this.f16100d = trackGroupArrayArr;
            this.f16102f = iArr3;
            this.f16101e = iArr2;
            this.f16103g = trackGroupArray;
            this.f16098b = iArr.length;
            this.f16097a = this.f16098b;
        }

        /* renamed from: a */
        public int m6665a() {
            return this.f16098b;
        }

        /* renamed from: b */
        public TrackGroupArray m6659b(int i) {
            return this.f16100d[i];
        }

        /* renamed from: c */
        public TrackGroupArray m6657c() {
            return this.f16103g;
        }

        /* renamed from: a */
        public int m6664a(int i) {
            return this.f16099c[i];
        }

        /* renamed from: b */
        public int m6658b(int i, int i2, int i3) {
            return this.f16102f[i][i2][i3] & 7;
        }

        @Deprecated
        /* renamed from: a */
        public int m6663a(int i, int i2, int i3) {
            return m6658b(i, i2, i3);
        }

        @Deprecated
        /* renamed from: b */
        public TrackGroupArray m6660b() {
            return m6657c();
        }

        /* renamed from: a */
        public int m6662a(int i, int i2, boolean z) {
            int i3 = this.f16100d[i].m19093a(i2).f3514b;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int b = m6658b(i, i2, i5);
                if (b == 4 || (z && b == 3)) {
                    i4++;
                    iArr[i4] = i5;
                }
            }
            return m6661a(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* renamed from: a */
        public int m6661a(int i, int i2, int[] iArr) {
            String str = null;
            boolean z = false;
            int i3 = 0;
            int i4 = 16;
            for (int i5 = 0; i5 < iArr.length; i5++) {
                String str2 = this.f16100d[i].m19093a(i2).m19095a(iArr[i5]).f3250h;
                i3++;
                if (i3 == 0) {
                    str = str2;
                } else {
                    z |= !C4643i0.m6264a((Object) str, (Object) str2);
                }
                i4 = Math.min(i4, this.f16102f[i][i2][i5] & 24);
            }
            return z ? Math.min(i4, this.f16101e[i]) : i4;
        }
    }

    /* renamed from: a */
    public abstract Pair<RendererConfiguration[], AbstractC4604f[]> mo6669a(C4603a aVar, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    @Override // p067e.p170j.p171a.p172a.p214t0.TrackSelector
    /* renamed from: a */
    public final void mo6632a(Object obj) {
        this.f16096b = (C4603a) obj;
    }

    @Nullable
    /* renamed from: b */
    public final C4603a m6666b() {
        return this.f16096b;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.TrackSelector
    /* renamed from: a */
    public final TrackSelectorResult mo6631a(RendererCapabilities[] b0VarArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException {
        int[] iArr = new int[b0VarArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[b0VarArr.length + 1];
        int[][][] iArr2 = new int[b0VarArr.length + 1][];
        for (int i = 0; i < trackGroupArr.length; i++) {
            int i2 = trackGroupArray.f3518b;
            trackGroupArr[i] = new TrackGroup[i2];
            iArr2[i] = new int[i2];
        }
        int[] a = m6668a(b0VarArr);
        for (int i3 = 0; i3 < trackGroupArray.f3518b; i3++) {
            TrackGroup a2 = trackGroupArray.m19093a(i3);
            int a3 = m6667a(b0VarArr, a2);
            int[] a4 = a3 == b0VarArr.length ? new int[a2.f3514b] : m6670a(b0VarArr[a3], a2);
            int i4 = iArr[a3];
            trackGroupArr[a3][i4] = a2;
            iArr2[a3][i4] = a4;
            iArr[a3] = iArr[a3] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[b0VarArr.length];
        int[] iArr3 = new int[b0VarArr.length];
        for (int i5 = 0; i5 < b0VarArr.length; i5++) {
            int i6 = iArr[i5];
            trackGroupArrayArr[i5] = new TrackGroupArray((TrackGroup[]) C4643i0.m6246a(trackGroupArr[i5], i6));
            iArr2[i5] = (int[][]) C4643i0.m6246a(iArr2[i5], i6);
            iArr3[i5] = b0VarArr[i5].getTrackType();
        }
        C4603a aVar = new C4603a(iArr3, trackGroupArrayArr, a, iArr2, new TrackGroupArray((TrackGroup[]) C4643i0.m6246a(trackGroupArr[b0VarArr.length], iArr[b0VarArr.length])));
        Pair<RendererConfiguration[], AbstractC4604f[]> a5 = mo6669a(aVar, iArr2, a);
        return new TrackSelectorResult((RendererConfiguration[]) a5.first, (AbstractC4604f[]) a5.second, aVar);
    }

    /* renamed from: a */
    public static int m6667a(RendererCapabilities[] b0VarArr, TrackGroup trackGroup) throws ExoPlaybackException {
        int length = b0VarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < b0VarArr.length) {
            RendererCapabilities b0Var = b0VarArr[i];
            int i3 = length;
            for (int i4 = 0; i4 < trackGroup.f3514b; i4++) {
                int a = b0Var.mo5976a(trackGroup.m19095a(i4)) & 7;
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
    public static int[] m6670a(RendererCapabilities b0Var, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.f3514b];
        for (int i = 0; i < trackGroup.f3514b; i++) {
            iArr[i] = b0Var.mo5976a(trackGroup.m19095a(i));
        }
        return iArr;
    }

    /* renamed from: a */
    public static int[] m6668a(RendererCapabilities[] b0VarArr) throws ExoPlaybackException {
        int[] iArr = new int[b0VarArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = b0VarArr[i].mo8812l();
        }
        return iArr;
    }
}
