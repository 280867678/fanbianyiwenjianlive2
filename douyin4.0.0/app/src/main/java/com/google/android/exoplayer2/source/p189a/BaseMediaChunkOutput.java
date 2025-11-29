package com.google.android.exoplayer2.source.p189a;

import android.util.Log;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.p189a.ChunkExtractorWrapper;

/* renamed from: com.google.android.exoplayer2.source.a.b */
/* loaded from: classes.dex */
public final class BaseMediaChunkOutput implements ChunkExtractorWrapper.AbstractC2635b {

    /* renamed from: a */
    private static final String f17790a = "BaseMediaChunkOutput";

    /* renamed from: b */
    private final int[] f17791b;

    /* renamed from: c */
    private final SampleQueue[] f17792c;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] wVarArr) {
        this.f17791b = iArr;
        this.f17792c = wVarArr;
    }

    @Override // com.google.android.exoplayer2.source.p189a.ChunkExtractorWrapper.AbstractC2635b
    /* renamed from: a */
    public TrackOutput mo24779a(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f17791b;
            if (i3 >= iArr.length) {
                Log.e(f17790a, "Unmatched track of type: " + i2);
                return new DummyTrackOutput();
            } else if (i2 == iArr[i3]) {
                return this.f17792c[i3];
            } else {
                i3++;
            }
        }
    }

    /* renamed from: a */
    public int[] m24786a() {
        int[] iArr = new int[this.f17792c.length];
        int i = 0;
        while (true) {
            SampleQueue[] wVarArr = this.f17792c;
            if (i >= wVarArr.length) {
                return iArr;
            }
            if (wVarArr[i] != null) {
                iArr[i] = wVarArr[i].m23955c();
            }
            i++;
        }
    }

    /* renamed from: a */
    public void m24785a(long j) {
        SampleQueue[] wVarArr;
        for (SampleQueue wVar : this.f17792c) {
            if (wVar != null) {
                wVar.m23973a(j);
            }
        }
    }
}
