package p067e.p170j.p171a.p172a.p205s0;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import p067e.p170j.p171a.p172a.p175j0.SimpleDecoder;

/* renamed from: e.j.a.a.s0.c */
/* loaded from: classes.dex */
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {
    public SimpleSubtitleDecoder(String str) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        m8504a(1024);
    }

    /* renamed from: a */
    public abstract Subtitle mo6694a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException;

    @Override // p067e.p170j.p171a.p172a.p205s0.SubtitleDecoder
    /* renamed from: a */
    public void mo6883a(long j) {
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.SimpleDecoder
    /* renamed from: d  reason: avoid collision after fix types in other method */
    public final SubtitleInputBuffer mo6967d() {
        return new SubtitleInputBuffer();
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.SimpleDecoder
    /* renamed from: e  reason: avoid collision after fix types in other method */
    public final SubtitleOutputBuffer mo6966e() {
        return new SimpleSubtitleOutputBuffer(this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p170j.p171a.p172a.p175j0.SimpleDecoder
    /* renamed from: a */
    public final SubtitleDecoderException mo6968a(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    /* renamed from: a */
    public final void m6969a(SubtitleOutputBuffer iVar) {
        super.m8502a((SimpleSubtitleDecoder) iVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final SubtitleDecoderException mo6971a(SubtitleInputBuffer hVar, SubtitleOutputBuffer iVar, boolean z) {
        try {
            ByteBuffer byteBuffer = hVar.f13668d;
            iVar.m6963a(hVar.f13669e, mo6694a(byteBuffer.array(), byteBuffer.limit(), z), hVar.f15748g);
            iVar.m8522c(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }
}
