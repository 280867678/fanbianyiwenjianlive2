package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.o;

/* loaded from: classes.dex */
abstract class TagPayloadReader {
    protected final ub a;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TagPayloadReader(ub ubVar) {
        this.a = ubVar;
    }

    public final void a(o oVar, long j) throws ParserException {
        if (a(oVar)) {
            b(oVar, j);
        }
    }

    protected abstract boolean a(o oVar) throws ParserException;

    protected abstract void b(o oVar, long j) throws ParserException;
}
