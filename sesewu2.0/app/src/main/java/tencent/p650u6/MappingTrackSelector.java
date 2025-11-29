package tencent.p650u6;

import android.util.Pair;
import java.util.Arrays;
import tencent.p679v4.BaseRenderer;
import tencent.p679v4.RendererCapabilities;
import tencent.p679v4.RendererConfiguration;
import tencent.p679v4.Timeline;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.u6.i */
/* loaded from: classes.dex */
public abstract class MappingTrackSelector extends TrackSelector {

    /* renamed from: c */
    public C5578a f21181c;

    /* compiled from: MappingTrackSelector.java */
    /* renamed from: tencent.u6.i$a */
    /* loaded from: classes.dex */
    public static final class C5578a {

        /* renamed from: a */
        public final int f21182a;

        /* renamed from: b */
        public final String[] f21183b;

        /* renamed from: c */
        public final int[] f21184c;

        /* renamed from: d */
        public final TrackGroupArray[] f21185d;

        /* renamed from: e */
        public final int[] f21186e;

        /* renamed from: f */
        public final int[][][] f21187f;

        /* renamed from: g */
        public final TrackGroupArray f21188g;

        public C5578a(String[] strArr, int[] iArr, TrackGroupArray[] r0VarArr, int[] iArr2, int[][][] iArr3, TrackGroupArray r0Var) {
            this.f21183b = strArr;
            this.f21184c = iArr;
            this.f21185d = r0VarArr;
            this.f21187f = iArr3;
            this.f21186e = iArr2;
            this.f21188g = r0Var;
            this.f21182a = iArr.length;
        }

        /* renamed from: a */
        public int m3089a(int i, int i2, boolean z) {
            int i3 = this.f21185d[i].f27211b[i2].f27205a;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int i6 = this.f21187f[i][i2][i5] & 7;
                if (i6 == 4 || (z && i6 == 3)) {
                    i4++;
                    iArr[i4] = i5;
                }
            }
            int[] copyOf = Arrays.copyOf(iArr, i4);
            int i7 = 16;
            String str = null;
            boolean z2 = false;
            int i8 = 0;
            for (int i9 = 0; i9 < copyOf.length; i9++) {
                String str2 = this.f21185d[i].f27211b[i2].f27206b[copyOf[i9]].f22205l;
                i8++;
                if (i8 == 0) {
                    str = str2;
                } else {
                    z2 |= !C6958m0.m628a(str, str2);
                }
                i7 = Math.min(i7, this.f21187f[i][i2][i9] & 24);
            }
            return z2 ? Math.min(i7, this.f21186e[i]) : i7;
        }

        /* renamed from: b */
        public int m3088b(int i, int i2, int i3) {
            return this.f21187f[i][i2][i3] & 7;
        }
    }

    @Override // tencent.p650u6.TrackSelector
    /* renamed from: a */
    public final void mo3081a(Object obj) {
        this.f21181c = (C5578a) obj;
    }

    @Override // tencent.p650u6.TrackSelector
    /* renamed from: b */
    public final TrackSelectorResult mo3080b(RendererCapabilities[] t1VarArr, TrackGroupArray r0Var, AbstractC7134d0.C7135a aVar, Timeline z1Var) {
        int[] iArr;
        TrackGroupArray r0Var2 = r0Var;
        int i = 1;
        int[] iArr2 = new int[t1VarArr.length + 1];
        int length = t1VarArr.length + 1;
        TrackGroup[][] q0VarArr = new TrackGroup[length];
        int[][][] iArr3 = new int[t1VarArr.length + 1][];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = r0Var2.f27210a;
            q0VarArr[i3] = new TrackGroup[i4];
            iArr3[i3] = new int[i4];
        }
        int length2 = t1VarArr.length;
        int[] iArr4 = new int[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            iArr4[i5] = t1VarArr[i5].mo2715k();
        }
        int i6 = 0;
        while (i6 < r0Var2.f27210a) {
            TrackGroup q0Var = r0Var2.f27211b[i6];
            int i7 = MimeTypes.m569i(q0Var.f27206b[i2].f22205l) == 5 ? i : i2;
            int length3 = t1VarArr.length;
            int i8 = i;
            int i9 = i2;
            int i10 = i9;
            while (i9 < t1VarArr.length) {
                RendererCapabilities t1Var = t1VarArr[i9];
                int i11 = i2;
                while (i2 < q0Var.f27205a) {
                    i11 = Math.max(i11, t1Var.mo2716c(q0Var.f27206b[i2]) & 7);
                    i2++;
                }
                int i12 = iArr2[i9] == 0 ? 1 : 0;
                if (i11 > i10 || (i11 == i10 && i7 != 0 && i8 == 0 && i12 != 0)) {
                    i8 = i12;
                    i10 = i11;
                    length3 = i9;
                }
                i9++;
                i2 = 0;
            }
            if (length3 == t1VarArr.length) {
                iArr = new int[q0Var.f27205a];
            } else {
                RendererCapabilities t1Var2 = t1VarArr[length3];
                int[] iArr5 = new int[q0Var.f27205a];
                for (int i13 = 0; i13 < q0Var.f27205a; i13++) {
                    iArr5[i13] = t1Var2.mo2716c(q0Var.f27206b[i13]);
                }
                iArr = iArr5;
            }
            int i14 = iArr2[length3];
            q0VarArr[length3][i14] = q0Var;
            iArr3[length3][i14] = iArr;
            i = 1;
            iArr2[length3] = iArr2[length3] + 1;
            i6++;
            r0Var2 = r0Var;
            i2 = 0;
        }
        TrackGroupArray[] r0VarArr = new TrackGroupArray[t1VarArr.length];
        String[] strArr = new String[t1VarArr.length];
        int[] iArr6 = new int[t1VarArr.length];
        for (int i15 = 0; i15 < t1VarArr.length; i15++) {
            int i16 = iArr2[i15];
            r0VarArr[i15] = new TrackGroupArray((TrackGroup[]) C6958m0.m641L(q0VarArr[i15], i16));
            iArr3[i15] = (int[][]) C6958m0.m641L(iArr3[i15], i16);
            strArr[i15] = t1VarArr[i15].mo143f();
            iArr6[i15] = ((BaseRenderer) t1VarArr[i15]).f21877a;
        }
        C5578a aVar2 = new C5578a(strArr, iArr6, r0VarArr, iArr4, iArr3, new TrackGroupArray((TrackGroup[]) C6958m0.m641L(q0VarArr[t1VarArr.length], iArr2[t1VarArr.length])));
        Pair<RendererConfiguration[], ExoTrackSelection[]> c = mo3090c(aVar2, iArr3, iArr4, aVar, z1Var);
        return new TrackSelectorResult((RendererConfiguration[]) c.first, (ExoTrackSelection[]) c.second, aVar2);
    }

    /* renamed from: c */
    public abstract Pair<RendererConfiguration[], ExoTrackSelection[]> mo3090c(C5578a aVar, int[][][] iArr, int[] iArr2, AbstractC7134d0.C7135a aVar2, Timeline z1Var);
}
