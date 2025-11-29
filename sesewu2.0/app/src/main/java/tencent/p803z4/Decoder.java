package tencent.p803z4;

import tencent.p803z4.DecoderException;

/* renamed from: tencent.z4.c */
/* loaded from: classes.dex */
public interface Decoder<I, O, E extends DecoderException> {
    /* renamed from: b */
    void mo369b(I i);

    /* renamed from: c */
    O mo368c();

    /* renamed from: d */
    I mo367d();

    void flush();

    void release();
}
