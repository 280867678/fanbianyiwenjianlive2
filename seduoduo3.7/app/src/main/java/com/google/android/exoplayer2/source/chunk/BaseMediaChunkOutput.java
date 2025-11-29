package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.util.Log;

/* loaded from: classes.dex */
public final class BaseMediaChunkOutput implements ChunkExtractor.TrackOutputProvider {

    /* renamed from: a */
    public final int[] f16928a;

    /* renamed from: b */
    public final SampleQueue[] f16929b;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] sampleQueueArr) {
        this.f16928a = iArr;
        this.f16929b = sampleQueueArr;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkExtractor.TrackOutputProvider
    /* renamed from: a */
    public TrackOutput mo27899a(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f16928a;
            if (i3 >= iArr.length) {
                StringBuilder sb = new StringBuilder(36);
                sb.append("Unmatched track of type: ");
                sb.append(i2);
                Log.m25596b("BaseMediaChunkOutput", sb.toString());
                return new DummyTrackOutput();
            } else if (i2 == iArr[i3]) {
                return this.f16929b[i3];
            } else {
                i3++;
            }
        }
    }

    /* renamed from: a */
    public int[] m27908a() {
        int[] iArr = new int[this.f16929b.length];
        int i = 0;
        while (true) {
            SampleQueue[] sampleQueueArr = this.f16929b;
            if (i >= sampleQueueArr.length) {
                return iArr;
            }
            iArr[i] = sampleQueueArr[i].m28014k();
            i++;
        }
    }

    /* renamed from: a */
    public void m27907a(long j) {
        for (SampleQueue sampleQueue : this.f16929b) {
            sampleQueue.m28030c(j);
        }
    }
}
