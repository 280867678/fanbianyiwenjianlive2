package com.google.android.exoplayer2.source;

/* renamed from: com.google.android.exoplayer2.source.i */
/* loaded from: classes.dex */
public final class DefaultCompositeSequenceableLoaderFactory implements CompositeSequenceableLoaderFactory {
    @Override // com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory
    /* renamed from: a */
    public SequenceableLoader mo24209a(SequenceableLoader... yVarArr) {
        return new CompositeSequenceableLoader(yVarArr);
    }
}
