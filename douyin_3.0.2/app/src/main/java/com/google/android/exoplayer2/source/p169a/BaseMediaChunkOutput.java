package com.google.android.exoplayer2.source.p169a;

import android.util.Log;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.p169a.ChunkExtractorWrapper;

/* renamed from: com.google.android.exoplayer2.source.a.b */
/* loaded from: classes.dex */
public final class BaseMediaChunkOutput implements ChunkExtractorWrapper.AbstractC2273b {

    /* renamed from: a */
    private static final String f15764a = "BaseMediaChunkOutput";

    /* renamed from: b */
    private final int[] f15765b;

    /* renamed from: c */
    private final SampleQueue[] f15766c;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] wVarArr) {
        this.f15765b = iArr;
        this.f15766c = wVarArr;
    }

    @Override // com.google.android.exoplayer2.source.p169a.ChunkExtractorWrapper.AbstractC2273b
    /* renamed from: a */
    public TrackOutput mo22194a(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f15765b;
            if (i3 >= iArr.length) {
                Log.e(f15764a, "Unmatched track of type: " + i2);
                return new DummyTrackOutput();
            } else if (i2 == iArr[i3]) {
                return this.f15766c[i3];
            } else {
                i3++;
            }
        }
    }

    /* renamed from: a */
    public int[] m22201a() {
        int[] iArr = new int[this.f15766c.length];
        int i = 0;
        while (true) {
            SampleQueue[] wVarArr = this.f15766c;
            if (i >= wVarArr.length) {
                return iArr;
            }
            if (wVarArr[i] != null) {
                iArr[i] = wVarArr[i].m21370c();
            }
            i++;
        }
    }

    /* renamed from: a */
    public void m22200a(long j) {
        SampleQueue[] wVarArr;
        for (SampleQueue wVar : this.f15766c) {
            if (wVar != null) {
                wVar.m21388a(j);
            }
        }
    }
}
