package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.x */
/* loaded from: classes.dex */
public interface SampleStream {
    /* renamed from: a */
    int mo21350a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z);

    /* renamed from: a_ */
    int mo21349a_(long j);

    /* renamed from: b */
    boolean mo21348b();

    /* renamed from: c */
    void mo21347c() throws IOException;
}
