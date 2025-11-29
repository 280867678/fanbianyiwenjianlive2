package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* loaded from: classes.dex */
public abstract class TagPayloadReader {

    /* renamed from: a */
    public final TrackOutput f3358a;

    /* loaded from: classes.dex */
    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str);
        }
    }

    public TagPayloadReader(TrackOutput qVar) {
        this.f3358a = qVar;
    }

    /* renamed from: a */
    public final void m19177a(ParsableByteArray vVar, long j) throws ParserException {
        if (mo8250a(vVar)) {
            mo8249b(vVar, j);
        }
    }

    /* renamed from: a */
    public abstract boolean mo8250a(ParsableByteArray vVar) throws ParserException;

    /* renamed from: b */
    public abstract void mo8249b(ParsableByteArray vVar, long j) throws ParserException;
}
