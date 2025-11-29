package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.x */
/* loaded from: classes.dex */
public interface SampleStream {
    /* renamed from: a */
    int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z);

    /* renamed from: a_ */
    int mo23934a_(long j);

    /* renamed from: b */
    boolean mo23933b();

    /* renamed from: c */
    void mo23932c() throws IOException;
}
