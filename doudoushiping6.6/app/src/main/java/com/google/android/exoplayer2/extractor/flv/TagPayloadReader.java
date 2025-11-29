package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.util.C6836r;

/* loaded from: classes4.dex */
abstract class TagPayloadReader {

    /* renamed from: a */
    protected final AbstractC6234o f18862a;

    /* renamed from: a */
    public abstract void mo50305a();

    /* renamed from: a */
    protected abstract void mo50303a(C6836r rVar, long j) throws ParserException;

    /* renamed from: a */
    protected abstract boolean mo50304a(C6836r rVar) throws ParserException;

    /* loaded from: classes4.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TagPayloadReader(AbstractC6234o oVar) {
        this.f18862a = oVar;
    }

    /* renamed from: b */
    public final void m50322b(C6836r rVar, long j) throws ParserException {
        if (mo50304a(rVar)) {
            mo50303a(rVar, j);
        }
    }
}
