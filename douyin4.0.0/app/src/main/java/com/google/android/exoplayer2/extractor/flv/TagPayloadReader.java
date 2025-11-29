package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* loaded from: classes.dex */
abstract class TagPayloadReader {

    /* renamed from: a */
    protected final TrackOutput f16047a;

    /* renamed from: a */
    public abstract void mo25692a();

    /* renamed from: a */
    protected abstract void mo25690a(ParsableByteArray qVar, long j) throws ParserException;

    /* renamed from: a */
    protected abstract boolean mo25691a(ParsableByteArray qVar) throws ParserException;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TagPayloadReader(TrackOutput oVar) {
        this.f16047a = oVar;
    }

    /* renamed from: b */
    public final void m25709b(ParsableByteArray qVar, long j) throws ParserException {
        if (mo25691a(qVar)) {
            mo25690a(qVar, j);
        }
    }
}
