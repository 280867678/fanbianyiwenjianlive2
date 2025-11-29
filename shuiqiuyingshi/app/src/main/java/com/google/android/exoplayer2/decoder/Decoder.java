package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.decoder.DecoderException;

/* loaded from: classes7.dex */
public interface Decoder<I, O, E extends DecoderException> {
    /* renamed from: dequeueInputBuffer */
    I mo388dequeueInputBuffer() throws DecoderException;

    /* renamed from: dequeueOutputBuffer */
    O mo389dequeueOutputBuffer() throws DecoderException;

    void flush();

    String getName();

    void queueInputBuffer(I i) throws DecoderException;

    void release();
}
