package tencent.p340k6;

import java.nio.ByteBuffer;
import java.util.Objects;
import tencent.p681v6.C5817h0;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p803z4.SimpleDecoder;

/* renamed from: tencent.k6.c */
/* loaded from: classes.dex */
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {
    public SimpleSubtitleDecoder(String str) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        C5817h0.m2426r(this.f26973g == this.f26971e.length);
        for (DecoderInputBuffer fVar : this.f26971e) {
            fVar.m373p(1024);
        }
    }

    @Override // tencent.p340k6.SubtitleDecoder
    /* renamed from: a */
    public void mo7212a(long j) {
    }

    @Override // tencent.p803z4.SimpleDecoder
    /* renamed from: e */
    public SubtitleDecoderException mo366e(SubtitleInputBuffer iVar, SubtitleOutputBuffer jVar, boolean z) {
        SubtitleInputBuffer iVar2 = iVar;
        SubtitleOutputBuffer jVar2 = jVar;
        try {
            ByteBuffer byteBuffer = iVar2.f26955c;
            Objects.requireNonNull(byteBuffer);
            jVar2.m7454p(iVar2.f26957e, mo3397j(byteBuffer.array(), byteBuffer.limit(), z), iVar2.f12600i);
            jVar2.f26930a &= Integer.MAX_VALUE;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    /* renamed from: j */
    public abstract Subtitle mo3397j(byte[] bArr, int i, boolean z);
}
