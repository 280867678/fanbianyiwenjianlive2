package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.decoder.SimpleDecoder;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.text.a */
/* loaded from: classes.dex */
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {

    /* renamed from: a */
    private final String f16988a;

    /* renamed from: a */
    protected abstract Subtitle mo21028a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException;

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    /* renamed from: a */
    public void mo21194a(long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SimpleSubtitleDecoder(String str) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        this.f16988a = str;
        m23396a(1024);
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public final String mo21243a() {
        return this.f16988a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final SubtitleInputBuffer mo21316h() {
        return new SubtitleInputBuffer();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public final SubtitleOutputBuffer mo21315i() {
        return new SimpleSubtitleOutputBuffer(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final SubtitleDecoderException mo21318a(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo21321a(SubtitleOutputBuffer gVar) {
        super.mo21321a((SimpleSubtitleDecoder) gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final SubtitleDecoderException mo21322a(SubtitleInputBuffer fVar, SubtitleOutputBuffer gVar, boolean z) {
        try {
            ByteBuffer byteBuffer = fVar.f13669e;
            gVar.m21175a(fVar.f13670f, mo21028a(byteBuffer.array(), byteBuffer.limit(), z), fVar.f17329g);
            gVar.m23408c(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }
}
