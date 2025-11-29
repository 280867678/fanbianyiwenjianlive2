package tencent.p057b6;

import android.util.Log;
import tencent.p057b6.ChunkExtractor;
import tencent.p120d5.DummyTrackOutput;
import tencent.p120d5.TrackOutput;
import tencent.p804z5.SampleQueue;

/* renamed from: tencent.b6.d */
/* loaded from: classes.dex */
public final class BaseMediaChunkOutput implements ChunkExtractor.AbstractC1037b {

    /* renamed from: a */
    public final int[] f5865a;

    /* renamed from: b */
    public final SampleQueue[] f5866b;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] k0VarArr) {
        this.f5865a = iArr;
        this.f5866b = k0VarArr;
    }

    /* renamed from: a */
    public void m9734a(long j) {
        SampleQueue[] k0VarArr;
        for (SampleQueue k0Var : this.f5866b) {
            if (k0Var.f27126G != j) {
                k0Var.f27126G = j;
                k0Var.f27120A = true;
            }
        }
    }

    /* renamed from: b */
    public TrackOutput m9733b(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f5865a;
            if (i3 >= iArr.length) {
                StringBuilder sb = new StringBuilder(36);
                sb.append("Unmatched track of type: ");
                sb.append(i2);
                Log.e("BaseMediaChunkOutput", sb.toString());
                return new DummyTrackOutput();
            } else if (i2 == iArr[i3]) {
                return this.f5866b[i3];
            } else {
                i3++;
            }
        }
    }
}
