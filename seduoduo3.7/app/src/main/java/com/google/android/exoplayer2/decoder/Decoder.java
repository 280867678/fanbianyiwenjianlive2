package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;

/* loaded from: classes.dex */
public interface Decoder<I, O, E extends DecoderException> {
    @Nullable
    /* renamed from: a */
    O mo26857a() throws DecoderException;

    /* renamed from: a */
    void mo26852a(I i) throws DecoderException;

    @Nullable
    /* renamed from: b */
    I mo26851b() throws DecoderException;

    void flush();

    String getName();

    void release();
}
