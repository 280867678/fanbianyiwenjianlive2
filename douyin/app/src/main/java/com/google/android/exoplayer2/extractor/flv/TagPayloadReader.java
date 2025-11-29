package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.q;

/* loaded from: classes.dex */
abstract class TagPayloadReader {

    /* renamed from: a  reason: collision with root package name */
    protected final o f4704a;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TagPayloadReader(o oVar) {
        this.f4704a = oVar;
    }

    public abstract void a();

    public final void a(q qVar, long j) throws ParserException {
        if (a(qVar)) {
            b(qVar, j);
        }
    }

    protected abstract boolean a(q qVar) throws ParserException;

    protected abstract void b(q qVar, long j) throws ParserException;
}
