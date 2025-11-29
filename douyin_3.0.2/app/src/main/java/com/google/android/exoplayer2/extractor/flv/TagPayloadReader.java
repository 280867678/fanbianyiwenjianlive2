package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* loaded from: classes.dex */
abstract class TagPayloadReader {

    /* renamed from: a */
    protected final TrackOutput f14021a;

    /* renamed from: a */
    public abstract void mo23107a();

    /* renamed from: a */
    protected abstract void mo23105a(ParsableByteArray qVar, long j) throws ParserException;

    /* renamed from: a */
    protected abstract boolean mo23106a(ParsableByteArray qVar) throws ParserException;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TagPayloadReader(TrackOutput oVar) {
        this.f14021a = oVar;
    }

    /* renamed from: b */
    public final void m23124b(ParsableByteArray qVar, long j) throws ParserException {
        if (mo23106a(qVar)) {
            mo23105a(qVar, j);
        }
    }
}
