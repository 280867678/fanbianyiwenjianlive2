package p067e.p170j.p171a.p172a.p196r0.p198i0;

import p067e.p170j.p171a.p172a.p179m0.DummyTrackOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p196r0.SampleQueue;
import p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkExtractorWrapper;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.r0.i0.c */
/* loaded from: classes.dex */
public final class BaseMediaChunkOutput implements ChunkExtractorWrapper.AbstractC4502b {

    /* renamed from: a */
    public final int[] f14978a;

    /* renamed from: b */
    public final SampleQueue[] f14979b;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] c0VarArr) {
        this.f14978a = iArr;
        this.f14979b = c0VarArr;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.p198i0.ChunkExtractorWrapper.AbstractC4502b
    /* renamed from: a */
    public TrackOutput mo7557a(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f14978a;
            if (i3 >= iArr.length) {
                C4646o.m6185b("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new DummyTrackOutput();
            } else if (i2 == iArr[i3]) {
                return this.f14979b[i3];
            } else {
                i3++;
            }
        }
    }

    /* renamed from: a */
    public int[] m7567a() {
        int[] iArr = new int[this.f14979b.length];
        int i = 0;
        while (true) {
            SampleQueue[] c0VarArr = this.f14979b;
            if (i >= c0VarArr.length) {
                return iArr;
            }
            if (c0VarArr[i] != null) {
                iArr[i] = c0VarArr[i].m7590i();
            }
            i++;
        }
    }

    /* renamed from: a */
    public void m7566a(long j) {
        SampleQueue[] c0VarArr;
        for (SampleQueue c0Var : this.f14979b) {
            if (c0Var != null) {
                c0Var.m7598c(j);
            }
        }
    }
}
