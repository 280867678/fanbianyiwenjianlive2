package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.p194c.AbstractC6036g;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.text.c */
/* loaded from: classes4.dex */
public abstract class AbstractC6625c extends AbstractC6036g<C6650h, AbstractC6666i, SubtitleDecoderException> implements AbstractC6635f {

    /* renamed from: a */
    private final String f21432a;

    /* renamed from: a */
    protected abstract AbstractC6632e mo48463a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException;

    @Override // com.google.android.exoplayer2.text.AbstractC6635f
    /* renamed from: a */
    public void mo48609a(long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC6625c(String str) {
        super(new C6650h[2], new AbstractC6666i[2]);
        this.f21432a = str;
        m50759a(1024);
    }

    @Override // com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: a */
    public final String mo48638a() {
        return this.f21432a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final C6650h mo48631h() {
        return new C6650h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public final AbstractC6666i mo48630i() {
        return new C6629d(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final SubtitleDecoderException mo48633a(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo48636a(AbstractC6666i iVar) {
        super.mo48636a((AbstractC6625c) iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final SubtitleDecoderException mo48637a(C6650h hVar, AbstractC6666i iVar, boolean z) {
        try {
            ByteBuffer byteBuffer = hVar.f17825e;
            iVar.m48453a(hVar.f17826f, mo48463a(byteBuffer.array(), byteBuffer.limit(), z), hVar.f21606g);
            iVar.m50778c(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }
}
