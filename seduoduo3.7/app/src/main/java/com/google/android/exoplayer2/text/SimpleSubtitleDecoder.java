package com.google.android.exoplayer2.text;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import com.google.android.exoplayer2.decoder.SimpleDecoder;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {

    /* renamed from: n */
    public final String f18045n;

    public SimpleSubtitleDecoder(String str) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        this.f18045n = str;
        m29576a(1024);
    }

    /* renamed from: a */
    public abstract Subtitle mo26623a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException;

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    /* renamed from: a */
    public void mo26856a(long j) {
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public final String getName() {
        return this.f18045n;
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    /* renamed from: d  reason: avoid collision after fix types in other method */
    public final SubtitleInputBuffer mo26954d() {
        return new SubtitleInputBuffer();
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    /* renamed from: e  reason: avoid collision after fix types in other method */
    public final SubtitleOutputBuffer mo26953e() {
        return new SimpleSubtitleOutputBuffer(new OutputBuffer.Owner() { // from class: c.b.a.a.k.a
            @Override // com.google.android.exoplayer2.decoder.OutputBuffer.Owner
            /* renamed from: a */
            public final void mo29577a(OutputBuffer outputBuffer) {
                SimpleSubtitleDecoder.this.m29574a((SimpleSubtitleDecoder) ((SubtitleOutputBuffer) outputBuffer));
            }
        });
    }

    @Override // com.google.android.exoplayer2.decoder.SimpleDecoder
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final SubtitleDecoderException mo26955a(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final SubtitleDecoderException mo26957a(SubtitleInputBuffer subtitleInputBuffer, SubtitleOutputBuffer subtitleOutputBuffer, boolean z) {
        try {
            ByteBuffer byteBuffer = subtitleInputBuffer.f14851c;
            Assertions.m25717a(byteBuffer);
            ByteBuffer byteBuffer2 = byteBuffer;
            subtitleOutputBuffer.m26950a(subtitleInputBuffer.f14853e, mo26623a(byteBuffer2.array(), byteBuffer2.limit(), z), subtitleInputBuffer.f18048i);
            subtitleOutputBuffer.m29598c(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }
}
