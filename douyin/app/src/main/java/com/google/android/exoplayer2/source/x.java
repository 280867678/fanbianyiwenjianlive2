package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.l;
import java.io.IOException;

/* compiled from: SampleStream.java */
/* loaded from: classes.dex */
public interface x {
    int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z);

    void a() throws IOException;

    int d(long j);

    boolean isReady();
}
