package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.decoder.SimpleDecoder;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.text.a */
/* loaded from: classes.dex */
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {

    /* renamed from: a */
    private final String f19014a;

    /* renamed from: a */
    protected abstract Subtitle mo23613a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException;

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    /* renamed from: a */
    public void mo23779a(long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SimpleSubtitleDecoder(String str) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        this.f19014a = str;
        m25981a(1024);
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public final String mo23828a() {
        return this.f19014a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final SubtitleInputBuffer mo23901h() {
        return new SubtitleInputBuffer();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public final SubtitleOutputBuffer mo23900i() {
        return new SimpleSubtitleOutputBuffer(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final SubtitleDecoderException mo23903a(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo23906a(SubtitleOutputBuffer gVar) {
        super.mo23906a((SimpleSubtitleDecoder) gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final SubtitleDecoderException mo23907a(SubtitleInputBuffer fVar, SubtitleOutputBuffer gVar, boolean z) {
        try {
            ByteBuffer byteBuffer = fVar.f15695e;
            gVar.m23760a(fVar.f15696f, mo23613a(byteBuffer.array(), byteBuffer.limit(), z), fVar.f19355g);
            gVar.m25994c(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }
}
